package com.acortador.infrastructure.adapters.mysql;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EnlaceJpaRepository extends JpaRepository<EnlaceJpaEntity, String> {
    Optional<EnlaceJpaEntity> findByUrlAcortada(String urlAcortada);
    Optional<EnlaceJpaEntity> findByUrlOriginal(String urlOriginal);
}
