# Microservicio: Reseñas
**Puerto:** `8085` | **Base de datos:** `steam_verde`

## ¿Qué hace?
Gestiona las reseñas que los usuarios escriben sobre los juegos de la plataforma SteamVerde. Permite crear reseñas con calificación y comentario, y consultarlas por juego o por usuario. Se comunica con el microservicio de **usuarios** para validar que el usuario exista.

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| POST | `/api/resenas` | Crear una reseña |
| GET | `/api/resenas/juego/{juegoId}` | Ver reseñas de un juego |
| GET | `/api/resenas/usuario/{usuarioId}` | Ver reseñas de un usuario |


## Reglas de negocio
- El usuario debe existir en el microservicio de usuarios.
- La calificación debe estar entre 1 y 5.
- Un usuario solo puede reseñar un juego una vez.

## Comunicación entre microservicios
Consume el microservicio de **usuarios** (`http://localhost:8080`) mediante **Feign Client** para validar que el usuario exista antes de registrar la reseña.

## Tecnologías
- Spring Boot 3.4.5
- Spring Cloud OpenFeign
- Spring Data JPA + Hibernate
- Flyway (migraciones SQL)
- MySQL (Laragon)
- Bean Validation (JSR 380)
- Lombok

