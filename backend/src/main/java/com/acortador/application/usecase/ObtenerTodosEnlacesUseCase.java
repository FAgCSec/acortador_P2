package com.acortador.application.usecase;

import com.acortador.application.dto.EnlaceResponse;
import com.acortador.domain.model.Enlace;
import com.acortador.domain.ports.EnlacePersistencePort;
import com.acortador.domain.ports.MetadatosPersistencePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ObtenerTodosEnlacesUseCase {
    private final EnlacePersistencePort enlacePersistencePort;
    private final MetadatosPersistencePort metadatosPersistencePort;

    public List<EnlaceResponse> ejecutar() {
        log.info("Obteniendo todos los enlaces");
        
        List<Enlace> enlaces = enlacePersistencePort.obtenerTodos();
        
        return enlaces.stream()
                .map(enlace -> {
                    var metadatos = metadatosPersistencePort.obtenerPorEnlaceId(enlace.getId());
                    return EnlaceResponse.builder()
                            .id(enlace.getId())
                            .urlOriginal(enlace.getUrlOriginal())
                            .urlAcortada(enlace.getUrlAcortada())
                            .urlImagen(metadatos.isPresent() ? metadatos.get().getUrlImagen() : "")
                            .descripcion(metadatos.isPresent() ? metadatos.get().getDescripcion() : "")
                            .numeroAccesos(enlace.getNumeroAccesos())
                            .build();
                })
                .collect(Collectors.toList());
    }
}
