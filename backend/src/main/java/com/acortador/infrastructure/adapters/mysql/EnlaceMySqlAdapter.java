package com.acortador.infrastructure.adapters.mysql;

import com.acortador.domain.model.Enlace;
import com.acortador.domain.ports.EnlacePersistencePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
public class EnlaceMySqlAdapter implements EnlacePersistencePort {
    private final EnlaceJpaRepository enlaceJpaRepository;

    @Override
    public Enlace guardar(Enlace enlace) {
        log.debug("Guardando enlace en MySQL: {}", enlace.getId());
        EnlaceJpaEntity entity = EnlaceJpaEntity.fromDomain(enlace);
        EnlaceJpaEntity guardada = enlaceJpaRepository.save(entity);
        return guardada.toDomain();
    }

    @Override
    public Optional<Enlace> obtenerPorId(String id) {
        log.debug("Buscando enlace por ID: {}", id);
        return enlaceJpaRepository.findById(id).map(EnlaceJpaEntity::toDomain);
    }

    @Override
    public Optional<Enlace> obtenerPorUrlAcortada(String urlAcortada) {
        log.debug("Buscando enlace por URL acortada: {}", urlAcortada);
        return enlaceJpaRepository.findByUrlAcortada(urlAcortada).map(EnlaceJpaEntity::toDomain);
    }

    @Override
    public Optional<Enlace> obtenerPorUrlOriginal(String urlOriginal) {
        log.debug("Buscando enlace por URL original");
        return enlaceJpaRepository.findByUrlOriginal(urlOriginal).map(EnlaceJpaEntity::toDomain);
    }

    @Override
    public List<Enlace> obtenerTodos() {
        log.debug("Obteniendo todos los enlaces");
        return enlaceJpaRepository.findAll()
                .stream()
                .map(EnlaceJpaEntity::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Enlace actualizar(Enlace enlace) {
        log.debug("Actualizando enlace: {}", enlace.getId());
        EnlaceJpaEntity entity = EnlaceJpaEntity.fromDomain(enlace);
        EnlaceJpaEntity actualizada = enlaceJpaRepository.save(entity);
        return actualizada.toDomain();
    }

    @Override
    public void eliminar(String id) {
        log.debug("Eliminando enlace: {}", id);
        enlaceJpaRepository.deleteById(id);
    }
}
