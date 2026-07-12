package steamverde.favorito.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import steamverde.favorito.dto.FavoritoItemRequestDTO;
import steamverde.favorito.model.FavoritoItem;
import steamverde.favorito.service.FavoritoItemService;

import java.util.List;
import java.util.stream.Collectors;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/favoritos")
@RequiredArgsConstructor
public class FavoritoItemController {

    private final FavoritoItemService service;

    @PostMapping
    public ResponseEntity<EntityModel<FavoritoItem>> crear(@Valid @RequestBody FavoritoItemRequestDTO dto) {
        FavoritoItem item = service.agregar(dto);
        EntityModel<FavoritoItem> model = EntityModel.of(item,
                linkTo(methodOn(FavoritoItemController.class).listarPorUsuario(item.getUsuarioId())).withRel("favoritos-usuario"),
                linkTo(methodOn(FavoritoItemController.class).existe(item.getUsuarioId(), item.getJuegoId())).withRel("verificar"),
                linkTo(methodOn(FavoritoItemController.class).eliminar(item.getUsuarioId(),item.getJuegoId())).withRel("eliminar"));
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<CollectionModel<EntityModel<FavoritoItem>>> listarPorUsuario(@PathVariable Long usuarioId) {
        List<EntityModel<FavoritoItem>> items = service.listarPorUsuarioId(usuarioId)
                .stream()
                .map(i -> EntityModel.of(i,
                        linkTo(methodOn(FavoritoItemController.class).existe(usuarioId, i.getJuegoId())).withRel("verificar"),
                        linkTo(methodOn(FavoritoItemController.class).eliminar(usuarioId, i.getJuegoId())).withRel("eliminar")
                ))
                .collect(Collectors.toList());
        CollectionModel<EntityModel<FavoritoItem>> collection = CollectionModel.of(items,
                linkTo(methodOn(FavoritoItemController.class).listarPorUsuario(usuarioId)).withSelfRel()
        );
        return ResponseEntity.ok(collection);
    }

    @GetMapping("/usuario/{usuarioId}/existe/{otroId}")
    public ResponseEntity<Boolean> existe(@PathVariable Long usuarioId, @PathVariable Long otroId) {
        return ResponseEntity.ok(service.existe(usuarioId, otroId));
    }

    @DeleteMapping("/usuario/{usuarioId}/{otroId}")
    public ResponseEntity<Void> eliminar(@PathVariable Long usuarioId, @PathVariable Long otroId) {
        service.eliminar(usuarioId, otroId);
        return ResponseEntity.noContent().build();
    }
}
