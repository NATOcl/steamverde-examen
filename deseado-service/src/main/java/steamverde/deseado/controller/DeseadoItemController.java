package steamverde.deseado.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import steamverde.deseado.dto.DeseadoItemRequestDTO;
import steamverde.deseado.model.DeseadoItem;
import steamverde.deseado.service.DeseadoItemService;

import java.util.List;
import java.util.stream.Collectors;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/deseados")
@RequiredArgsConstructor
public class DeseadoItemController {

    private final DeseadoItemService service;

    @PostMapping
    public ResponseEntity<EntityModel<DeseadoItem>> crear(@Valid @RequestBody DeseadoItemRequestDTO dto) {
        DeseadoItem item = service.agregar(dto);
        EntityModel<DeseadoItem> model = EntityModel.of(item,
                linkTo(methodOn(DeseadoItemController.class).listarPorUsuario(item.getUsuarioId())).withRel("deseados-usuario"),
                linkTo(methodOn(DeseadoItemController.class).existe(item.getUsuarioId(), item.getJuegoId())).withRel("verificar"),
                linkTo(methodOn(DeseadoItemController.class).eliminar(item.getUsuarioId(), item.getJuegoId())).withRel("eliminar"));

        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<CollectionModel<EntityModel<DeseadoItem>>> listarPorUsuario(@PathVariable Long usuarioId) {
        List<EntityModel<DeseadoItem>> items = service.listarPorUsuarioId(usuarioId)
                .stream()
                .map(i -> EntityModel.of(i,
                        linkTo(methodOn(DeseadoItemController.class).existe(usuarioId, i.getJuegoId())).withRel("verificar"),
                        linkTo(methodOn(DeseadoItemController.class).eliminar(usuarioId,i.getJuegoId())).withRel("eliminar")
                ))
                .collect(Collectors.toList());
        CollectionModel<EntityModel<DeseadoItem>> collection = CollectionModel.of(items,
                linkTo(methodOn(DeseadoItemController.class).listarPorUsuario(usuarioId)).withSelfRel()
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
