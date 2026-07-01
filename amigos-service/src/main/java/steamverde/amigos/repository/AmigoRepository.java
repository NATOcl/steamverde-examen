package steamverde.amigos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import steamverde.amigos.model.Amigo;

import java.util.List;

@Repository
public interface AmigoRepository extends JpaRepository<Amigo, Long> {

    List<Amigo> findByUsuarioId(Long usuarioId);

    boolean existsByUsuarioIdAndAmigoId(Long usuarioId, Long amigoId);

    void deleteByUsuarioIdAndAmigoId(Long usuarioId, Long amigoId);
}
