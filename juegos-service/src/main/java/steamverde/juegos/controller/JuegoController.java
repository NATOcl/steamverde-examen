package steamverde.juegos.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import steamverde.juegos.dto.JuegoRequestDTO;
import steamverde.juegos.model.Juego;
import steamverde.juegos.service.JuegoService;

import java.util.List;

@RestController
@RequestMapping("/api/juegos")
@RequiredArgsConstructor
public class JuegoController { // Controlador REST encargado de manejar las peticiones relacionadas con juegos

    private final JuegoService juegoService;// Servicio que contiene la lógica de negocio de juegos

    // CORRECCIÓN: Recibe JuegoRequestDTO con @Valid en vez de la entidad directamente
    @PostMapping
    public ResponseEntity<Juego> crear(@Valid @RequestBody JuegoRequestDTO dto) {// Recibe y valida los datos enviados desde el cliente
        return ResponseEntity.status(HttpStatus.CREATED).body(juegoService.guardarJuego(dto));// Guarda el juego y retorna código HTTP 201 CREATED
    }

    @GetMapping// Maneja peticiones HTTP GET para listar todos los juegos
    public ResponseEntity<List<Juego>> listar() {
        return ResponseEntity.ok(juegoService.listarTodos());
    }// Retorna la lista de todos los juegos

    @GetMapping("/{id}") // Maneja peticiones GET para buscar un juego por ID
    public ResponseEntity<Juego> buscarPorId(@PathVariable Long id) {// Obtiene el ID desde la URL
        return ResponseEntity.ok(juegoService.obtenerPorId(id));// Retorna el juego encontrado
    }

    // CORRECCIÓN: Se agregan los métodos PUT y DELETE que faltaban (CRUD incompleto)
    @PutMapping("/{id}")// Maneja peticiones PUT para actualizar un juego
    public ResponseEntity<Juego> actualizar(@PathVariable Long id,// Obtiene el ID desde la URL// Obtiene el ID desde la URL
                                            @Valid @RequestBody JuegoRequestDTO dto) {// Recibe y valida los nuevos datos del juego
        return ResponseEntity.ok(juegoService.actualizarJuego(id, dto));// Actualiza el juego y retorna el resultado
    }

    @DeleteMapping("/{id}")// Maneja peticiones DELETE para eliminar un juego
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        juegoService.eliminarJuego(id);// Elimina el juego
        return ResponseEntity.noContent().build();// Retorna código HTTP 204 NO CONTENT
    }
}
