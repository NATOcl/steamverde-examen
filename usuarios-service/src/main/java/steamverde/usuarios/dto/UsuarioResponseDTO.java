package steamverde.usuarios.dto;

import lombok.*;

@Data
@NoArgsConstructor// Genera un constructor vacío
@AllArgsConstructor// Genera un constructor con todos los atributos
@Builder// Permite crear objetos usando el patrón Builder
public class UsuarioResponseDTO {

    private Long id;// Almacena el ID único del usuario
    private String nombre;// Almacena el nombre del usuario
    private String email;// Almacena el correo electrónico del usuario
    private String username; // Almacena el username de usuario
    private boolean activo;// Indica si el usuario está activo o no
}