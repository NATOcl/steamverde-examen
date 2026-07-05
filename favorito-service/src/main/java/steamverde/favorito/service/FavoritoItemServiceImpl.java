package steamverde.favorito.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import steamverde.favorito.client.JuegoClient;
import steamverde.favorito.client.UsuarioClient;
import steamverde.favorito.dto.FavoritoItemRequestDTO;
import steamverde.favorito.exception.FavoritoItemNotFoundException;
import steamverde.favorito.model.FavoritoItem;
import steamverde.favorito.repository.FavoritoItemRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class FavoritoItemServiceImpl implements FavoritoItemService {

    private final FavoritoItemRepository repository;
    private final UsuarioClient usuarioClient;
    private final JuegoClient juegoClient;

    @Override
    public FavoritoItem agregar(FavoritoItemRequestDTO dto) {
        log.info("Agregando juego {} a usuario {}", dto.getJuegoId(), dto.getUsuarioId());

        try {
            usuarioClient.validarUsuario(dto.getUsuarioId());
            log.info("Usuario validado correctamente");
        } catch (Exception e) {
            log.error("Error validando usuario: {}", e.getMessage());
            throw new RuntimeException("El usuario no existe");
        }

        try {
            juegoClient.validarJuego(dto.getJuegoId());
            log.info("Juego validado correctamente");
        } catch (Exception e) {
            log.error("Error validando juego: {}", e.getMessage());
            throw new RuntimeException("El juego no existe");
        }

        if (repository.existsByUsuarioIdAndJuegoId(dto.getUsuarioId(), dto.getJuegoId())) {
            log.warn("La relación ya existe");
            throw new RuntimeException("Esta relación ya existe");
        }

        FavoritoItem item = FavoritoItem.builder()
                .usuarioId(dto.getUsuarioId())
                .juegoId(dto.getJuegoId())
                .build();

        return repository.save(item);
    }

    @Override
    public List<FavoritoItem> listarPorUsuarioId(Long usuarioId) {
        log.info("Listando registros de usuario {}", usuarioId);
        return repository.findByUsuarioId(usuarioId);
    }

    @Override
    public boolean existe(Long usuarioId, Long juegoId) {
        log.info("Verificando si existe la relación");
        return repository.existsByUsuarioIdAndJuegoId(usuarioId, juegoId);
    }

    @Override
    public void eliminar(Long usuarioId, Long juegoId) {
        log.info("Eliminando relación");

        if (!repository.existsByUsuarioIdAndJuegoId(usuarioId, juegoId)) {
            throw new FavoritoItemNotFoundException("No existe esta relación");
        }

        repository.deleteByUsuarioIdAndJuegoId(usuarioId, juegoId);
        log.info("Relación eliminada correctamente");
    }
}