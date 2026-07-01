package steamverde.restringidos.service;

import steamverde.restringidos.dto.RestringidoItemRequestDTO;
import steamverde.restringidos.model.RestringidoItem;

import java.util.List;

public interface RestringidoItemService {

    RestringidoItem agregar(RestringidoItemRequestDTO dto);

    List<RestringidoItem> listarPorUsuarioId(Long usuarioId);

    boolean existe(Long usuarioId, Long restringidoId);

    void eliminar(Long usuarioId, Long restringidoId);
}
