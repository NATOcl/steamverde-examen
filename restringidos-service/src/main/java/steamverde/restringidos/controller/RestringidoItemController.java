package steamverde.restringidos.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import steamverde.restringidos.dto.RestringidoItemRequestDTO;
import steamverde.restringidos.model.RestringidoItem;
import steamverde.restringidos.service.RestringidoItemService;

import java.util.List;

@RestController
@RequestMapping("/api/restringidos")
@RequiredArgsConstructor
public class RestringidoItemController {

    private final RestringidoItemService service;

    @PostMapping
    public ResponseEntity<RestringidoItem> crear(@Valid @RequestBody RestringidoItemRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.agregar(dto));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<RestringidoItem>> listarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(service.listarPorUsuarioId(usuarioId));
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
