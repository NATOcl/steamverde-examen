package steamverde.bloqueados.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import steamverde.bloqueados.client.UsuarioClient;
import steamverde.bloqueados.dto.BloqueadoItemRequestDTO;
import steamverde.bloqueados.exception.BloqueadoItemNotFoundException;
import steamverde.bloqueados.model.BloqueadoItem;
import steamverde.bloqueados.repository.BloqueadoItemRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BloqueadoItemServiceImpl implements BloqueadoItemService {

    private final BloqueadoItemRepository repository;
    private final UsuarioClient usuarioClient;

    @Override
    public BloqueadoItem agregar(BloqueadoItemRequestDTO dto) {
        log.info("Agregando {} a usuario {}", dto.getBloqueadoId(), dto.getUsuarioId());

        try {
            usuarioClient.validarUsuario(dto.getUsuarioId());
            usuarioClient.validarUsuario(dto.getBloqueadoId());
            log.info("Usuarios validados correctamente");
        } catch (Exception e) {
            log.error("Error validando usuarios");
            throw new RuntimeException("Uno o ambos usuarios no existen");
        }

        // Evitar duplicados
        if (repository.existsByUsuarioIdAndBloqueadoId(dto.getUsuarioId(), dto.getBloqueadoId())) {
            log.warn("La relación ya existe");
            throw new RuntimeException("Esta relación ya existe");
        }

        BloqueadoItem item = BloqueadoItem.builder()
                .usuarioId(dto.getUsuarioId())
                .bloqueadoId(dto.getBloqueadoId())
                .build();

        return repository.save(item);
    }

    @Override
    public List<BloqueadoItem> listarPorUsuarioId(Long usuarioId) {
        log.info("Listando registros de usuario {}", usuarioId);
        return repository.findByUsuarioId(usuarioId);
    }

    @Override
    public boolean existe(Long usuarioId, Long bloqueadoId) {
        log.info("Verificando si existe la relación");
        return repository.existsByUsuarioIdAndBloqueadoId(usuarioId, bloqueadoId);
    }

    @Override
    public void eliminar(Long usuarioId, Long bloqueadoId) {
        log.info("Eliminando relación");
        
        if (!repository.existsByUsuarioIdAndBloqueadoId(usuarioId, bloqueadoId)) {
            throw new BloqueadoItemNotFoundException("No existe esta relación");
        }
        
        repository.deleteByUsuarioIdAndBloqueadoId(usuarioId, bloqueadoId);
        log.info("Relación eliminada correctamente");
    }
}
