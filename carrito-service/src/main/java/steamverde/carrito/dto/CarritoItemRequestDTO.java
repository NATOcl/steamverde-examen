package steamverde.carrito.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


@Data// Genera automáticamente getters, setters, toString, equals y hashCode
@NoArgsConstructor// Genera un constructor vacío
@AllArgsConstructor// Genera un constructor con todos los atributos
public class CarritoItemRequestDTO { // DTO utilizado para recibir datos de un ítem del carrito

    @NotNull(message = "El ID de usuario es obligatorio") // Valida que el ID del usuario no sea nulo
    private Long usuarioId;// ID del usuario dueño del carrito

    @NotNull(message = "El ID de juego es obligatorio")// Valida que el ID del juego no sea nulo
    private Long juegoId;// ID del juego agregado al carrito

    @NotNull(message = "La cantidad es obligatoria")// Valida que la cantidad no sea nula
    @Min(value = 1, message = "La cantidad mínima es 1")// Valida que la cantidad mínima sea 1
    private Integer cantidad;// Cantidad del juego agregada al carrito
}
