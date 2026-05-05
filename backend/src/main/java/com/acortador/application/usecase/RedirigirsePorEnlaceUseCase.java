package com.acortador.application.usecase;

import com.acortador.application.dto.EnlaceResponse;
import com.acortador.domain.exception.EnlaceNoEncontradoException;
import com.acortador.domain.model.Enlace;
import com.acortador.domain.ports.CachePort;
import com.acortador.domain.ports.EnlacePersistencePort;
import com.acortador.domain.ports.MetadatosPersistencePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class RedirigirsePorEnlaceUseCase {
    private final EnlacePersistencePort enlacePersistencePort;
    private final MetadatosPersistencePort metadatosPersistencePort;
    private final CachePort cachePort;

    public String obtenerUrlOriginal(String urlAcortada) {
        log.info("Obteniendo URL original para enlace acortado: {}", urlAcortada);

        // Intentar obtener del cache primero
        var urlEnCache = cachePort.obtener(urlAcortada);
        if (urlEnCache.isPresent()) {
            log.info("URL encontrada en cache");
            return urlEnCache.get();
        }

        // Buscar en base de datos
        var enlaceOpt = enlacePersistencePort.obtenerPorUrlAcortada(urlAcortada);
        if (enlaceOpt.isEmpty()) {
            log.warn("Enlace acortado no encontrado: {}", urlAcortada);
            throw new EnlaceNoEncontradoException("Enlace no encontrado");
        }

        Enlace enlace = enlaceOpt.get();
        
        // Incrementar contador de accesos (con concurrencia)
        incrementarAccesos(enlace);

        // Cachear si el URL original es largo (>= 50 caracteres)
        if (enlace.getUrlOriginal().length() >= 50) {
            cachePort.guardar(urlAcortada, enlace.getUrlOriginal());
        }

        log.info("URL original obtenida: {}", enlace.getUrlOriginal());
        return enlace.getUrlOriginal();
    }

    public EnlaceResponse obtenerDetalles(String urlAcortada) {
        log.info("Obteniendo detalles del enlace: {}", urlAcortada);

        var enlaceOpt = enlacePersistencePort.obtenerPorUrlAcortada(urlAcortada);
        if (enlaceOpt.isEmpty()) {
            throw new EnlaceNoEncontradoException("Enlace no encontrado");
        }

        Enlace enlace = enlaceOpt.get();
        var metadatos = metadatosPersistencePort.obtenerPorEnlaceId(enlace.getId());

        return EnlaceResponse.builder()
                .id(enlace.getId())
                .urlOriginal(enlace.getUrlOriginal())
                .urlAcortada(enlace.getUrlAcortada())
                .urlImagen(metadatos.isPresent() ? metadatos.get().getUrlImagen() : "")
                .descripcion(metadatos.isPresent() ? metadatos.get().getDescripcion() : "")
                .numeroAccesos(enlace.getNumeroAccesos())
                .build();
    }

    private synchronized void incrementarAccesos(Enlace enlace) {
        Enlace enlaceActualizado = enlace.toBuilder()
                .numeroAccesos(enlace.getNumeroAccesos() + 1)
                .build();
        enlacePersistencePort.actualizar(enlaceActualizado);
        log.debug("Accesos incrementados para: {}", enlace.getUrlAcortada());
    }
}
