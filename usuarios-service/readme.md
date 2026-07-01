# Microservicio: Usuarios
**Puerto:** `8080` | **Base de datos:** `steam_verde`

## ¿Qué hace?
Gestiona el registro y administración de los usuarios de la plataforma SteamVerde. Es el microservicio base del que dependen carrito, biblioteca y reseñas para validar que un usuario exista antes de operar.

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| POST | `/api/usuarios` | Crear un usuario |
| GET | `/api/usuarios` | Listar todos los usuarios |
| GET | `/api/usuarios/{id}` | Buscar usuario por ID |
| PUT | `/api/usuarios/{id}` | Actualizar un usuario |
| DELETE | `/api/usuarios/{id}` | Eliminar un usuario |


## Reglas de negocio
- El email debe ser único por usuario.
- El username debe ser único por usuario.
- No se puede crear un usuario con email ya registrado.

## Tecnologías
- Spring Boot 3.4.5
- Spring Data JPA + Hibernate
- Flyway (migraciones SQL)
- MySQL (Laragon)
- Bean Validation (JSR 380)
- Lombok
