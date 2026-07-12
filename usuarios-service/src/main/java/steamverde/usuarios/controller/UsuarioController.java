package steamverde.usuarios.controller;

import steamverde.usuarios.dto.UsuarioRequestDTO;
import steamverde.usuarios.dto.UsuarioResponseDTO;
import steamverde.usuarios.service.UsuarioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<EntityModel<UsuarioResponseDTO>> crear(@Valid @RequestBody UsuarioRequestDTO dto) {
        UsuarioResponseDTO usuario = usuarioService.crear(dto);
        EntityModel<UsuarioResponseDTO> model = EntityModel.of(usuario,
                linkTo(methodOn(UsuarioController.class).obtenerPorId(usuario.getId())).withSelfRel(),
                linkTo(methodOn(UsuarioController.class).listar()).withRel("todos-los-usuarios"),
                linkTo(methodOn(UsuarioController.class).eliminar(usuario.getId())).withRel("eliminar"));
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<UsuarioResponseDTO>> obtenerPorId(@PathVariable Long id) {
        UsuarioResponseDTO usuario = usuarioService.obtenerPorId(id);
        EntityModel<UsuarioResponseDTO> model = EntityModel.of(usuario,
                linkTo(methodOn(UsuarioController.class).obtenerPorId(id)).withSelfRel(),
                linkTo(methodOn(UsuarioController.class).listar()).withRel("todos-los-usuarios"),
                linkTo(methodOn(UsuarioController.class).eliminar(id)).withRel("eliminar"));
        return ResponseEntity.ok(model);
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<UsuarioResponseDTO>>> listar() {
        List<EntityModel<UsuarioResponseDTO>> usuarios = usuarioService.listar()
                .stream()
                .map(u -> EntityModel.of(u,
                        linkTo(methodOn(UsuarioController.class).obtenerPorId(u.getId())).withSelfRel(),
                        linkTo(methodOn(UsuarioController.class).eliminar(u.getId())).withRel("eliminar")
                ))
                .collect(Collectors.toList());
        CollectionModel<EntityModel<UsuarioResponseDTO>> collection = CollectionModel.of(usuarios,
                linkTo(methodOn(UsuarioController.class).listar()).withSelfRel());
        return ResponseEntity.ok(collection);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<UsuarioResponseDTO>> actualizar(@PathVariable Long id,
                                                         @Valid @RequestBody UsuarioRequestDTO dto) {
        UsuarioResponseDTO usuario = usuarioService.actualizar(id, dto);
        EntityModel<UsuarioResponseDTO> model = EntityModel.of(usuario,
                linkTo(methodOn(UsuarioController.class).obtenerPorId(id)).withSelfRel(),
                linkTo(methodOn(UsuarioController.class).listar()).withRel("todos-los-usuarios"));
        return ResponseEntity.ok(model);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/validar")
    public ResponseEntity<Void> validar(@PathVariable Long id) {
        usuarioService.obtenerPorId(id);
        return ResponseEntity.ok().build();
    }
}