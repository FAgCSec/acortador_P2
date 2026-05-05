# [React] GUÍA PARA CORRER EL PROYECTO

Este documento contiene TODO lo que necesitas para instalar y ejecutar el Acortador de Enlaces.

---

## [Requisitos] Previos

Asegúrate de tener instalado:

- **Java 17+** → [Descargar](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.8+** → [Descargar](https://maven.apache.org/download.cgi)
- **Node.js 16+ y npm** → [Descargar](https://nodejs.org/)
- **MySQL 8.0+** → [Descargar](https://dev.mysql.com/downloads/mysql/)
- **MongoDB 5.0+** → [Descargar](https://www.mongodb.com/try/download/community)
- **Redis 6.0+** → [Descargar](https://redis.io/download)

### Verificar instalación

Abre PowerShell y ejecuta:

```bash
java -version
mvn -version
node -v
npm -v
```

Deberías ver las versiones instaladas.

---

## [Paso 1] Configurar Bases de Datos (5 minutos)

### 1.1 MySQL

Abre PowerShell como administrador:

```bash
mysql -u root -p
```

Ingresa tu contraseña de root e importa el script:

```bash
SOURCE 'c:\Users\User hp\Documents\ITP\7MO SEMESTRE\PA\parcial2\acortador-enlaces\init-database.sql'
```

O copia y pega estos comandos manualmente:

```sql
CREATE DATABASE IF NOT EXISTS acortador_db 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

USE acortador_db;

CREATE TABLE enlaces (
    id VARCHAR(36) PRIMARY KEY,
    urlOriginal VARCHAR(2048) NOT NULL,
    urlAcortada VARCHAR(100) NOT NULL UNIQUE,
    fechaCreacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    numeroAccesos INT DEFAULT 0,
    CONSTRAINT uk_url_original UNIQUE (urlOriginal),
    INDEX idx_url_acortada (urlAcortada),
    INDEX idx_fecha_creacion (fechaCreacion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Verificar
SHOW TABLES;
DESC enlaces;
```

[OK] Deberías ver la tabla `enlaces` creada.

**Salir:** `EXIT;`

---

### 1.2 MongoDB

Abre una **nueva terminal** PowerShell:

```bash
mongosh
```

Copia y pega esto:

```javascript
use acortador_mongo

db.metadatos.createIndex({ enlaceId: 1 })

// Verificar
db.getCollectionNames()
```

[OK] Deberías ver `metadatos` en la lista.

**Salir:** `exit()`

---

### 1.3 Redis

Abre una **nueva terminal** PowerShell:

```bash
redis-server
```

[OK] Deberías ver "Ready to accept connections".

**NO cierres esta terminal** (déjala corriendo de fondo).

---

## [Paso 2] Backend - Spring Boot

Abre una **nueva terminal** PowerShell y navega a la carpeta backend:

```bash
cd 'c:\Users\User hp\Documents\ITP\7MO SEMESTRE\PA\parcial2\acortador-enlaces\backend'
```

### 2.1 Verificar configuración (opcional)

Si usas credenciales diferentes en MySQL, edita:

```
src/main/resources/application.properties
```

Busca:
```properties
spring.datasource.username=root
spring.datasource.password=root
```

Cambia con tus credenciales de MySQL.

### 2.2 Compilar e iniciar

```bash
mvn clean install
```

Espera a que termine (2-3 minutos).

Luego ejecuta:

```bash
mvn spring-boot:run
```

[OK] **Cuando veas esto, está listo:**

```
Started AcortadorApplication in XX.XXX seconds
```

El backend estará corriendo en: **http://localhost:8081**

**NO cierres esta terminal**.

---

## [Paso 3] Frontend - React

Abre una **nueva terminal** PowerShell y navega a la carpeta frontend:

```bash
cd 'c:\Users\User hp\Documents\ITP\7MO SEMESTRE\PA\parcial2\acortador-enlaces\frontend'
```

### 3.1 Instalar dependencias

```bash
npm install
```

Espera a que termine (1-2 minutos).

### 3.2 Iniciar servidor

```bash
npm start
```

[OK] **Se abrirá automáticamente en tu navegador:**

```
http://localhost:3000
```

Si no se abre, abre manualmente la URL en tu navegador.

---

## [Paso 4] Verificar que Funciona

### 4.1 Crear un enlace

En el navegador (http://localhost:3000):

1. Rellena el formulario:
   - **URL Original:** `https://www.google.com`
   - **URL Imagen:** `https://www.google.com/images/branding/googlelogo/1x/googlelogo_color_272x92dp.png`
   - **Descripción:** `Este es un motor de búsqueda muy popular en todo el mundo`

2. Haz clic en **"ACORTAR"**

3. [OK] Deberías ver el **enlace acortado generado**

### 4.2 Ver listado

1. Haz clic en la pestaña **"[Listado]"**

2. [OK] Deberías ver una **tabla con tu enlace**

3. Prueba los botones:
   - **[Copiar]:** Copia el enlace acortado
   - **[Abrir]:** Abre el enlace en una nueva pestaña

---

## [Detener] Parar Todo

Cuando termines, cierra los servicios en este orden:

```bash
# En cada terminal abierta, presiona: Ctrl + C

# Terminal 5 (Frontend): Ctrl + C
# Terminal 4 (Backend): Ctrl + C
# Terminal 3 (Redis): Ctrl + C
# Terminal 2 (MongoDB): Ctrl + C (salir con exit())
# Terminal 1 (MySQL): EXIT;
```

---

## [Solución] Problemas Comunes

### "Puerto 8080 en uso"
```bash
# Cambiar puerto en: backend/src/main/resources/application.properties
# Busca: server.port=8080
# Cambia a: server.port=8081
```

### "Error: Cannot connect to MySQL"
```bash
# Verificar que MySQL está corriendo y credenciales son correctas
mysql -u root -p
```

### "npm ERR: No such file"
```bash
# Eliminar carpeta node_modules
rm -r node_modules
npm install
```

### "CORS error en navegador"
```bash
# Verificar que:
# 1. Backend está en http://localhost:8081
# 2. Frontend está en http://localhost:3000
# 3. El backend tiene @CrossOrigin(origins = "*")
```

### "MongoDB connection refused"
```bash
# Asegúrate de que mongosh está corriendo
mongosh
```

---

## 📡 Probar APIs (Opcional)

Puedes probar los endpoints sin usar el navegador.

Abre **PowerShell** y usa `curl`:

### Crear enlace
```bash
curl -X POST http://localhost:8081/api/enlaces `
  -H "Content-Type: application/json" `
  -d '{
    "urlOriginal": "https://www.youtube.com/watch?v=dQw4w9WgXcQ",
    "urlImagen": "https://img.youtube.com/vi/dQw4w9WgXcQ/maxresdefault.jpg",
    "descripcion": "Este es un video muy popular que todos conocemos"
  }'
```

### Obtener todos
```bash
curl http://localhost:8081/api/enlaces
```

### Redirigir
```bash
curl http://localhost:8081/api/enlaces/{urlAcortada}/redirect
```

(Reemplaza `{urlAcortada}` con el código generado)

---

## 🎓 Estructura del Proyecto

```
acortador-enlaces/
├── backend/
│   ├── src/
│   │   ├── main/java/com/acortador/
│   │   │   ├── domain/           ← Lógica pura
│   │   │   ├── application/      ← Casos de uso
│   │   │   └── infrastructure/   ← MySQL, Mongo, Redis
│   │   └── resources/
│   │       └── application.properties
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   │   ├── pages/     ← Crear y Listado
│   │   ├── services/  ← API
│   │   └── App.js
│   └── package.json
│
├── init-database.sql  ← Scripts BD
├── README.md
├── ARQUITECTURA.md    ← Explicación técnica
└── GUIA.md           ← Esta guía
```

---

## [Característica] Lo que ya tienes

[React] Frontend React funcional
[Spring Boot] Backend Spring Boot con arquitectura hexagonal
[Datos] 3 bases de datos (MySQL, MongoDB, Redis)
[Validación] Validaciones completas
[API] API REST lista
[Concurrencia] Concurrencia implementada  

---

## 📞 Resumen Rápido

| Paso | Terminal | Comando | Resultado |
|------|----------|---------|-----------|
| 1 | MySQL | `mysql -u root -p` | Base de datos creada |
| 2 | MongoDB | `mongosh` | Índice creado |
| 3 | Redis | `redis-server` | Listo en puerto 6379 |
| 4 | Backend | `mvn spring-boot:run` | Listo en puerto 8080 |
| 5 | Frontend | `npm start` | Abre puerto 3000 |

---

## 🎉 ¡Listo!

Tu aplicación está corriendo. Ahora puedes:

1. **Crear enlaces acortados**
2. **Ver el listado**
3. **Copiar y compartir**
4. **Ver estadísticas de accesos**

Para entender cómo funciona internamente, lee [ARQUITECTURA.md](./ARQUITECTURA.md).

---

**¡A disfrutar el proyecto! 🚀**
