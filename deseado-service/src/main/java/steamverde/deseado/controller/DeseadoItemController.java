package steamverde.deseado.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import steamverde.deseado.dto.DeseadoItemRequestDTO;
import steamverde.deseado.model.DeseadoItem;
import steamverde.deseado.service.DeseadoItemService;

import java.util.List;

@RestController
@RequestMapping("/api/deseados")
@RequiredArgsConstructor
public class DeseadoItemController {

    private final DeseadoItemService service;

    @PostMapping
    public ResponseEntity<DeseadoItem> crear(@Valid @RequestBody DeseadoItemRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.agregar(dto));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<DeseadoItem>> listarPorUsuario(@PathVariable Long usuarioId) {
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
