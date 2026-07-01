package steamverde.favorito.service;

import steamverde.favorito.dto.FavoritoItemRequestDTO;
import steamverde.favorito.model.FavoritoItem;

import java.util.List;

public interface FavoritoItemService {

    FavoritoItem agregar(FavoritoItemRequestDTO dto);

    List<FavoritoItem> listarPorUsuarioId(Long usuarioId);

    boolean existe(Long usuarioId, Long juegoId);

    void eliminar(Long usuarioId, Long juegoId);
}
