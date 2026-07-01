package steamverde.biblioteca.service;

import steamverde.biblioteca.dto.BibliotecaItemRequestDTO;
import steamverde.biblioteca.model.BibliotecaItem;

import java.util.List;

// CORRECCIÓN: La interfaz ahora usa el DTO en vez de la entidad en el método agregar
public interface BibliotecaService {
    BibliotecaItem agregarJuego(BibliotecaItemRequestDTO dto);
    List<BibliotecaItem> listarPorUsuario(Long usuarioId);
    boolean tieneJuego(Long usuarioId, Long juegoId); // nuevo método de negocio
}
