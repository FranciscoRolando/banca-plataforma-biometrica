# Arquitectura

La plataforma valida la identidad de los clientes mediante biometría y
OCR, y difunde los resultados por el bus de eventos para auditoría y
notificaciones.

## Componentes

```
                          +----------------------------+
                          |   Frontend Angular (Nginx) |
                          +-------------+--------------+
                                        | /api/* (HTTP)
                                        v
                          +--------------+---------------+
                          |      Backend Spring Boot    |
                          |  /v1/auth, /v1/biometric,   |
                          |  /v1/ocr, /actuator/health  |
                          +--+----------+---------+-----+
                             | JPA       | Kafka   | Cache
                             v           v         v
                        +--------+  +---------+  +-------+
                        | Postgres|  |  Kafka  |  | Redis |
                        | (H2 dev)|  +---------+  +-------+
                        +--------+
```

### Flujo de validación

1. El cliente obtiene su token con `POST /v1/auth/login`.
2. Envía la muestra cifrada con `POST /v1/biometric/validate`.
3. El servicio:

   - calcula la similitud (en producción la entrega el proveedor de biometría),
   - persiste el registro en `validation_records`,
   - publica el evento en el tópico `biometric-validation-events`,
   - ejecuta el OCR del documento (API `OcrProcessor`, de momento un stub).

4. Otros servicios (auditoría, notificaciones, backoffice) consumen el tópico
   con `ValidationEventConsumer`.

### Seguridad

- A cada petición se le valida el JWT (`JwtAuthenticationFilter`).
- Los endpoints de Swagger y login quedan abiertos; el resto exige token.
- La clave de firma vive en la variable `JWT_SECRET` (en docker compose se
  hereda el `app.jwt.secret`).

### Caché

`CaffeineCacheManager` con el caché `validationCache` (TTL 10 min, 500
entradas) para evitar lecturas repetidas de los registros de validación.

## Ejecutar

- **Local (backend)**: `mvn spring-boot:run` (usa H2 y Kafka local si está
  disponible; sin Kafka la app levanta y solo falla el envío de eventos).
- **Local (frontend)**: `npm start` (proxy a `http://localhost:8080`).
- **Todo el ambiente**: `docker compose up --build` (Postgres + Kafka +
  Zookeeper + Redis + backend + frontend).
- **Kubernetes**: `kubectl apply -f k8s/`.

## Endpoints públicos

| Método | Ruta                  | Descripción                          |
| ------ | --------------------- | ------------------------------------ |
| POST   | `/api/v1/auth/login`  | Login, devuelve el JWT               |
| POST   | `/api/v1/biometric/validate` | Valida una muestra biométrica |
| POST   | `/api/v1/ocr/process` | Extrae texto de un documento         |
| GET    | `/api/actuator/health` | Salud de la aplicación              |

Swagger UI: `http://localhost:8080/api/swagger-ui.html`