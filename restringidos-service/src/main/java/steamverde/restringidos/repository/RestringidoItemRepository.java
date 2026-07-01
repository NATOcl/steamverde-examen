package steamverde.restringidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import steamverde.restringidos.model.RestringidoItem;

import java.util.List;

@Repository
public interface RestringidoItemRepository extends JpaRepository<RestringidoItem, Long> {

    List<RestringidoItem> findByUsuarioId(Long usuarioId);

    boolean existsByUsuarioIdAndRestringidoId(Long usuarioId, Long restringidoId);

    void deleteByUsuarioIdAndRestringidoId(Long usuarioId, Long restringidoId);
}
