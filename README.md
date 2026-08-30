# Banco · Plataforma de Validación Biométrica y Core Bancario

**Rol:** Tech Lead / Desarrollador Full Stack · **Periodo:** Dic 2020 – Actualidad · **Ubicación:** Querétaro, México

> Réplica demostrativa (MVP) inspirada en un sistema de validación biométrica del sector bancario. Los datos, nombres y el motor de biometría real corresponden a la plataforma propietaria (NDA). Aquí se muestra la arquitectura y el flujo con un motor de similitud de ejemplo.

## Qué hace este MVP

- **Login JWT** (`/v1/auth/login`) que emite tokens firmados con HS256.
- **Validación biométrica** (`/v1/biometric/validate`): recibe una muestra en base64, calcula la similitud, persiste el registro y publica el evento en Kafka.
- **OCR demo** (`/v1/ocr/process`): extracción simulada de texto de un documento.
- **Frontend Angular 17**: inicio de sesión y formulario de validación con captura de imagen.
- **Documentación interactiva** con Swagger UI en `/api/swagger-ui.html`.

## Stack

`Java 17` · `Spring Boot 3.2` · `Spring Security` · `JWT` · `Spring Data JPA` · `Kafka` · `Caffeine` · `springdoc-openapi` · `PostgreSQL` (H2 en dev) · `Angular 17` · `Docker Compose` · `Kubernetes` · `GitHub Actions`

## Estructura

```
├── backend/                    # API Spring Boot
│   ├── src/main/java/com/banca/biometrics/
│   │   ├── config/             # Seguridad, caché, Kafka, OpenAPI
│   │   ├── domain/             # Entidad y estatus de validación
│   │   ├── kafka/              # Publicador y consumidor de eventos
│   │   ├── repository/         # Repositorio JPA
│   │   ├── security/           # JWT: proveedor y filtro
│   │   ├── service/            # Validación biométrica, OCR, usuarios demo
│   │   └── web/                # Controladores y DTOs
│   └── src/test/               # Pruebas unitarias y de controlador
├── frontend/                   # Aplicación Angular 17
│   └── src/app/
│       ├── login/              # Pantalla de login
│       ├── biometric-validation/ # Flujo de validación
│       └── services/           # Cliente HTTP
├── k8s/                        # Manifiestos Kubernetes
├── docs/                       # Arquitectura y colección Postman
├── docker-compose.yml          # Ambiente completo
└── .github/workflows/ci.yml    # Integración continua
```

## Cómo ejecutar

### Opción 1 · Docker Compose (ambiente completo)

```bash
docker compose up --build
```

- Frontend: http://localhost
- Swagger UI: http://localhost:8080/api/swagger-ui.html
- Health: http://localhost:8080/api/actuator/health

### Opción 2 · Local

**Backend** (requiere Java 17 y Maven):

```bash
cd backend
mvn spring-boot:run
```

**Frontend** (requiere Node 20+):

```bash
cd frontend
npm install
npm start
```

El dev-server de Angular corre en http://localhost:4200 y enruta `/api` hacia `http://localhost:8080`.

### Credenciales demo

| Usuario  | Contraseña  | Perfil    |
| -------- | ----------- | --------- |
| `admin`  | `admin123`  | Validación + OCR |
| `consulta` | `consulta123` | Solo consulta |

### Pruebas

```bash
cd backend && mvn test
cd frontend && npm run build
```

## Documentación

- [Arquitectura](docs/ARCHITECTURE.md)
- [Colección Postman](docs/postman_collection.json)

## Notas

El motor de similitud es un cálculo determinista de demostración (`BiometricValidationService.computeSimilarity`): recorre los bytes de la imagen y deriva un valor entre 0 y 1. Umbrales: mayor o igual a 0.85 `APPROVED`, mayor o igual a 0.60 `PENDING`, menor a 0.60 `REJECTED`. En un ambiente real este valor lo entrega el motor de biometría del proveedor.