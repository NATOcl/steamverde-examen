## Orden de inicio local 

1. eureka-server (puerto: 8761)
2. usuarios-service(puerto: 8080)
3. juegos-service (puerto: 8081)
4. carrito-service (puerto: 8083)
5. biblioteca-service (puerto: 8084)
6. resena-service (puerto: 8085)
7. restringidos-service (puerto: 8087)
8. favorito-service (puerto: 8088)
9. deseado-service (puerto: 8089)
10. getaway-service (puerto: 8090)
11. amigos-service (puerto: 8091)
12. bloqueados-service (puerto: 8086)

## Logica de cada Microservicio

1. usuarios-service:
El email debe ser unico por usuario, El usenarme debe ser unico, No se puede crear usuario con email/user ocupados.

2. juegos-service:
El nombre del juego debe ser unico,el precio debe ser mayor a 0, el stock debe ser mayor a 0.

3. carrito-service:
Debe existir un usuario valido, la cantidad minima es 1 y la maxima es determinada por el stock.

4. biblioteca-service:
El usario debe existir, el usuario no puede tener el juego dos veces,la fecha se registra automatimente.

5. resena-service:
El usuario debe existir, la clasificacion debe ser entre 1 y 5, el usuario no puede reseñar el mismo juego.

6. restringidos-service:
El ambos usuario deben existir, el usario que restringe y el restringido.

7. favorito-service:
Tanto como el usuario que registra el juego como favorito y el juego deben existir.

8. deseado-service:
Tanto como el usuario que registra el juego como desead y el juego deben existir.

9. amigos-service:
Tanto como el usario como el que deasea agregar como amigo deben existir.

10. bloqueados-service:
Tanto como el usuario y el usario a bloquear deben existir.