package steamverde.juegos.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import steamverde.juegos.dto.JuegoRequestDTO;
import steamverde.juegos.model.Juego;
import steamverde.juegos.service.JuegoService;

import java.util.List;
import java.util.stream.Collectors;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/juegos")
@RequiredArgsConstructor
public class JuegoController { // Controlador REST encargado de manejar las peticiones relacionadas con juegos

    private final JuegoService juegoService;// Servicio que contiene la lógica de negocio de juegos


    @PostMapping
    public ResponseEntity<EntityModel<Juego>> crear(@Valid @RequestBody JuegoRequestDTO dto) {
        Juego juego = juegoService.guardarJuego(dto);
        EntityModel<Juego> model = EntityModel.of(juego,
                linkTo(methodOn(JuegoController.class).buscarPorId(juego.getId())).withSelfRel(),
                linkTo(methodOn(JuegoController.class).listar()).withRel("todos-los-juegos"),
                linkTo(methodOn(JuegoController.class).eliminar(juego.getId())).withRel("eliminar"));
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    @GetMapping// Maneja peticiones HTTP GET para listar todos los juegos
    public ResponseEntity<CollectionModel<EntityModel<Juego>>> listar() {
        List<EntityModel<Juego>> juegos = juegoService.listarTodos()
                .stream()
                .map(j -> EntityModel.of(j,
                        linkTo(methodOn(JuegoController.class).buscarPorId(j.getId())).withSelfRel(),
                        linkTo(methodOn(JuegoController.class).eliminar(j.getId())).withRel("eliminar")
                ))
                .collect(Collectors.toList());
        CollectionModel<EntityModel<Juego>> collection = CollectionModel.of(juegos,
                linkTo(methodOn(JuegoController.class).listar()).withSelfRel()
        );
        return ResponseEntity.ok(collection);
    }// Retorna la lista de todos los juegos

    @GetMapping("/{id}") // Maneja peticiones GET para buscar un juego por ID
    public ResponseEntity<EntityModel<Juego>> buscarPorId(@PathVariable Long id) {
        Juego juego = juegoService.obtenerPorId(id);
        EntityModel<Juego> model = EntityModel.of(juego,
                linkTo(methodOn(JuegoController.class).buscarPorId(id)).withSelfRel(),
                linkTo(methodOn(JuegoController.class).listar()).withRel("todos-los-juegos"),
                linkTo(methodOn(JuegoController.class).eliminar(id)).withRel("eliminar"));
        return ResponseEntity.ok(model);
    }

    // CORRECCIÓN: Se agregan los métodos PUT y DELETE que faltaban (CRUD incompleto)
    @PutMapping("/{id}")// Maneja peticiones PUT para actualizar un juego
    public ResponseEntity<Juego> actualizar(@PathVariable Long id,// Obtiene el ID desde la URL// Obtiene el ID desde la URL
                                            @Valid @RequestBody JuegoRequestDTO dto) {// Recibe y valida los nuevos datos del juego
        return ResponseEntity.ok(juegoService.actualizarJuego(id, dto));// Actualiza el juego y retorna el resultado
    }

    @DeleteMapping("/{id}")// Maneja peticiones DELETE para eliminar un juego
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        juegoService.eliminarJuego(id);// Elimina el juego
        return ResponseEntity.noContent().build();// Retorna código HTTP 204 NO CONTENT
    }
}
