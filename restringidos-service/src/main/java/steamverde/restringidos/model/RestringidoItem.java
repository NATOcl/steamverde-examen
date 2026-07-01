package steamverde.restringidos.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "restringidos")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class RestringidoItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long usuarioId; // ID del usuario que realiza la restricción
    private Long restringidoId; // ID del usuario restringido
    private LocalDateTime fechaRestriccion; // Fecha de registro

    @PrePersist
    protected void onCreate() {
        fechaRestriccion = LocalDateTime.now();
    }
}
