package steamverde.favorito.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "favoritos")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class FavoritoItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long usuarioId; // ID del usuario dueño de la lista de favoritos
    private Long juegoId; // ID del juego marcado como favorito
    private LocalDateTime fechaFavorito; // Fecha de registro

    @PrePersist
    protected void onCreate() {
        fechaFavorito = LocalDateTime.now();
    }
}
