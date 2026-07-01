package steamverde.juegos.dto;

import jakarta.validation.constraints.*;
import lombok.*;

/**
 * CORRECCIÓN: Se crea el DTO de entrada para separar la entidad de los datos
 * que llegan del cliente. Antes el controller recibía directamente la entidad
 * Juego, lo cual viola el principio de separación DTO/Entidad exigido por la pauta.
 */
@Data// Genera automáticamente getters, setters, toString, equals y hashCode
@NoArgsConstructor// Genera un constructor vacío
@AllArgsConstructor// Genera un constructor con todos los atributos
public class JuegoRequestDTO {// DTO utilizado para recibir los datos de un juego

    @NotBlank(message = "El nombre es obligatorio")// Valida que el nombre no esté vacío
    @Size(min = 2, max = 255, message = "El nombre debe tener entre 2 y 255 caracteres")// Valida el tamaño del nombre
    private String nombre;// Nombre del juego

    @Size(max = 400, message = "La descripción no puede superar 400 caracteres")  // Valida que la descripción no supere 400 caracteres
    private String descripcion;// Descripción del juego

    @NotNull(message = "El precio es obligatorio")// Valida que el precio no sea nulo
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0") // Valida que el precio sea mayor a 0
    private Double precio;// Precio del juego

    @NotBlank(message = "La categoría es obligatoria")// Valida que la categoría no esté vacía
    private String categoria;// Categoría del juego

    @NotNull(message = "El stock es obligatorio")// Valida que el stock no sea nulo
    @Min(value = 0, message = "El stock no puede ser negativo")  // Valida que el stock no sea menor a 0
    private Integer stock; // Cantidad disponible del juego en stock
}
