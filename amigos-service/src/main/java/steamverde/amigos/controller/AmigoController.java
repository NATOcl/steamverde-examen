package steamverde.amigos.controller;

import steamverde.amigos.dto.AmigoRequestDTO;
import steamverde.amigos.model.Amigo;
import steamverde.amigos.service.AmigoService;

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
@RequestMapping("/api/amigos")
@RequiredArgsConstructor
public class AmigoController {

    private final AmigoService amigoService;

    @PostMapping
    public ResponseEntity<EntityModel<Amigo>> agregarAmigo(@Valid @RequestBody AmigoRequestDTO dto) {
        Amigo amigo = amigoService.agregarAmigo(dto);
        EntityModel<Amigo> model = EntityModel.of(amigo,
                linkTo(methodOn(AmigoController.class).listarAmigos(amigo.getUsuarioId())).withRel("amigos-usuario"),
                linkTo(methodOn(AmigoController.class).esAmigo(amigo.getUsuarioId(), amigo.getAmigoId())).withRel("verificar"),
                linkTo(methodOn(AmigoController.class).eliminarAmigo(amigo.getUsuarioId(), amigo.getAmigoId())).withRel("eliminar"));
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<CollectionModel<EntityModel<Amigo>>> listarAmigos(@PathVariable Long usuarioId) {
        List<EntityModel<Amigo>> amigos = amigoService.listarAmigosPorUsuario(usuarioId)
                .stream()
                .map(a -> EntityModel.of(a,
                        linkTo(methodOn(AmigoController.class).esAmigo(usuarioId, a.getAmigoId())).withRel("verificiar"),
                        linkTo(methodOn(AmigoController.class).eliminarAmigo(usuarioId,a.getAmigoId())).withRel("eliminar")
                ))
                .collect(Collectors.toList());
        CollectionModel<EntityModel<Amigo>> collection = CollectionModel.of(amigos,
                linkTo(methodOn(AmigoController.class).listarAmigos(usuarioId)).withSelfRel()
        );
        return ResponseEntity.ok(collection);
    }

    @GetMapping("/usuario/{usuarioId}/amigo/{amigoId}")
    public ResponseEntity<Boolean> esAmigo(@PathVariable Long usuarioId,
                                           @PathVariable Long amigoId) {
        return ResponseEntity.ok(amigoService.esAmigo(usuarioId, amigoId));
    }

    @DeleteMapping("/usuario/{usuarioId}/amigo/{amigoId}")
    public ResponseEntity<Void> eliminarAmigo(@PathVariable Long usuarioId,
                                              @PathVariable Long amigoId) {
        amigoService.eliminarAmigo(usuarioId, amigoId);
        return ResponseEntity.noContent().build();
    }
}
