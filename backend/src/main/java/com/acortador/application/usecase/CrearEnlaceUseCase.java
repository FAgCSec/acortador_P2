package com.acortador.application.usecase;

import com.acortador.application.dto.CrearEnlaceRequest;
import com.acortador.application.dto.EnlaceResponse;
import com.acortador.domain.exception.DatosInvalidosException;
import com.acortador.domain.model.Enlace;
import com.acortador.domain.model.Metadatos;
import com.acortador.domain.ports.CachePort;
import com.acortador.domain.ports.EnlacePersistencePort;
import com.acortador.domain.ports.GeneradorEnlacesPort;
import com.acortador.domain.ports.MetadatosPersistencePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CrearEnlaceUseCase {
    private final EnlacePersistencePort enlacePersistencePort;
    private final MetadatosPersistencePort metadatosPersistencePort;
    private final GeneradorEnlacesPort generadorEnlacesPort;
    private final CachePort cachePort;

    public EnlaceResponse ejecutar(CrearEnlaceRequest request) {
        log.info("Iniciando creación de enlace para URL: {}", request.getUrlOriginal());
        
        validarDatos(request);

        // Verificar si la URL ya existe
        var enlaceExistente = enlacePersistencePort.obtenerPorUrlOriginal(request.getUrlOriginal());
        if (enlaceExistente.isPresent()) {
            log.warn("URL ya existe en el sistema");
            var metadatos = metadatosPersistencePort.obtenerPorEnlaceId(enlaceExistente.get().getId());
            return construirResponse(enlaceExistente.get(), metadatos.orElse(null));
        }

        // Generar enlace corto
        String urlAcortada = generarUrlUnica();
        
        // Crear y guardar enlace en MySQL
        Enlace enlace = Enlace.builder()
                .id(UUID.randomUUID().toString())
                .urlOriginal(request.getUrlOriginal())
                .urlAcortada(urlAcortada)
                .fechaCreacion(LocalDateTime.now())
                .numeroAccesos(0)
                .build();

        Enlace enlaceGuardado = enlacePersistencePort.guardar(enlace);
        log.info("Enlace guardado en MySQL con ID: {}", enlaceGuardado.getId());

        // Crear y guardar metadatos en MongoDB
        Metadatos metadatos = Metadatos.builder()
                .id(UUID.randomUUID().toString())
                .enlaceId(enlaceGuardado.getId())
                .urlImagen(request.getUrlImagen())
                .descripcion(request.getDescripcion())
                .fechaCreacion(LocalDateTime.now())
                .build();

        Metadatos metadatosGuardados = metadatosPersistencePort.guardar(metadatos);
        log.info("Metadatos guardados en MongoDB");

        // Cachear si el URL acortado tiene >= 50 caracteres
        if (request.getUrlOriginal().length() >= 50) {
            cachePort.guardar(urlAcortada, request.getUrlOriginal());
            log.info("URL acortada cacheado en Redis");
        }

        log.info("Enlace creado exitosamente: {}", urlAcortada);
        return construirResponse(enlaceGuardado, metadatosGuardados);
    }

    private void validarDatos(CrearEnlaceRequest request) {
        if (request.getUrlOriginal() == null || request.getUrlOriginal().trim().isEmpty()) {
            throw new DatosInvalidosException("La URL original es requerida");
        }

        if (!esUrlValida(request.getUrlOriginal())) {
            throw new DatosInvalidosException("La URL original no es válida (debe comenzar con http:// o https://)");
        }

        if (request.getUrlImagen() == null || request.getUrlImagen().trim().isEmpty()) {
            throw new DatosInvalidosException("La URL de imagen es requerida");
        }

        if (!esUrlValida(request.getUrlImagen())) {
            throw new DatosInvalidosException("La URL de imagen no es válida");
        }

        if (request.getDescripcion() == null || request.getDescripcion().trim().isEmpty()) {
            throw new DatosInvalidosException("La descripción es requerida");
        }

        String[] palabras = request.getDescripcion().trim().split("\\s+");
        if (palabras.length < 5) {
            throw new DatosInvalidosException("La descripción debe tener mínimo 5 palabras");
        }

        if (request.getDescripcion().length() > 500) {
            throw new DatosInvalidosException("La descripción no puede exceder 500 caracteres");
        }
    }

    private boolean esUrlValida(String url) {
        return url != null && (url.startsWith("http://") || url.startsWith("https://"));
    }

    private String generarUrlUnica() {
        String urlAcortada;
        do {
            urlAcortada = generadorEnlacesPort.generar();
        } while (enlacePersistencePort.obtenerPorUrlAcortada(urlAcortada).isPresent());
        return urlAcortada;
    }

    private EnlaceResponse construirResponse(Enlace enlace, Metadatos metadatos) {
        return EnlaceResponse.builder()
                .id(enlace.getId())
                .urlOriginal(enlace.getUrlOriginal())
                .urlAcortada(enlace.getUrlAcortada())
                .urlImagen(metadatos != null ? metadatos.getUrlImagen() : "")
                .descripcion(metadatos != null ? metadatos.getDescripcion() : "")
                .numeroAccesos(enlace.getNumeroAccesos())
                .build();
    }
}
