package steamverde.carrito.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import steamverde.carrito.client.UsuarioClient;
import steamverde.carrito.exception.CarritoItemNotFoundException;
import steamverde.carrito.model.CarritoItem;
import steamverde.carrito.repository.CarritoRepository;

import java.util.List;

@Slf4j// Lombok genera automáticamente un logger llamado log
@Service// Define esta clase como un servicio de Spring
@RequiredArgsConstructor// Lombok genera automáticamente el constructor con atributos final
public class CarritoServiceImpl implements CarritoService { // Implementación del servicio encargado de la lógica de negocio del carrito

    private final CarritoRepository carritoRepository;  // Repositorio utilizado para acceder a la base de datos del carrito
    private final UsuarioClient usuarioClient; // Cliente utilizado para comunicarse con el microservicio de usuarios

    @Override
    public CarritoItem agregarAlCarrito(CarritoItem item) {// Metodo encargado de agregar un ítem al carrito
        log.info("Intentando agregar juego {} al carrito del usuario {}", item.getJuegoId(), item.getUsuarioId()); // Registra la operación en logs

        try {
            usuarioClient.obtenerUsuario(item.getUsuarioId());// Verifica que el usuario exista en el sistema
            log.info("Validación exitosa para usuario {}", item.getUsuarioId());// Registra validación exitosa
        } catch (Exception e) {
            log.error("Error: Usuario {} no existe. No se puede proceder.", item.getUsuarioId());// Registra error si el usuario no existe
            throw new RuntimeException("Usuario no encontrado en el sistema");// Lanza excepción si el usuario no existe
        }

        // Guarda el ítem en la base de datos
        CarritoItem guardado = carritoRepository.save(item);
        log.info("Item agregado al carrito con id: {}", guardado.getId());// Registra que el ítem fue agregado correctamente
        return guardado;
    }

    @Override
    public List<CarritoItem> obtenerCarrito(Long usuarioId) {// Metodo encargado de obtener el carrito de un usuario
        log.info("Obteniendo carrito del usuario {}", usuarioId);// Registra la operación en logs
        return carritoRepository.findByUsuarioId(usuarioId);// Retorna la lista de ítems del carrito
    }

    @Override
    public void eliminarItem(Long id) {// Metodo encargado de eliminar un ítem del carrito
        log.info("Eliminando item del carrito con id: {}", id);// Registra la operación en logs
        // Verifica si el ítem existe antes de eliminar
        if (!carritoRepository.existsById(id)) {
            log.error("Item no encontrado en carrito con id: {}", id);// Registra error si el ítem no existe
            throw new CarritoItemNotFoundException("Item del carrito no encontrado con id: " + id);// Lanza excepción personalizada
        }

        carritoRepository.deleteById(id);// Elimina el ítem de la base de datos
        log.info("Item eliminado del carrito con id: {}", id);// Registra eliminación exitosa
    }
}