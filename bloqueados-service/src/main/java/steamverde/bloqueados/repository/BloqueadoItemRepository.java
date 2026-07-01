package steamverde.bloqueados.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import steamverde.bloqueados.model.BloqueadoItem;

import java.util.List;

@Repository
public interface BloqueadoItemRepository extends JpaRepository<BloqueadoItem, Long> {

    List<BloqueadoItem> findByUsuarioId(Long usuarioId);

    boolean existsByUsuarioIdAndBloqueadoId(Long usuarioId, Long bloqueadoId);

    void deleteByUsuarioIdAndBloqueadoId(Long usuarioId, Long bloqueadoId);
}
