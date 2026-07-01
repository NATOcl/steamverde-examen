package steamverde.favorito.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FavoritoItemRequestDTO {

    @NotNull(message = "El ID de usuario es obligatorio")
    private Long usuarioId; // ID del usuario dueño de la lista de favoritos

    @NotNull(message = "El ID es obligatorio")
    private Long juegoId; // ID del juego marcado como favorito
}
