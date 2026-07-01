package steamverde.favorito.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import steamverde.favorito.model.FavoritoItem;

import java.util.List;

@Repository
public interface FavoritoItemRepository extends JpaRepository<FavoritoItem, Long> {

    List<FavoritoItem> findByUsuarioId(Long usuarioId);

    boolean existsByUsuarioIdAndJuegoId(Long usuarioId, Long juegoId);

    void deleteByUsuarioIdAndJuegoId(Long usuarioId, Long juegoId);
}
