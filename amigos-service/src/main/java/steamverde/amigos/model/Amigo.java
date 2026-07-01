package steamverde.amigos.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "amigos")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Amigo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long usuarioId; // ID del usuario dueño de la lista de amigos
    private Long amigoId; // ID del usuario amigo
    private LocalDateTime fechaAmistad; // Fecha en que se agregó la amistad

    @PrePersist
    protected void onCreate() {
        fechaAmistad = LocalDateTime.now();
    }
}
