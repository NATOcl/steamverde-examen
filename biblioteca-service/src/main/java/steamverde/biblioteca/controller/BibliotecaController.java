package steamverde.biblioteca.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import steamverde.biblioteca.dto.BibliotecaItemRequestDTO;
import steamverde.biblioteca.model.BibliotecaItem;
import steamverde.biblioteca.service.BibliotecaService;

import java.util.List;

@RestController// Define que esta clase funcionará como controlador REST
@RequestMapping("/api/biblioteca")// Todas las rutas comenzarán con /api/biblioteca
@RequiredArgsConstructor// Lombok genera automáticamente el constructor
public class BibliotecaController {

    private final BibliotecaService bibliotecaService;// Servicio encargado de la lógica de negocio de la biblioteca

    // CORRECCIÓN: Recibe DTO con @Valid en vez de la entidad directamente
    @PostMapping// Maneja peticiones HTTP POST
    public ResponseEntity<BibliotecaItem> agregar(@Valid @RequestBody BibliotecaItemRequestDTO dto) {// Recibe y valida los datos enviados desde el cliente
        return ResponseEntity.status(HttpStatus.CREATED).body(bibliotecaService.agregarJuego(dto));// Agrega el juego a la biblioteca y retorna HTTP 201 CREATED
    }

    @GetMapping("/usuario/{usuarioId}")// Maneja peticiones GET para listar la biblioteca de un usuario
    public ResponseEntity<List<BibliotecaItem>> listar(@PathVariable Long usuarioId) {// Obtiene el ID del usuario desde la URL
        return ResponseEntity.ok(bibliotecaService.listarPorUsuario(usuarioId));// Retorna la lista de juegos de la biblioteca del usuario
    }

    // CORRECCIÓN: Se agrega endpoint para verificar si un juego está en la biblioteca
    @GetMapping("/usuario/{usuarioId}/juego/{juegoId}")// Maneja peticiones GET con usuarioId y juegoId
    public ResponseEntity<Boolean> tieneJuego(@PathVariable Long usuarioId,// Obtiene el ID del usuario desde la URL
                                              @PathVariable Long juegoId) {// Obtiene el ID del juego desde la URL
        return ResponseEntity.ok(bibliotecaService.tieneJuego(usuarioId, juegoId));// Retorna true o false dependiendo si el usuario posee el juego
    }
}
