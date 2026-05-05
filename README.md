# [React] Acortador de Enlaces

Aplicación web completa de acortamiento de enlaces con **arquitectura hexagonal**.

## [Objetivo] Características Principales

- [React] **Frontend React** - Interfaz moderna y responsiva
- [Spring Boot] **Backend Spring Boot** - Arquitectura hexagonal pura
- [Datos] **3 Bases de Datos**:
  - MySQL: Enlace original + acortado
  - MongoDB: Metadatos (imagen + descripción)
  - Redis: Cache automático
- [Concurrencia] **Concurrencia** - ThreadPoolTaskExecutor + sincronización
- [Validación] **Validaciones** - Frontend y backend en capas
- [API] **API REST** - Endpoints bien definidos

## [Inicio] Rápido

### Requisitos Previos
- Java 17+
- Node.js 16+
- MySQL 8.0+
- MongoDB 5.0+
- Redis 6.0+

### Instalación (5 pasos)

```bash
# 1. Crear bases de datos (ejecutar init-database.sql en MySQL)
mysql -u root -p < init-database.sql

# 2. Iniciar MongoDB
mongosh

# 3. Iniciar Redis
redis-server

# 4. Backend (Terminal 1)
cd backend
mvn spring-boot:run

# 5. Frontend (Terminal 2)
cd frontend
npm install
npm start
```

Abre http://localhost:3000 en tu navegador.

## 📖 Documentación

- **[COMIENZA_AQUI.md](./COMIENZA_AQUI.md)** - Guía instalación paso a paso
- **[REFERENCIA_RAPIDA.md](./REFERENCIA_RAPIDA.md)** - Comandos y endpoints
- **[RESUMEN_EJECUTIVO.md](./RESUMEN_EJECUTIVO.md)** - Arquitectura y detalles

## [Arquitectura]

```
Domain Layer (Core - Sin dependencias)
    ↓
Application Layer (Use Cases)
    ↓
Infrastructure Layer (Adapters: MySQL, Mongo, Redis)
```

## 📊 Endpoints API

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/enlaces` | Crear enlace acortado |
| GET | `/api/enlaces` | Obtener todos |
| GET | `/api/enlaces/{id}/detalles` | Obtener detalles |
| GET | `/api/enlaces/{id}/redirect` | Redirigir a URL original |

## [React] Frontend

- **Crear Enlace**: Formulario con validaciones en tiempo real
- **Listado**: Tabla de todos los enlaces con acciones (copiar, abrir)

## [BD] Persistencia

### MySQL - Enlace
```sql
- id (UUID)
- urlOriginal (2048 chars)
- urlAcortada (100 chars, único)
- fechaCreacion (timestamp)
- numeroAccesos (int)
```

### MongoDB - Metadatos
```javascript
- id (UUID)
- enlaceId (referencia)
- urlImagen
- descripcion
- fechaCreacion
```

### Redis - Cache
```
Clave: URL acortada
Valor: URL original
TTL: 24 horas (si >= 50 chars)
```

## ✨ Validaciones

- **URL Original**: http/https requerido
- **URL Imagen**: http/https requerido
- **Descripción**: Min 5 palabras, Max 500 caracteres

## 🔄 Concurrencia

- ThreadPoolExecutor: core=5, max=10
- Métodos sincronizados para contadores
- Thread-safe en acceso concurrente

## 📁 Estructura

```
backend/
├── src/main/java/com/acortador/
│   ├── domain/        (Lógica pura)
│   ├── application/   (Use cases)
│   └── infrastructure/(Adapters + Controllers)
frontend/
├── src/
│   ├── pages/         (Crear, Listado)
│   ├── services/      (API)
│   └── App.js         (Router)
```

## 🛑 Parar Servicios

```bash
# Ctrl+C en cada terminal
# O:
redis-cli shutdown
mongosh admin --eval "db.adminCommand('shutdown')"
```

## 🐛 Troubleshooting

**Puerto 8081 en uso**: `netstat -ano | findstr :8080`
**CORS error**: Verifica `@CrossOrigin(origins = "*")`
**BD no conecta**: Verifica `application.properties`

## 📝 Notas

- ✅ Arquitectura hexagonal correctamente implementada
- ✅ Separación de responsabilidades
- ✅ Fácil de testear y escalar
- ✅ Independencia de frameworks
- ✅ Manejo de errores global


