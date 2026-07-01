# SteamVerde - Guia de Despliegue en Render

## Dependencias agregadas (desde APLICACION_RENDER)

Cada microservicio ahora incluye:

| Dependencia | Artefacto Maven | Por que |
|---|---|---|
| `spring-boot-starter-actuator` | todos los servicios | Health checks para Render (`/actuator/health`) |
| `spring-boot-starter-hateoas` | todos los servicios | HATEOAS en respuestas REST |
| `springdoc-openapi-starter-webmvc-ui:2.8.9` | todos los servicios | Documentacion Swagger (`/swagger-ui.html`) |
| `net.datafaker:datafaker:2.4.3` | juegos, biblioteca, carrito, resenas | Datos de prueba realistas |
| `spring-boot-starter-webflux` | usuarios, biblioteca, carrito, resenas | WebClient para llamadas reactivas |
| `spring-cloud-starter-loadbalancer` | usuarios, biblioteca, carrito, resenas, gateway | Balanceo de carga lb:// |
| `spring-boot-starter-actuator` | gateway | Health y metricas del gateway |

## Variables de entorno soportadas

| Variable | Default | Descripcion |
|---|---|---|
| `PORT` | segun servicio | Puerto del servidor (Render lo inyecta) |
| `DATABASE_URL` | mysql://localhost/steam_verde | URL de la base de datos |
| `DATABASE_USERNAME` | root | Usuario de la base de datos |
| `DATABASE_PASSWORD` | (vacio) | Contrasena de la base de datos |
| `EUREKA_URL` | http://localhost:8761/eureka/ | URL del servidor Eureka |
| `EUREKA_ENABLED` | true | Activar/desactivar Eureka |
| `JWT_SECRET` | (clave por defecto) | Secreto JWT (usuarios-service) |

## Orden de inicio local

1. eureka-server (puerto 8761)
2. juegos-service (8081)
3. usuarios-service (8080)
4. biblioteca-service (8084)
5. carrito-service (8083)
6. resenas-service (8085)
7. gateway-service (8090)

## Endpoints Swagger por servicio

- Juegos:    http://localhost:8081/swagger-ui.html
- Usuarios:  http://localhost:8080/swagger-ui.html
- Biblioteca: http://localhost:8084/swagger-ui.html
- Carrito:   http://localhost:8083/swagger-ui.html
- Resenas:   http://localhost:8085/swagger-ui.html

## Despliegue en Render

1. Subir el proyecto a un repositorio GitHub
2. En Render, crear un nuevo "Blueprint" y apuntar al `render.yaml`
3. Render creara automaticamente todos los servicios y bases de datos
