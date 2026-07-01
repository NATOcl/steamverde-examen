package steamverde.usuarios.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {// Clase encargada de manejar excepciones globales de la aplicación

    @ExceptionHandler(UsuarioNotFoundException.class)// Captura excepciones cuando un usuario no existe
    public ResponseEntity<Map<String, String>> handleNotFound(UsuarioNotFoundException e) {
        log.error("Error: {}", e.getMessage()); // Registra el error en los logs del sistema
        return ResponseEntity.status(HttpStatus.NOT_FOUND) // Retorna respuesta HTTP 404 NOT FOUND con el mensaje de error
                .body(Map.of("error", e.getMessage()));
    }

    @ExceptionHandler(RuntimeException.class)// Captura errores generales de tipo RuntimeException
    public ResponseEntity<Map<String, String>> handleRuntime(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", e.getMessage()));// Retorna respuesta HTTP 400 BAD REQUEST con el mensaje de error
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)// Captura errores de validación de datos
    public ResponseEntity<Map<String, String>> handleValidacion(MethodArgumentNotValidException e) {
        Map<String, String> errores = new HashMap<>(); // Mapa donde se almacenarán los errores de validación
        e.getBindingResult().getFieldErrors() // Recorre todos los errores encontrados en los campos
                .forEach(fe -> errores.put(fe.getField(), fe.getDefaultMessage()));// Guarda el nombre del campo y su mensaje de error
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores); // Retorna respuesta HTTP 400 BAD REQUEST con los errores encontrados
    }
}