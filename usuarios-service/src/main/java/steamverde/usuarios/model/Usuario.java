package steamverde.usuarios.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {// Entidad que representa el usuario en la base de datos

    @Id// Define este atributo como clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)// Genera el ID automáticamente de forma incremental
    private Long id;// ID único del usuario

    @Column(nullable = false, length = 100)// Columna obligatoria con máximo 100 caracteres
    private String nombre;// Nombre del usuario

    @Column(nullable = false, unique = true, length = 150)// Columna obligatoria y única
    private String email;// Correo electrónico del usuario

    @Column(nullable = false)// Columna obligatoria
    private String password;// Contraseña del usuario

    @Column(nullable = false, unique = true, length = 50)// Columna obligatoria y única
    private String username;// Nombre de usuario único

    @Column(nullable = false)// Columna obligatoria
    private boolean activo = true;// Indica si el usuario está activo por defecto
}