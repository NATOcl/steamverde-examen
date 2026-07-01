# Restringidos Service

## Descripción
Gestión de usuarios restringidos

## Puerto
`8087`

## Endpoints


- POST /api/restringidos - Restringir un usuario
- GET /api/restringidos/usuario/{usuarioId} - Listar restringidos de un usuario
- GET /api/restringidos/usuario/{usuarioId}/existe/{restringidoId} - Verificar si está restringido
- DELETE /api/restringidos/usuario/{usuarioId}/{restringidoId} - Remover restricción


## Configuración
El servicio se registra automáticamente en Eureka y se comunica con otros microservicios usando OpenFeign.

### Variables de entorno requeridas:
- `PORT`: Puerto en el que ejecutar el servicio (default: 8087)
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
java -jar target/restringidos-0.0.1-SNAPSHOT.jar
```

## Documentación API
La documentación Swagger está disponible en: `http://localhost:8087/swagger-ui.html`
