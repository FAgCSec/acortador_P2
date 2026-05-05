package com.acortador.domain.ports;

import com.acortador.domain.model.Metadatos;
import java.util.Optional;

public interface MetadatosPersistencePort {
    Metadatos guardar(Metadatos metadatos);
    Optional<Metadatos> obtenerPorEnlaceId(String enlaceId);
    Metadatos actualizar(Metadatos metadatos);
    void eliminar(String id);
}
