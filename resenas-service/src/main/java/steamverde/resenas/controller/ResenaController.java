package steamverde.resenas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import steamverde.resenas.dto.ResenaRequestDTO;
import steamverde.resenas.model.Resena;
import steamverde.resenas.service.ResenaService;

import java.util.List;
import java.util.stream.Collectors;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController // Define que esta clase funcionará como controlador REST
@RequestMapping("/api/resenas")// Todas las rutas comenzarán con /api/resenas
@RequiredArgsConstructor// Lombok genera automáticamente el constructor
public class ResenaController {
    // Inyección del servicio de reseñas
    private final ResenaService resenaService;

    @PostMapping// Maneja peticiones HTTP POST
    public ResponseEntity<EntityModel<Resena>> crear(@Valid @RequestBody ResenaRequestDTO dto) {// Recibe y valida los datos enviados desde el cliente
        Resena resena = Resena.builder() // Construye un objeto Resena usando los datos del DTO
                .comentario(dto.getComentario())// Asigna el comentario
                .calificacion(dto.getCalificacion())// Asigna la calificación
                .usuarioId(dto.getUsuarioId())// Asigna el ID del usuario
                .juegoId(dto.getJuegoId())// Asigna el ID del juego
                .build();
        Resena guardada = resenaService.crearResena(resena);
        EntityModel<Resena> model = EntityModel.of(guardada,
                linkTo(methodOn(ResenaController.class).listar(guardada.getJuegoId())).withRel("resenas-juego"),
                linkTo(methodOn(ResenaController.class).listarPorUsuario(guardada.getUsuarioId())).withRel("resenas-usuario"));
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    @GetMapping("/juego/{juegoId}")// Obtiene reseñas según el ID del juego
    public ResponseEntity<CollectionModel<EntityModel<Resena>>> listar(@PathVariable Long juegoId) {
        List<EntityModel<Resena>> resenas = resenaService.listarPorJuego(juegoId)
                .stream()
                .map(r -> EntityModel.of(r,
                        linkTo(methodOn(ResenaController.class).listarPorUsuario(r.getUsuarioId())).withRel("resenas-usuario")
                ))
                .collect(Collectors.toList());
        CollectionModel<EntityModel<Resena>> collection = CollectionModel.of(resenas,
                linkTo(methodOn(ResenaController.class).listar(juegoId)).withSelfRel());
        return ResponseEntity.ok(collection);
    }

    @GetMapping("/usuario/{usuarioId}")// Obtiene reseñas según el ID del usuario
    public ResponseEntity<CollectionModel<EntityModel<Resena>>> listarPorUsuario(@PathVariable Long usuarioId) {
        List<EntityModel<Resena>> resenas = resenaService.listarPorUsuario(usuarioId)
                .stream()
                .map(r -> EntityModel.of(r,
                        linkTo(methodOn(ResenaController.class).listar(r.getJuegoId())).withRel("resenas-juego")
                ))
                .collect(Collectors.toList());
        CollectionModel<EntityModel<Resena>> collection =  CollectionModel.of(resenas,
                linkTo(methodOn(ResenaController.class).listarPorUsuario(usuarioId)).withSelfRel());
        return ResponseEntity.ok(collection);
    }
}
