package steamverde.bloqueados.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BloqueadoItemRequestDTO {

    @NotNull(message = "El ID de usuario es obligatorio")
    private Long usuarioId; // ID del usuario que realiza el bloqueo

    @NotNull(message = "El ID es obligatorio")
    private Long bloqueadoId; // ID del usuario bloqueado
}
