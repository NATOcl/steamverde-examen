package steamverde.resenas.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "resenas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resena {// Entidad que representa una reseña en la base de datos
    @Id// Define este atributo como clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)// Genera automáticamente el ID de forma incremental
    private Long id;// ID único de la reseña

    @Column(nullable = false, columnDefinition = "TEXT")// Columna obligatoria de tipo TEXT en la base de datos
    private String comentario;// Comentario escrito en la reseña

    @Column(nullable = false) // Columna obligatoria
    private Integer calificacion;// Puntuación otorgada al juego

    @Column(name = "usuario_id", nullable = false) // Columna obligatoria que almacena el ID del usuario
    private Long usuarioId; // Relación lógica entre microservicios// Relación lógica con el microservicio de usuarios

    @Column(name = "juego_id", nullable = false) // Columna obligatoria que almacena el ID del juego
    private Long juegoId;// Relación lógica con el microservicio de juegos
}