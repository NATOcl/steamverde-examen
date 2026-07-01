package steamverde.juegos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import steamverde.juegos.model.Juego;

@Repository
public interface JuegoRepository extends JpaRepository<Juego, Long> {

    // CORRECCIÓN: Se agrega método para verificar duplicados por nombre
    // (necesario para la regla de negocio en JuegoService)
    boolean existsByNombre(String nombre);
}
