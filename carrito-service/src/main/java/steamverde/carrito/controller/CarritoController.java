package steamverde.carrito.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import steamverde.carrito.dto.CarritoItemRequestDTO;
import steamverde.carrito.model.CarritoItem;
import steamverde.carrito.service.CarritoServiceImpl;

import java.util.List;
import java.util.stream.Collectors;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;


@RestController// Define que esta clase funcionará como controlador REST
@RequestMapping("/api/carrito")// Todas las rutas comenzarán con /api/carrito
@RequiredArgsConstructor// Lombok genera automáticamente el constructor
public class CarritoController {

    private final CarritoServiceImpl carritoService; // Servicio encargado de la lógica de negocio del carrito

    // Agregar un ítem al carrito
    @PostMapping// Maneja peticiones HTTP POST
    public ResponseEntity<EntityModel<CarritoItem>> agregar(@Valid @RequestBody CarritoItemRequestDTO dto) {
        CarritoItem item = CarritoItem.builder()
                .usuarioId(dto.getUsuarioId())
                .juegoId(dto.getJuegoId())
                .cantidad(dto.getCantidad())
                .build();
        CarritoItem guardado = carritoService.agregarAlCarrito(item);
        EntityModel<CarritoItem> model = EntityModel.of(guardado,
                linkTo(methodOn(CarritoController.class).obtenerCarrito(guardado.getUsuarioId())).withRel("carrito-usuario"),
                linkTo(methodOn(CarritoController.class).eliminar(guardado.getId())).withRel("eliminar"));
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    // Ver el carrito de un usuario
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<CollectionModel<EntityModel<CarritoItem>>> obtenerCarrito(@PathVariable Long usuarioId) {
        List<EntityModel<CarritoItem>> items= carritoService.obtenerCarrito(usuarioId)
                .stream()
                .map(i -> EntityModel.of(i,
                        linkTo(methodOn(CarritoController.class).eliminar(i.getId())).withRel("eliminar")
                ))
                .collect(Collectors.toList());
        CollectionModel<EntityModel<CarritoItem>> collection = CollectionModel.of(items,
                linkTo(methodOn(CarritoController.class).obtenerCarrito(usuarioId)).withSelfRel()
        );
        return ResponseEntity.ok(collection);
    }

    // Eliminar un ítem del carrito
    @DeleteMapping("/{id}") // Maneja peticiones DELETE
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {// Obtiene el ID del ítem desde la URL
        carritoService.eliminarItem(id);// Elimina el ítem del carrito
        return ResponseEntity.noContent().build();// Retorna HTTP 204 NO CONTENT
    }
}
