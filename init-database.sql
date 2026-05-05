-- ============================================
-- SCRIPT DE CREACIÓN DE BASES DE DATOS
-- Acortador de Enlaces
-- ============================================

-- 1. CREAR BASE DE DATOS MYSQL
-- Ejecutar en: mysql -u root -p

CREATE DATABASE IF NOT EXISTS acortador_db 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

USE acortador_db;

-- Tabla de enlaces (MySQL)
CREATE TABLE enlaces (
    id VARCHAR(36) PRIMARY KEY COMMENT 'UUID del enlace',
    urlOriginal VARCHAR(2048) NOT NULL COMMENT 'URL original completa',
    urlAcortada VARCHAR(100) NOT NULL UNIQUE COMMENT 'Código corto único (ej: gVHTQ)',
    fechaCreacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha de creación del enlace',
    numeroAccesos INT DEFAULT 0 COMMENT 'Contador de veces que fue accedido',
    CONSTRAINT uk_url_original UNIQUE (urlOriginal),
    INDEX idx_url_acortada (urlAcortada),
    INDEX idx_fecha_creacion (fechaCreacion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci 
COMMENT='Almacena las URL originales y acortadas';

-- Verificar
SHOW TABLES;
DESC enlaces;

-- ============================================

-- 2. CREAR BASE DE DATOS MONGODB
-- Ejecutar en: mongosh

-- use acortador_mongo
-- db.metadatos.createIndex({ enlaceId: 1 })
-- db.metadatos.createIndex({ fechaCreacion: -1 })
-- db.getCollectionNames()

-- El esquema de MongoDB se crea automáticamente al insertar:
-- {
--   "_id": ObjectId(...),
--   "id": "UUID",
--   "enlaceId": "UUID de enlaces",
--   "urlImagen": "https://...",
--   "descripcion": "Descripción del enlace",
--   "fechaCreacion": ISODate(...)
-- }

-- ============================================

-- 3. REDIS
-- Ejecutar en una terminal: redis-server
-- Redis NO necesita creación de bases de datos explícita
-- Se cachea automáticamente con clave "enlace:{urlAcortada}"

-- Ejemplo de lo que se cachea:
-- Key: "enlace:gVHTQ"
-- Value: "https://www.ejemplo.com/enlace/muy/largo/que/ocupa/muchos/caracteres"
-- TTL: 24 horas

-- ============================================

-- NOTAS:
-- - MySQL: Guardar URL original y acortada
-- - MongoDB: Guardar imagen y descripción
-- - Redis: Cachear URLs >= 50 caracteres
-- - Todas las tablas están listas para el proyecto
