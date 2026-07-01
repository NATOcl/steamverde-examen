# Microservicio: Juegos
**Puerto:** `8081` | **Base de datos:** `steam_verde`

## ¿Qué hace?
Gestiona el catálogo de juegos disponibles en la plataforma SteamVerde. Permite crear, consultar, actualizar y eliminar juegos del sistema.

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| POST | `/api/juegos` | Crear un juego |
| GET | `/api/juegos` | Listar todos los juegos |
| GET | `/api/juegos/{id}` | Buscar juego por ID |
| PUT | `/api/juegos/{id}` | Actualizar un juego |
| DELETE | `/api/juegos/{id}` | Eliminar un juego |


## Reglas de negocio
- El nombre del juego debe ser único.
- El precio debe ser mayor a 0.
- El stock no puede ser negativo.

## Tecnologías
- Spring Boot 3.4.5
- Spring Data JPA + Hibernate
- Flyway (migraciones SQL)
- MySQL (Laragon)
- Bean Validation (JSR 380)
- Lombok
