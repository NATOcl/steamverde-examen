package steamverde.deseado.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeseadoItemRequestDTO {

    @NotNull(message = "El ID de usuario es obligatorio")
    private Long usuarioId; // ID del usuario dueño de la lista de deseos

    @NotNull(message = "El ID es obligatorio")
    private Long juegoId; // ID del juego en la lista de deseos
}
