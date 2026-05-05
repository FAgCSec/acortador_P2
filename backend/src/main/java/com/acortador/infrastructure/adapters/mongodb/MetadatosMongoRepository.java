package com.acortador.infrastructure.adapters.mongodb;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface MetadatosMongoRepository extends MongoRepository<MetadatosMongoDocument, String> {
    Optional<MetadatosMongoDocument> findByEnlaceId(String enlaceId);
}
