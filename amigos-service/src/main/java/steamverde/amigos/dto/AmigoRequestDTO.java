package steamverde.amigos.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AmigoRequestDTO {

    @NotNull(message = "El ID de usuario es obligatorio")
    private Long usuarioId; // ID del usuario dueño de la lista

    @NotNull(message = "El ID del amigo es obligatorio")
    private Long amigoId; // ID del usuario amigo a agregar
}
