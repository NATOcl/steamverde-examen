package steamverde.juegos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import steamverde.juegos.model.Juego;

@Repository
public interface JuegoRepository extends JpaRepository<Juego, Long> {

    boolean existsByNombre(String nombre);
}
