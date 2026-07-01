package steamverde.carrito.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import steamverde.carrito.model.CarritoItem;
import java.util.List;

public interface CarritoRepository extends JpaRepository<CarritoItem, Long> {
    List<CarritoItem> findByUsuarioId(Long usuarioId);
}