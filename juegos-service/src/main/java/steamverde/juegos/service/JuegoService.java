package steamverde.juegos.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import steamverde.juegos.dto.JuegoRequestDTO;
import steamverde.juegos.exception.JuegoNotFoundException;
import steamverde.juegos.model.Juego;
import steamverde.juegos.repository.JuegoRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class JuegoService {// Servicio encargado de la lógica de negocio relacionada con juegos

    private final JuegoRepository juegoRepository;// Repositorio utilizado para acceder a la base de datos

    // CORRECCIÓN: Recibe DTO y mapea a entidad dentro del service
    public Juego guardarJuego(JuegoRequestDTO dto) {// Metodo que guarda un nuevo juego usando un DTO
        log.info("Registrando nuevo juego: {}", dto.getNombre());// Registra en logs el intento de crear un nuevo juego

        // CORRECCIÓN: Regla de negocio - verificar nombre duplicado
        if (juegoRepository.existsByNombre(dto.getNombre())) {
            log.warn("Ya existe un juego con el nombre: {}", dto.getNombre());// Registra advertencia si el nombre ya existe
            throw new RuntimeException("Ya existe un juego con ese nombre");// Lanza excepción si el juego está duplicado
        }

        Juego juego = Juego.builder()// Construye la entidad Juego usando los datos del DTO
                .nombre(dto.getNombre()) // Asigna el nombre
                .descripcion(dto.getDescripcion())// Asigna la descripción
                .precio(dto.getPrecio())// Asigna el precio
                .categoria(dto.getCategoria())// Asigna la categoría
                .stock(dto.getStock())// Asigna el stock
                .build();

        Juego guardado = juegoRepository.save(juego);// Guarda el juego en la base de datos
        log.info("Juego guardado exitosamente con id: {}", guardado.getId());// Registra que el juego fue guardado correctamente
        return guardado;// Retorna el juego guardado
    }

    public List<Juego> listarTodos() {  // Metodo que obtiene todos los juegos
        log.info("Listando todos los juegos");// Registra la operación en logs
        return juegoRepository.findAll();// Retorna la lista completa de juegos
    }

    public Juego obtenerPorId(Long id) {// Metodo que busca un juego por ID
        log.info("Buscando juego con id: {}", id);// Registra la búsqueda en logs
        return juegoRepository.findById(id)
                // CORRECCIÓN: Usa excepción personalizada en vez de RuntimeException genérico
                .orElseThrow(() -> {
                    log.error("Juego no encontrado con id: {}", id);// Registra el error en logs
                    return new JuegoNotFoundException("Juego no encontrado con id: " + id);// Lanza excepción personalizada
                });
    }


    public Juego actualizarJuego(Long id, JuegoRequestDTO dto) {// Metodo encargado de actualizar un juego existente
        log.info("Actualizando juego con id: {}", id);// Registra la actualización en logs
        Juego juego = juegoRepository.findById(id)// Verifica si el juego existe
                .orElseThrow(() -> {
                    log.error("Juego no encontrado para actualizar con id: {}", id);// Registra el error en logs
                    return new JuegoNotFoundException("Juego no encontrado con id: " + id);// Lanza excepción personalizada
                });
        // Actualiza los datos del juego
        juego.setNombre(dto.getNombre());
        juego.setDescripcion(dto.getDescripcion());
        juego.setPrecio(dto.getPrecio());
        juego.setCategoria(dto.getCategoria());
        juego.setStock(dto.getStock());

        Juego actualizado = juegoRepository.save(juego);// Guarda los cambios en la base de dato
        log.info("Juego actualizado exitosamente con id: {}", actualizado.getId());// Registra que el juego fue actualizado
        return actualizado;// Retorna el juego actualizado
    }


    public void eliminarJuego(Long id) {// Metodo encargado de eliminar un juego
        log.info("Eliminando juego con id: {}", id);// Registra la operación en logs
        if (!juegoRepository.existsById(id)) {// Verifica si el juego existe antes de eliminar
            log.error("No se puede eliminar, juego no encontrado con id: {}", id);// Registra error si el juego no existe
            throw new JuegoNotFoundException("Juego no encontrado con id: " + id);// Lanza excepción personalizada
        }
        juegoRepository.deleteById(id);// Elimina el juego por ID
        log.info("Juego eliminado exitosamente con id: {}", id);// Registra eliminación exitosa
    }
}
