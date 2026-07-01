# Amigos Service

## Descripción
Gestión de relaciones de amistad entre usuarios

## Puerto
`8085`

## Endpoints


- POST /api/amigos - Agregar un amigo
- GET /api/amigos/usuario/{usuarioId} - Listar amigos de un usuario
- GET /api/amigos/usuario/{usuarioId}/amigo/{amigoId} - Verificar si es amigo
- DELETE /api/amigos/usuario/{usuarioId}/amigo/{amigoId} - Eliminar amigo


## Configuración
El servicio se registra automáticamente en Eureka y se comunica con otros microservicios usando OpenFeign.

### Variables de entorno requeridas:
- `PORT`: Puerto en el que ejecutar el servicio (default: 8085)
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
java -jar target/amigos-0.0.1-SNAPSHOT.jar
```

## Documentación API
La documentación Swagger está disponible en: `http://localhost:8085/swagger-ui.html`
