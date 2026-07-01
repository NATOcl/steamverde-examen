package steamverde.restringidos.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestringidoItemRequestDTO {

    @NotNull(message = "El ID de usuario es obligatorio")
    private Long usuarioId; // ID del usuario que realiza la restricción

    @NotNull(message = "El ID es obligatorio")
    private Long restringidoId; // ID del usuario restringido
}
