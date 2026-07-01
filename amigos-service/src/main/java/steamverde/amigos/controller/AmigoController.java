package steamverde.amigos.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import steamverde.amigos.dto.AmigoRequestDTO;
import steamverde.amigos.model.Amigo;
import steamverde.amigos.service.AmigoService;

import java.util.List;

@RestController
@RequestMapping("/api/amigos")
@RequiredArgsConstructor
public class AmigoController {

    private final AmigoService amigoService;

    @PostMapping
    public ResponseEntity<Amigo> agregarAmigo(@Valid @RequestBody AmigoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(amigoService.agregarAmigo(dto));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Amigo>> listarAmigos(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(amigoService.listarAmigosPorUsuario(usuarioId));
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
