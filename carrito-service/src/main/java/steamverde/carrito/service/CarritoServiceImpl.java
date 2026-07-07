package steamverde.carrito.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import steamverde.carrito.client.JuegoClient;
import steamverde.carrito.client.UsuarioClient;
import steamverde.carrito.dto.JuegoDTO;
import steamverde.carrito.exception.CarritoItemNotFoundException;
import steamverde.carrito.model.CarritoItem;
import steamverde.carrito.repository.CarritoRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor

public class CarritoServiceImpl implements CarritoService{

    private final CarritoRepository carritoRepository;
    private  final UsuarioClient usuarioClient;
    private final JuegoClient juegoClient;

    @Override
    public CarritoItem agregarAlCarrito(CarritoItem item){
        log.info("Intentando agregar juego {} al carrito del usuario {}", item.getJuegoId(),item.getUsuarioId());
        try {
            usuarioClient.obtenerUsuario(item.getUsuarioId());
            log.info("validacion exitosa para el usuario {}",item.getUsuarioId());
        } catch (Exception e) {
            log.error("Error: usuario {} no existe", item.getUsuarioId());
            throw new RuntimeException("Usuario no encontrado en el sistema");
        }

        JuegoDTO juego;
        try {
            juego = juegoClient.obtenerJuego(item.getJuegoId());
            log.info("juego ID {} validado correctamente, stock disponible {}",item.getJuegoId(),juego.getStock());
        } catch (Exception e) {
            log.error("error juego {} no existe",item.getJuegoId());
            throw new RuntimeException("el juego no existe en el sistema");
        }

        if (item.getCantidad() == null || item.getCantidad() <=0){
            log.warn("cantidad invalida: {}",item.getCantidad());
            throw new RuntimeException("La cantidad debe ser mayor a 0");
        }

        if (item.getCantidad() > juego.getStock()){
            log.warn("cantidad {} supera al stock disponible {}", item.getCantidad(), juego.getStock());
            throw new RuntimeException("La cantidad solicitada (" + item.getCantidad() + ") supera al stock disponible (" + juego.getStock() + ")");
        }

        CarritoItem guardado = carritoRepository.save(item);
        log.info("Item agregado al carrito con id: {}",guardado.getId());
        return  guardado;

    }

    @Override
    public List<CarritoItem> obtenerCarrito(Long usuarioId){
        log.info("obteniendo carrito del usuario {}",usuarioId);
        return carritoRepository.findByUsuarioId(usuarioId);
    }

    @Override
    public void eliminarItem(Long id) {
        log.info("Eliminando item del carrrito con id {}", id);
        if (!carritoRepository.existsById(id)){
            log.error("item no encontrado en el carrito con id {}",id);
            throw new CarritoItemNotFoundException("item del carrito no encontrado con id" + id);
        }
        carritoRepository.deleteById(id);
        log.info("Item eliminado del carrito con id: {}",id);
    }


}