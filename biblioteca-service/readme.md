# Microservicio: Biblioteca
**Puerto:** `8084` | **Base de datos:** `steam_verde`

## ¿Qué hace?
Gestiona la biblioteca personal de juegos de cada usuario. Registra qué juegos pertenecen a cada usuario y permite consultar su colección. Se comunica con el microservicio de **usuarios** para validar que el usuario exista antes de agregar un juego.

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| POST | `/api/biblioteca` | Agregar juego a la biblioteca |
| GET | `/api/biblioteca/usuario/{usuarioId}` | Ver biblioteca de un usuario |
| GET | `/api/biblioteca/usuario/{usuarioId}/juego/{juegoId}` | Verificar si un usuario tiene un juego |


## Reglas de negocio
- El usuario debe existir en el microservicio de usuarios.
- Un usuario no puede tener el mismo juego dos veces en su biblioteca.
- La fecha de adquisición se registra automáticamente al agregar el juego.

## Comunicación entre microservicios
Consume el microservicio de **usuarios** (`http://localhost:8080`) mediante **Feign Client** para validar que el usuario exista antes de agregar el juego a la biblioteca.

## Tecnologías
- Spring Boot 3.4.5
- Spring Cloud OpenFeign
- Spring Data JPA + Hibernate
- Flyway (migraciones SQL)
- MySQL (Laragon)
- Bean Validation (JSR 380)
- Lombok
