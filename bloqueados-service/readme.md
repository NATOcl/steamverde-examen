# Bloqueados Service

## Descripción
Gestión de usuarios bloqueados

## Puerto
`8086`

## Endpoints


- POST /api/bloqueados - Bloquear un usuario
- GET /api/bloqueados/usuario/{usuarioId} - Listar bloqueados de un usuario
- GET /api/bloqueados/usuario/{usuarioId}/existe/{bloqueadoId} - Verificar si está bloqueado
- DELETE /api/bloqueados/usuario/{usuarioId}/{bloqueadoId} - Desbloquear usuario


## Configuración
El servicio se registra automáticamente en Eureka y se comunica con otros microservicios usando OpenFeign.

### Variables de entorno requeridas:
- `PORT`: Puerto en el que ejecutar el servicio (default: 8086)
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
java -jar target/bloqueados-0.0.1-SNAPSHOT.jar
```

## Documentación API
La documentación Swagger está disponible en: `http://localhost:8086/swagger-ui.html`
