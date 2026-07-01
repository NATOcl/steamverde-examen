package steamverde.usuarios.service;

import steamverde.usuarios.dto.UsuarioRequestDTO;
import steamverde.usuarios.dto.UsuarioResponseDTO;

import java.util.List;

public interface UsuarioService {

    UsuarioResponseDTO crear(UsuarioRequestDTO dto);
    UsuarioResponseDTO obtenerPorId(Long id);
    List<UsuarioResponseDTO> listar();
    UsuarioResponseDTO actualizar(Long id, UsuarioRequestDTO dto);
    void eliminar(Long id);
}