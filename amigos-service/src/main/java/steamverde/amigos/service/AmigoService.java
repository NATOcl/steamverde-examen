package steamverde.amigos.service;

import steamverde.amigos.dto.AmigoRequestDTO;
import steamverde.amigos.model.Amigo;

import java.util.List;

public interface AmigoService {

    Amigo agregarAmigo(AmigoRequestDTO dto);

    List<Amigo> listarAmigosPorUsuario(Long usuarioId);

    boolean esAmigo(Long usuarioId, Long amigoId);

    void eliminarAmigo(Long usuarioId, Long amigoId);
}
