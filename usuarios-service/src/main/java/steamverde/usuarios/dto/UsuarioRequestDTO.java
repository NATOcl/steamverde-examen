package steamverde.usuarios.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data // Genera automáticamente getters, setters, toString, equals y hashCode
@NoArgsConstructor// Genera un constructor vacío
@AllArgsConstructor// Genera un constructor con todos los atributos
public class UsuarioRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")// Valida que el nombre no esté vacío
    @Size(min = 2, max = 25, message = "El nombre debe tener entre 2 y 25 caracteres")// Valida el tamaño del nombre
    private String nombre;// Almacena el nombre del usuario

    @NotBlank(message = "El email es obligatorio")// Valida que el email no esté vacío
    @Email(message = "El email no tiene un formato válido")// Valida el formato del email
    private String email;// Almacena el correo electrónico del usuario

    @NotBlank(message = "La contraseña es obligatoria")// Valida que la contraseña no esté vacía
    @Size(min = 5, max = 20, message = "La contraseña debe tener mínimo 6 caracteres") // Valida el tamaño de la contraseña
    private String password;// Almacena la contraseña del usuario

    @NotBlank(message = "El username es obligatorio")// Valida que el username no esté vacío
    @Size(min = 3, max = 35, message = "El username debe tener entre 3 y 50 caracteres")// Valida el tamaño del username
    private String username;// Almacena el nombre de usuario
}