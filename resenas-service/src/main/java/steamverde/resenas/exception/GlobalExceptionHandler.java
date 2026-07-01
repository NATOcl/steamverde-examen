package steamverde.resenas.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {// Clase encargada de manejar excepciones globales de la aplicación

    @ExceptionHandler(RuntimeException.class)// Captura cualquier excepción de tipo RuntimeException
    public ResponseEntity<Map<String, String>> handleRuntime(RuntimeException e) {
        log.error("Error de negocio: {}", e.getMessage());// Registra el error en los logs del sistem
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)// Retorna una respuesta HTTP 400 BAD REQUEST con el mensaje de error
                .body(Map.of("error", e.getMessage()));
    }
}