package steamverde.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import steamverde.biblioteca.model.BibliotecaItem;

import java.util.List;

@Repository
public interface BibliotecaRepository extends JpaRepository<BibliotecaItem, Long> {

    List<BibliotecaItem> findByUsuarioId(Long usuarioId);


    boolean existsByUsuarioIdAndJuegoId(Long usuarioId, Long juegoId);
}
