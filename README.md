# Microservicio usuarios

Autenticación (JWT) y gestión de usuarios de la plazoleta de comidas.
Arquitectura hexagonal: `domain` (sin frameworks) · `application` · `infrastructure`.

## Requisitos
- JDK 17, Maven, MySQL 8

## Variables de entorno (opcionales)
`DB_HOST`, `DB_PORT`, `DB_USER`, `DB_PASSWORD`, `JWT_SECRET`, `ADMIN_EMAIL`, `ADMIN_PASSWORD`

## Ejecutar
`mvn spring-boot:run`  (puerto 8081)

Admin inicial: `admin@plazoleta.com` / `Admin12345`

## Endpoints
| Método | Ruta | Acceso |
|---|---|---|
| POST | /api/v1/auth/login | Público |
| POST | /api/v1/users/owners | ADMIN |
| POST | /api/v1/users/employees | PROPIETARIO |
| POST | /api/v1/users/clients | Público |
| GET | /api/v1/users/{id} | Autenticado |
