package steamverde.biblioteca.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity// Indica que esta clase es una entidad de la base de datos
@Table(name = "biblioteca_items")// Define el nombre de la tabla en la base de datos
@Data @NoArgsConstructor @AllArgsConstructor @Builder// Genera automaticamente getters, setters, toString, equals y hashCode
public class BibliotecaItem {
    @Id    // Define este atributo como clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Genera automaticamente el ID de forma incremental
    private Long id;  // ID único del ítem de biblioteca
    private Long usuarioId; // ID del usuario dueño de la biblioteca
    private Long juegoId; // ID del juego adquirido
    private LocalDateTime fechaAdquisicion;  // Fecha y hora en que el juego fue agregado a la biblioteca

    @PrePersist // Metodo que se ejecuta automaticamente antes de guardar la entidad
    protected void onCreate() {
        fechaAdquisicion = LocalDateTime.now();}// Asigna automaticamente la fecha y hora actual
}