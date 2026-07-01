package steamverde.favorito.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import steamverde.favorito.dto.FavoritoItemRequestDTO;
import steamverde.favorito.model.FavoritoItem;
import steamverde.favorito.service.FavoritoItemService;

import java.util.List;

@RestController
@RequestMapping("/api/favoritos")
@RequiredArgsConstructor
public class FavoritoItemController {

    private final FavoritoItemService service;

    @PostMapping
    public ResponseEntity<FavoritoItem> crear(@Valid @RequestBody FavoritoItemRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.agregar(dto));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<FavoritoItem>> listarPorUsuario(@PathVariable Long usuarioId) {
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
