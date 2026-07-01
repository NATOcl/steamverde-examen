# Microservicio: Carrito
**Puerto:** `8083` | **Base de datos:** `steam_verde`

## ¿Qué hace?
Gestiona el carrito de compras de cada usuario. Permite agregar juegos al carrito, consultar su contenido y eliminar items. Se comunica con el microservicio de **usuarios** mediante Feign Client para validar que el usuario exista antes de agregar items.

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| POST | `/api/carrito` | Agregar un juego al carrito |
| GET | `/api/carrito/usuario/{usuarioId}` | Ver carrito de un usuario |
| DELETE | `/api/carrito/{id}` | Eliminar un item del carrito |

## Reglas de negocio
- El usuario debe existir en el microservicio de usuarios.
- La cantidad mínima es 1.

## Comunicación entre microservicios
Consume el microservicio de **usuarios** (`http://localhost:8080`) mediante **Feign Client** para validar que el usuario exista antes de agregar al carrito.

## Tecnologías
- Spring Boot 3.4.5
- Spring Cloud OpenFeign
- Spring Data JPA + Hibernate
- Flyway (migraciones SQL)
- MySQL (Laragon)
- Bean Validation (JSR 380)
- Lombok
