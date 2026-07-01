package steamverde.bloqueados.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import steamverde.bloqueados.dto.BloqueadoItemRequestDTO;
import steamverde.bloqueados.model.BloqueadoItem;
import steamverde.bloqueados.service.BloqueadoItemService;

import java.util.List;

@RestController
@RequestMapping("/api/bloqueados")
@RequiredArgsConstructor
public class BloqueadoItemController {

    private final BloqueadoItemService service;

    @PostMapping
    public ResponseEntity<BloqueadoItem> crear(@Valid @RequestBody BloqueadoItemRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.agregar(dto));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<BloqueadoItem>> listarPorUsuario(@PathVariable Long usuarioId) {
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
