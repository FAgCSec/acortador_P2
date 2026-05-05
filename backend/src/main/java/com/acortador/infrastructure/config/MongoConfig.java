package com.acortador.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(basePackages = "com.acortador.infrastructure.adapters.mongodb")
public class MongoConfig {
}
