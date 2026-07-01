# SteamVerde — Integración de Eureka, Gateway, JWT, DataFaker y Testing

## Resumen de lo agregado

| Componente | Dónde | Qué hace |
|---|---|---|
| **Eureka Server** | proyecto nuevo (puerto 8761) | Registro y descubrimiento de microservicios |
| **Gateway** | proyecto nuevo (puerto 8090) | Punto de entrada único, redirige por nombre vía Eureka |
| **JWT (Token)** | solo `usuarios` | Login genera token; endpoints protegidos requieren `Authorization: Bearer <token>` |
| **DataFaker** | solo `usuarios` | Genera 5 usuarios de prueba al arrancar si la tabla está vacía |
| **Testing** | solo `usuarios` | Tests unitarios (Mockito) + integración (MockMvc) |
| **Eureka Client** | en los 5 microservicios | Cada uno se registra en Eureka al arrancar |

---

## Pasos de instalación

### 1. Eureka Server (proyecto nuevo)
1. Crear proyecto nuevo en IntelliJ: `eureka-server`
2. Copiar `eureka-server/pom.xml`, `EurekaServerApplication.java` y `application.properties`
3. Arrancar primero que todos los demás
4. Verificar en navegador: `http://localhost:8761` — debe mostrar el dashboard de Eureka

### 2. Gateway (proyecto nuevo)
1. Crear proyecto nuevo en IntelliJ: `gateway-service`
2. Copiar `gateway-service/pom.xml`, `GatewayApplication.java` y `application.properties`
3. Arrancar después de Eureka

### 3. Usuarios (modificar existente)
1. Reemplazar `pom.xml` completo (agrega Security, JWT, DataFaker, Eureka, Testing)
2. Reemplazar `application.properties`
3. Reemplazar `UsuariosApplication.java` (agrega `@EnableDiscoveryClient`)
4. Reemplazar `UsuarioServiceImpl.java` (agrega encriptación BCrypt)
5. Agregar archivos nuevos:
   - `security/JwtUtil.java`
   - `security/JwtAuthFilter.java`
   - `security/SecurityConfig.java`
   - `dto/LoginRequestDTO.java`
   - `dto/LoginResponseDTO.java`
   - `controller/AuthController.java`
   - `config/DataFakerLoader.java`
6. Agregar tests:
   - `test/.../service/UsuarioServiceImplTest.java`
   - `test/.../controller/UsuarioControllerIntegrationTest.java`

### 4. Juegos (modificar existente)
1. Reemplazar `pom.xml` completo (corrige versión 4.0.6→3.4.5, agrega Eureka)
2. Reemplazar `application.properties` (cambia nombre a `juegos-service`, agrega Eureka)
3. Reemplazar `JuegosApplication.java` (agrega `@EnableDiscoveryClient`)

### 5. Carrito, Biblioteca, Resenas (modificar existentes)
1. Agregar dependencia Eureka Client al `pom.xml` (ver `AGREGAR_EUREKA_A_POMS.txt`)
2. Reemplazar `application.properties` (cambia nombre a `*-service`, agrega Eureka)
3. Reemplazar `*Application.java` (agrega `@EnableDiscoveryClient`)

---

## Orden de arranque actualizado

```
1° Eureka Server   → 8761
2° Usuarios        → 8080
3° Juegos          → 8081
4° Carrito         → 8083
5° Biblioteca      → 8084
6° Resenas         → 8085
7° Gateway         → 8090
```

Esperar `Started ... in X seconds` en cada uno antes de continuar.
Verificar en `http://localhost:8761` que los 6 microservicios aparezcan como `UP`.

---

## Probar JWT en Postman

### 1. Registrar usuario (público, sin token)
```
POST http://localhost:8080/api/usuarios
Content-Type: application/json

{
  "nombre": "Juan Perez",
  "email": "juan@gmail.com",
  "password": "123456",
  "username": "juanp"
}
```

### 2. Login (público, genera el token)
```
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "email": "juan@gmail.com",
  "password": "123456"
}
```
Respuesta:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "tipo": "Bearer",
  "email": "juan@gmail.com"
}
```

### 3. Usar el token en endpoints protegidos
```
GET http://localhost:8080/api/usuarios
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

Sin el header `Authorization`, este endpoint retorna **401/403**.

---

## Probar el Gateway

Una vez todo registrado en Eureka, accede a través del Gateway en vez de los puertos individuales:

```
GET http://localhost:8090/usuarios/api/usuarios
GET http://localhost:8090/juegos/api/juegos
GET http://localhost:8090/carrito/api/carrito/usuario/1
GET http://localhost:8090/biblioteca/api/biblioteca/usuario/1
GET http://localhost:8090/resenas/api/resenas/juego/1
```

El Gateway quita el prefijo (`/usuarios`, `/juegos`, etc.) y redirige internamente al microservicio correspondiente usando el nombre registrado en Eureka.

---

## DataFaker — usuarios de prueba

Al arrancar usuarios por primera vez (tabla vacía), se crean automáticamente 5 usuarios falsos con:
- Nombre y email generados aleatoriamente (locale español)
- Username aleatorio
- **Contraseña por defecto: `123456`** (encriptada con BCrypt)

Puedes usar el email de cualquiera de estos usuarios para probar el login.

---

## Ejecutar los tests

En IntelliJ, clic derecho sobre la carpeta `src/test/java` del microservicio usuarios → **Run 'Tests in usuarios'**.

- `UsuarioServiceImplTest` — pruebas unitarias con Mockito (no requieren BD)
- `UsuarioControllerIntegrationTest` — pruebas de integración con MockMvc (requieren BD activa)
