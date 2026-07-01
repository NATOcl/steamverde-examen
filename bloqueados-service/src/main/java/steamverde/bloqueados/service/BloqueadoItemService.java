package steamverde.bloqueados.service;

import steamverde.bloqueados.dto.BloqueadoItemRequestDTO;
import steamverde.bloqueados.model.BloqueadoItem;

import java.util.List;

public interface BloqueadoItemService {

    BloqueadoItem agregar(BloqueadoItemRequestDTO dto);

    List<BloqueadoItem> listarPorUsuarioId(Long usuarioId);

    boolean existe(Long usuarioId, Long bloqueadoId);

    void eliminar(Long usuarioId, Long bloqueadoId);
}
