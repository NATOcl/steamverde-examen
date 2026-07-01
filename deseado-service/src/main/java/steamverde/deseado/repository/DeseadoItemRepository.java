package steamverde.deseado.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import steamverde.deseado.model.DeseadoItem;

import java.util.List;

@Repository
public interface DeseadoItemRepository extends JpaRepository<DeseadoItem, Long> {

    List<DeseadoItem> findByUsuarioId(Long usuarioId);

    boolean existsByUsuarioIdAndJuegoId(Long usuarioId, Long juegoId);

    void deleteByUsuarioIdAndJuegoId(Long usuarioId, Long juegoId);
}
