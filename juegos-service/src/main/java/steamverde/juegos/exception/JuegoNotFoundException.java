package steamverde.juegos.exception;

/**
 * CORRECCIÓN: Excepción personalizada para cuando un juego no existe.
 * Antes se lanzaba RuntimeException genérico desde el service, lo cual
 * no permite distinguir el tipo de error ni retornar el código HTTP correcto (404).
 */
public class JuegoNotFoundException extends RuntimeException {

    public JuegoNotFoundException(String message) {
        super(message);
    }
}
