package steamverde.biblioteca.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import steamverde.biblioteca.dto.BibliotecaItemRequestDTO;
import steamverde.biblioteca.model.BibliotecaItem;
import steamverde.biblioteca.service.BibliotecaService;

import java.util.List;
import java.util.stream.Collectors;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController// Define que esta clase funcionará como controlador REST
@RequestMapping("/api/biblioteca")// Todas las rutas comenzarán con /api/biblioteca
@RequiredArgsConstructor// Lombok genera automáticamente el constructor
public class BibliotecaController {

    private final BibliotecaService bibliotecaService;// Servicio encargado de la logica de negocio de la biblioteca


    @PostMapping// Maneja peticiones HTTP POST
    public ResponseEntity<EntityModel<BibliotecaItem>> agregar(@Valid @RequestBody BibliotecaItemRequestDTO dto) {
        BibliotecaItem item = bibliotecaService.agregarJuego(dto);
        EntityModel<BibliotecaItem> model = EntityModel.of(item,
                linkTo(methodOn(BibliotecaController.class).listar(item.getUsuarioId())).withRel("biblioteca-usuario"),
                linkTo(methodOn(BibliotecaController.class).tieneJuego(item.getUsuarioId(), item.getJuegoId())).withRel("verificar"));
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    @GetMapping("/usuario/{usuarioId}")// Maneja peticiones GET para listar la biblioteca de un usuario
    public ResponseEntity<CollectionModel<EntityModel<BibliotecaItem>>> listar(@PathVariable Long usuarioId) {
        List<EntityModel<BibliotecaItem>> items = bibliotecaService.listarPorUsuario(usuarioId)
                .stream()
                .map(i -> EntityModel.of(i,
                        linkTo(methodOn(BibliotecaController.class).tieneJuego(usuarioId,i.getJuegoId())).withRel("verificar")
                ))
                .collect(Collectors.toList());
        CollectionModel<EntityModel<BibliotecaItem>> collection = CollectionModel.of(items,
                linkTo(methodOn(BibliotecaController.class).listar(usuarioId)).withSelfRel());
        return ResponseEntity.ok(collection);
    }


    @GetMapping("/usuario/{usuarioId}/juego/{juegoId}")// Maneja peticiones GET con usuarioId y juegoId
    public ResponseEntity<Boolean> tieneJuego(@PathVariable Long usuarioId,// Obtiene el ID del usuario desde la URL
                                              @PathVariable Long juegoId) {// Obtiene el ID del juego desde la URL
        return ResponseEntity.ok(bibliotecaService.tieneJuego(usuarioId, juegoId));// Retorna true o false dependiendo si el usuario posee el juego
    }
}
