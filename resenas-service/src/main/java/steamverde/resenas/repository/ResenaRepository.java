package steamverde.resenas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import steamverde.resenas.model.Resena;

import java.util.List;

@Repository
public interface ResenaRepository extends JpaRepository<Resena, Long> {

    List<Resena> findByJuegoId(Long juegoId);

    // CORRECCIÓN: Métodos faltantes necesarios para reglas de negocio y nuevo endpoint
    List<Resena> findByUsuarioId(Long usuarioId);
    boolean existsByUsuarioIdAndJuegoId(Long usuarioId, Long juegoId);
}
