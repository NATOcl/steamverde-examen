package steamverde.deseado.service;

import steamverde.deseado.dto.DeseadoItemRequestDTO;
import steamverde.deseado.model.DeseadoItem;

import java.util.List;

public interface DeseadoItemService {

    DeseadoItem agregar(DeseadoItemRequestDTO dto);

    List<DeseadoItem> listarPorUsuarioId(Long usuarioId);

    boolean existe(Long usuarioId, Long juegoId);

    void eliminar(Long usuarioId, Long juegoId);
}
