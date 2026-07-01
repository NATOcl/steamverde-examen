package steamverde.carrito.model;

import jakarta.persistence.*;
import lombok.*;

@Entity// Indica que esta clase es una entidad de la base de datos
@Table(name = "carrito_items")// Define el nombre de la tabla en la base de datos
@Data @NoArgsConstructor @AllArgsConstructor @Builder// Genera automáticamente getters, setters, toString, equals y hashCode
// Genera un constructor vacío
// Genera un constructor con todos los atributos
// Permite crear objetos usando el patrón Builder
public class CarritoItem {
    @Id// Define este atributo como clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)// Genera automáticamente el ID de forma incrementa
    private Long id; // ID único del ítem del carrito

    @Column(name = "usuario_id", nullable = false)// Columna obligatoria que almacena el ID del usuario
    private Long usuarioId;// ID del usuario dueño del carrito

    @Column(name = "juego_id", nullable = false)// Columna obligatoria que almacena el ID del juego
    private Long juegoId;// ID del juego agregado al carrito

    private Integer cantidad;// Cantidad de unidades del juego en el carrito
}