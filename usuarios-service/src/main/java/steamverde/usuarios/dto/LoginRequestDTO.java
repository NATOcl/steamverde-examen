package steamverde.usuarios.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * DTO para el login. Solo necesita email y password.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {

    @NotBlank(message = "El email es obligatorio")
    private String email;

    @NotBlank(message = "La contraseña es obligatoria")
    private String password;
}
