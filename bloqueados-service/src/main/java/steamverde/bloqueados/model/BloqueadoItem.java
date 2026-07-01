package steamverde.bloqueados.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bloqueados")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class BloqueadoItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long usuarioId; // ID del usuario que realiza el bloqueo
    private Long bloqueadoId; // ID del usuario bloqueado
    private LocalDateTime fechaBloqueo; // Fecha de registro

    @PrePersist
    protected void onCreate() {
        fechaBloqueo = LocalDateTime.now();
    }
}
