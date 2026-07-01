package steamverde.resenas.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ResenaRequestDTO { // DTO utilizado para recibir datos de una reseña
    @NotBlank(message = "El comentario no puede estar vacío")// Valida que el comentario no esté vacío ni contenga solo espacios
    private String comentario;// Comentario escrito por el usuario

    @Min(1) @Max(5)// Valida que la calificación mínima sea 1 // Valida que la calificación máxima sea 5
    private Integer calificacion;// Puntuación de la reseña

    @NotNull// Valida que el ID del usuario no sea nulo
    private Long usuarioId;// ID del usuario que realizó la reseña

    @NotNull// Valida que el ID del juego no sea nulo
    private Long juegoId;// ID del juego reseñado
}