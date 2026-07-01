package steamverde.biblioteca.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

/**
 * CORRECCIÓN: DTO de entrada para Biblioteca.
 * Antes el controller recibía la entidad BibliotecaItem directamente,
 * exponiendo campos internos como fechaAdquisicion que no deben venir del cliente.
 */
@Data// Genera automáticamente getters, setters, toString, equals y hashCode
@NoArgsConstructor// Genera un constructor vacío
@AllArgsConstructor// Genera un constructor con todos los atributos
public class BibliotecaItemRequestDTO {// DTO utilizado para recibir datos de un ítem de biblioteca

    @NotNull(message = "El ID de usuario es obligatorio")// Valida que el ID del usuario no sea nulo
    private Long usuarioId;// ID del usuario dueño de la biblioteca

    @NotNull(message = "El ID de juego es obligatorio")// Valida que el ID del juego no sea nulo
    private Long juegoId;// ID del juego que se agregará a la biblioteca
}
