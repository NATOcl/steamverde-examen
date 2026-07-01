package steamverde.juegos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "juegos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Juego {// Entidad que representa un juego dentro de la base de datos

    @Id // Define este atributo como clave primaria

    @GeneratedValue(strategy = GenerationType.IDENTITY)// Genera automáticamente el ID de forma incremental
    private Long id;// ID único del juego

    // CORRECCIÓN: Se agregan validaciones Bean Validation (JSR 380)
    // Antes: campo String sin ninguna restricción
    @NotBlank(message = "El nombre es obligatorio")// Valida que el nombre no esté vacío
    @Size(min = 2, max = 255, message = "El nombre debe tener entre 2 y 255 caracteres")// Valida el tamaño del nombre
    @Column(nullable = false)// Define la columna como obligatoria en la base de datos
    private String nombre;// Nombre del juego

    @Size(max = 400, message = "La descripción no puede superar 400 caracteres")// Valida que la descripción no exceda 400 caracteres
    private String descripcion;// Descripción del juego

    // CORRECCIÓN: precio con validación de rango positivo
    @NotNull(message = "El precio es obligatorio")  // Valida que el precio no sea nulo
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")// Valida que el precio sea mayor a 0
    @Column(nullable = false)// Define la columna como obligatoria
    private Double precio;// Precio del juego

    @NotBlank(message = "La categoría es obligatoria")// Valida que la categoría no esté vacía
    @Column(nullable = false) // Define la columna como obligatoria
    private String categoria;// Categoría del juego

    // CORRECCIÓN: stock no puede ser negativo
    @NotNull(message = "El stock es obligatorio")// Valida que el stock no sea nulo
    @Min(value = 0, message = "El stock no puede ser negativo")// Valida que el stock no sea menor a 0
    @Column(nullable = false)// Define la columna como obligatoria
    private Integer stock; // Cantidad disponible del juego en inventario
}
