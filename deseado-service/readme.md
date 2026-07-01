# Deseado Service

## Descripción
Gestión de lista de deseos de juegos

## Puerto
`8089`

## Endpoints


- POST /api/deseados - Agregar juego a la lista de deseos
- GET /api/deseados/usuario/{usuarioId} - Listar deseos de un usuario
- GET /api/deseados/usuario/{usuarioId}/existe/{juegoId} - Verificar si está en deseos
- DELETE /api/deseados/usuario/{usuarioId}/{juegoId} - Remover de deseos


## Configuración
El servicio se registra automáticamente en Eureka y se comunica con otros microservicios usando OpenFeign.

### Variables de entorno requeridas:
- `PORT`: Puerto en el que ejecutar el servicio (default: 8089)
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
java -jar target/deseado-0.0.1-SNAPSHOT.jar
```

## Documentación API
La documentación Swagger está disponible en: `http://localhost:8089/swagger-ui.html`
