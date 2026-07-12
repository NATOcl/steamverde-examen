package steamverde.restringidos.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import steamverde.restringidos.dto.RestringidoItemRequestDTO;
import steamverde.restringidos.model.RestringidoItem;
import steamverde.restringidos.service.RestringidoItemService;

import java.util.List;
import java.util.stream.Collectors;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/restringidos")
@RequiredArgsConstructor
public class RestringidoItemController {

    private final RestringidoItemService service;

    @PostMapping
    public ResponseEntity<EntityModel<RestringidoItem>> crear(@Valid @RequestBody RestringidoItemRequestDTO dto) {
        RestringidoItem item = service.agregar(dto);
        EntityModel<RestringidoItem> model = EntityModel.of(item,
                linkTo(methodOn(RestringidoItemController.class).listarPorUsuario(item.getUsuarioId())).withRel("restringidos-usuario"),
                linkTo(methodOn(RestringidoItemController.class).existe(item.getUsuarioId(), item.getRestringidoId())).withRel("verificar"),
                linkTo(methodOn(RestringidoItemController.class).eliminar(item.getUsuarioId(),item.getRestringidoId())).withRel("eliminar"));
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<CollectionModel<EntityModel<RestringidoItem>>> listarPorUsuario(@PathVariable Long usuarioId) {
        List<EntityModel<RestringidoItem>> items = service.listarPorUsuarioId(usuarioId)
                .stream()
                .map(i -> EntityModel.of(i,
                        linkTo(methodOn(RestringidoItemController.class).existe(usuarioId, i.getRestringidoId())).withRel("verificar"),
                        linkTo(methodOn(RestringidoItemController.class).eliminar(usuarioId, i.getRestringidoId())).withRel("eliminar")
                ))
                .collect(Collectors.toList());
        CollectionModel<EntityModel<RestringidoItem>> collection = CollectionModel.of(items,
                linkTo(methodOn(RestringidoItemController.class).listarPorUsuario(usuarioId)).withSelfRel()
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
