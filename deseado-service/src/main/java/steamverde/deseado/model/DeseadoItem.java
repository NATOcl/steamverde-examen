package steamverde.deseado.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "deseados")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class DeseadoItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long usuarioId; // ID del usuario dueño de la lista de deseos
    private Long juegoId; // ID del juego en la lista de deseos
    private LocalDateTime fechaDeseado; // Fecha de registro

    @PrePersist
    protected void onCreate() {
        fechaDeseado = LocalDateTime.now();
    }
}
