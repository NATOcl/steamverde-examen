package steamverde.deseado.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import steamverde.deseado.client.UsuarioClient;
import steamverde.deseado.dto.DeseadoItemRequestDTO;
import steamverde.deseado.exception.DeseadoItemNotFoundException;
import steamverde.deseado.model.DeseadoItem;
import steamverde.deseado.repository.DeseadoItemRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeseadoItemServiceImpl implements DeseadoItemService {

    private final DeseadoItemRepository repository;
    private final UsuarioClient usuarioClient;

    @Override
    public DeseadoItem agregar(DeseadoItemRequestDTO dto) {
        log.info("Agregando juego {} a usuario {}", dto.getJuegoId(), dto.getUsuarioId());

        try {
            usuarioClient.validarUsuario(dto.getUsuarioId());
            log.info("Usuario validado correctamente");
        } catch (Exception e) {
            log.error("Error validando usuario");
            throw new RuntimeException("El usuario no existe");
        }

        if (repository.existsByUsuarioIdAndJuegoId(dto.getUsuarioId(), dto.getJuegoId())) {
            log.warn("La relación ya existe");
            throw new RuntimeException("Esta relación ya existe");
        }

        DeseadoItem item = DeseadoItem.builder()
                .usuarioId(dto.getUsuarioId())
                .juegoId(dto.getJuegoId())
                .build();

        return repository.save(item);
    }

    @Override
    public List<DeseadoItem> listarPorUsuarioId(Long usuarioId) {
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
            throw new DeseadoItemNotFoundException("No existe esta relación");
        }

        repository.deleteByUsuarioIdAndJuegoId(usuarioId, juegoId);
        log.info("Relación eliminada correctamente");
    }
}