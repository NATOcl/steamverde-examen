package steamverde.bloqueados.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import steamverde.bloqueados.dto.BloqueadoItemRequestDTO;
import steamverde.bloqueados.model.BloqueadoItem;
import steamverde.bloqueados.service.BloqueadoItemService;

import java.util.List;
import java.util.stream.Collectors;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/bloqueados")
@RequiredArgsConstructor
public class BloqueadoItemController {

    private final BloqueadoItemService service;

    @PostMapping
    public ResponseEntity<EntityModel<BloqueadoItem>> crear(@Valid @RequestBody BloqueadoItemRequestDTO dto) {
        BloqueadoItem item = service.agregar(dto);
        EntityModel<BloqueadoItem> model = EntityModel.of(item,
                linkTo(methodOn(BloqueadoItemController.class).listarPorUsuario(item.getUsuarioId())).withRel("bloqueados-usuario"),
                linkTo(methodOn(BloqueadoItemController.class).existe(item.getUsuarioId(),item.getBloqueadoId())).withRel("verificar"),
                linkTo(methodOn(BloqueadoItemController.class).eliminar(item.getUsuarioId(),item.getBloqueadoId())).withRel("eliminar"));
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<CollectionModel<EntityModel<BloqueadoItem>>> listarPorUsuario(@PathVariable Long usuarioId) {
        List<EntityModel<BloqueadoItem>> items = service.listarPorUsuarioId(usuarioId)
                .stream()
                .map(i -> EntityModel.of(i,
                        linkTo(methodOn(BloqueadoItemController.class).existe(usuarioId,i.getBloqueadoId())).withRel("verificar"),
                        linkTo(methodOn(BloqueadoItemController.class).eliminar(usuarioId,i.getBloqueadoId())).withRel("eliminar")
                ))
                .collect(Collectors.toList());
        CollectionModel<EntityModel<BloqueadoItem>> collection = CollectionModel.of(items,
                linkTo(methodOn(BloqueadoItemController.class).listarPorUsuario(usuarioId)).withSelfRel()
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
