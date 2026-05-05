package com.acortador.infrastructure.adapters.mongodb;

import com.acortador.domain.model.Metadatos;
import com.acortador.domain.ports.MetadatosPersistencePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class MetadatosMongoAdapter implements MetadatosPersistencePort {
    private final MetadatosMongoRepository metadatosMongoRepository;

    @Override
    public Metadatos guardar(Metadatos metadatos) {
        log.debug("Guardando metadatos en MongoDB: {}", metadatos.getId());
        MetadatosMongoDocument document = MetadatosMongoDocument.fromDomain(metadatos);
        MetadatosMongoDocument guardado = metadatosMongoRepository.save(document);
        return guardado.toDomain();
    }

    @Override
    public Optional<Metadatos> obtenerPorEnlaceId(String enlaceId) {
        log.debug("Buscando metadatos por enlaceId: {}", enlaceId);
        return metadatosMongoRepository.findByEnlaceId(enlaceId).map(MetadatosMongoDocument::toDomain);
    }

    @Override
    public Metadatos actualizar(Metadatos metadatos) {
        log.debug("Actualizando metadatos: {}", metadatos.getId());
        MetadatosMongoDocument document = MetadatosMongoDocument.fromDomain(metadatos);
        MetadatosMongoDocument actualizado = metadatosMongoRepository.save(document);
        return actualizado.toDomain();
    }

    @Override
    public void eliminar(String id) {
        log.debug("Eliminando metadatos: {}", id);
        metadatosMongoRepository.deleteById(id);
    }
}
