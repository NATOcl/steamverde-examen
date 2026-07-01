package steamverde.usuarios.dto;

import lombok.*;

/**
 * DTO de respuesta del login: contiene el token JWT generado.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponseDTO {
    private String token;
    private String tipo; // "Bearer"
    private String email;
}
