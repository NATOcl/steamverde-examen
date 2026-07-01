package steamverde.resenas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import steamverde.resenas.dto.ResenaRequestDTO;
import steamverde.resenas.model.Resena;
import steamverde.resenas.service.ResenaService;

import java.util.List;

@RestController // Define que esta clase funcionará como controlador REST
@RequestMapping("/api/resenas")// Todas las rutas comenzarán con /api/resenas
@RequiredArgsConstructor// Lombok genera automáticamente el constructor
public class ResenaController {
    // Inyección del servicio de reseñas
    private final ResenaService resenaService;

    @PostMapping// Maneja peticiones HTTP POST
    public ResponseEntity<Resena> crear(@Valid @RequestBody ResenaRequestDTO dto) {// Recibe y valida los datos enviados desde el cliente
        Resena resena = Resena.builder() // Construye un objeto Resena usando los datos del DTO
                .comentario(dto.getComentario())// Asigna el comentario
                .calificacion(dto.getCalificacion())// Asigna la calificación
                .usuarioId(dto.getUsuarioId())// Asigna el ID del usuario
                .juegoId(dto.getJuegoId())// Asigna el ID del juego
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(resenaService.crearResena(resena)); // Retorna código HTTP 201 CREATED con la reseña creada
    }

    @GetMapping("/juego/{juegoId}")// Obtiene reseñas según el ID del juego
    public ResponseEntity<List<Resena>> listar(@PathVariable Long juegoId) {// Obtiene el ID del juego desde la URL
        return ResponseEntity.ok(resenaService.listarPorJuego(juegoId));// Retorna la lista de reseñas del juego
    }

    @GetMapping("/usuario/{usuarioId}")// Obtiene reseñas según el ID del usuario
    public ResponseEntity<List<Resena>> listarPorUsuario(@PathVariable Long usuarioId) {// Obtiene el ID del usuario desde la URL
        return ResponseEntity.ok(resenaService.listarPorUsuario(usuarioId)); // Retorna la lista de reseñas realizadas por el usuario
    }
}
