package steamverde.carrito.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

/**
 * CORRECCIÓN: GlobalExceptionHandler que faltaba en carrito.
 * Sin esto los errores retornan HTTP 500 sin JSON estructurado (IE 2.3.1).
 */
@Slf4j// Lombok genera automáticamente un logger llamado log
@ControllerAdvice// Permite manejar excepciones globalmente en toda la aplicación
public class GlobalExceptionHandler {

    @ExceptionHandler(CarritoItemNotFoundException.class)// Captura excepciones cuando un ítem del carrito no existe
    public ResponseEntity<Map<String, String>> handleNotFound(CarritoItemNotFoundException e) {
        log.error("Item no encontrado: {}", e.getMessage());// Registra el error en los logs del sistema
        return ResponseEntity.status(HttpStatus.NOT_FOUND)// Retorna código HTTP 404 NOT FOUND
                .body(Map.of("error", e.getMessage()));// Retorna un JSON con el mensaje de error
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)// Captura errores de validación de datos enviados desde el cliente
    public ResponseEntity<Map<String, String>> handleValidacion(MethodArgumentNotValidException e) {
        log.warn("Error de validación: {}", e.getMessage());// Registra advertencia en los logs
        Map<String, String> errores = new HashMap<>();// Mapa donde se almacenarán los errores de validación
        e.getBindingResult().getFieldErrors() // Recorre todos los errores encontrados
                .forEach(fe -> errores.put(fe.getField(), fe.getDefaultMessage()));// Guarda el nombre del campo y el mensaje de error
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);// Retorna código HTTP 400 BAD REQUEST
    }

    @ExceptionHandler(RuntimeException.class)// Captura cualquier excepción de tipo RuntimeException
    public ResponseEntity<Map<String, String>> handleRuntime(RuntimeException e) {
        log.error("Error de negocio: {}", e.getMessage());// Registra el error en los logs del sistema
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)// Retorna código HTTP 400 BAD REQUEST
                .body(Map.of("error", e.getMessage()));// Retorna un JSON con el mensaje de error
    }
}
