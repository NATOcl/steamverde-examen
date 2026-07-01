package steamverde.carrito.service;

import steamverde.carrito.model.CarritoItem;
import java.util.List;

public interface CarritoService {
    CarritoItem agregarAlCarrito(CarritoItem item);
    List<CarritoItem> obtenerCarrito(Long usuarioId);
    void eliminarItem(Long id);
}