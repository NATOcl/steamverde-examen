package steamverde.carrito.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import steamverde.carrito.dto.CarritoItemRequestDTO;
import steamverde.carrito.model.CarritoItem;
import steamverde.carrito.service.CarritoServiceImpl;

import java.util.List;

/**
 * CORRECCIÓN: El microservicio carrito NO tenía Controller definido.
 * Sin controller, el microservicio no expone ningún endpoint REST,
 * lo que lo hace completamente inoperable (IE 2.1.2 - CRUD no funciona).
 */
@RestController// Define que esta clase funcionará como controlador REST
@RequestMapping("/api/carrito")// Todas las rutas comenzarán con /api/carrito
@RequiredArgsConstructor// Lombok genera automáticamente el constructor
public class CarritoController {

    private final CarritoServiceImpl carritoService; // Servicio encargado de la lógica de negocio del carrito

    // Agregar un ítem al carrito
    @PostMapping// Maneja peticiones HTTP POST
    public ResponseEntity<CarritoItem> agregar(@Valid @RequestBody CarritoItemRequestDTO dto) { // Recibe y valida los datos enviados desde el cliente
        CarritoItem item = CarritoItem.builder()// Construye un objeto CarritoItem usando los datos del DTO
                .usuarioId(dto.getUsuarioId())// Asigna el ID del usuario
                .juegoId(dto.getJuegoId())// Asigna el ID del juego
                .cantidad(dto.getCantidad()) // Asigna la cantidad de productos
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(carritoService.agregarAlCarrito(item));// Guarda el ítem en el carrito y retorna HTTP 201 CREATED
    }

    // Ver el carrito de un usuario
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<CarritoItem>> obtenerCarrito(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(carritoService.obtenerCarrito(usuarioId));
    }

    // Eliminar un ítem del carrito
    @DeleteMapping("/{id}") // Maneja peticiones DELETE
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {// Obtiene el ID del ítem desde la URL
        carritoService.eliminarItem(id);// Elimina el ítem del carrito
        return ResponseEntity.noContent().build();// Retorna HTTP 204 NO CONTENT
    }
}
