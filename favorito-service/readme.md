# Favorito Service

## Descripción
Gestión de juegos favoritos del usuario

## Puerto
`8088`

## Endpoints


- POST /api/favoritos - Marcar juego como favorito
- GET /api/favoritos/usuario/{usuarioId} - Listar favoritos de un usuario
- GET /api/favoritos/usuario/{usuarioId}/existe/{juegoId} - Verificar si es favorito
- DELETE /api/favoritos/usuario/{usuarioId}/{juegoId} - Remover de favoritos


## Configuración
El servicio se registra automáticamente en Eureka y se comunica con otros microservicios usando OpenFeign.

### Variables de entorno requeridas:
- `PORT`: Puerto en el que ejecutar el servicio (default: 8088)
- `DATABASE_URL`: URL de conexión a MySQL
- `DATABASE_USERNAME`: Usuario de base de datos
- `DATABASE_PASSWORD`: Contraseña de base de datos
- `EUREKA_URL`: URL del servidor Eureka
- `USUARIOS_SERVICE_URL`: URL del servicio de usuarios para validaciones

## Construcción
```bash
mvn clean install
```

## Ejecución
```bash
java -jar target/favorito-0.0.1-SNAPSHOT.jar
```

## Documentación API
La documentación Swagger está disponible en: `http://localhost:8088/swagger-ui.html`
