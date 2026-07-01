package steamverde.restringidos.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import steamverde.restringidos.client.UsuarioClient;
import steamverde.restringidos.dto.RestringidoItemRequestDTO;
import steamverde.restringidos.exception.RestringidoItemNotFoundException;
import steamverde.restringidos.model.RestringidoItem;
import steamverde.restringidos.repository.RestringidoItemRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RestringidoItemServiceImpl implements RestringidoItemService {

    private final RestringidoItemRepository repository;
    private final UsuarioClient usuarioClient;

    @Override
    public RestringidoItem agregar(RestringidoItemRequestDTO dto) {
        log.info("Agregando {} a usuario {}", dto.getRestringidoId(), dto.getUsuarioId());

        try {
            usuarioClient.validarUsuario(dto.getUsuarioId());
            usuarioClient.validarUsuario(dto.getRestringidoId());
            log.info("Usuarios validados correctamente");
        } catch (Exception e) {
            log.error("Error validando usuarios");
            throw new RuntimeException("Uno o ambos usuarios no existen");
        }

        // Evitar duplicados
        if (repository.existsByUsuarioIdAndRestringidoId(dto.getUsuarioId(), dto.getRestringidoId())) {
            log.warn("La relación ya existe");
            throw new RuntimeException("Esta relación ya existe");
        }

        RestringidoItem item = RestringidoItem.builder()
                .usuarioId(dto.getUsuarioId())
                .restringidoId(dto.getRestringidoId())
                .build();

        return repository.save(item);
    }

    @Override
    public List<RestringidoItem> listarPorUsuarioId(Long usuarioId) {
        log.info("Listando registros de usuario {}", usuarioId);
        return repository.findByUsuarioId(usuarioId);
    }

    @Override
    public boolean existe(Long usuarioId, Long restringidoId) {
        log.info("Verificando si existe la relación");
        return repository.existsByUsuarioIdAndRestringidoId(usuarioId, restringidoId);
    }

    @Override
    public void eliminar(Long usuarioId, Long restringidoId) {
        log.info("Eliminando relación");
        
        if (!repository.existsByUsuarioIdAndRestringidoId(usuarioId, restringidoId)) {
            throw new RestringidoItemNotFoundException("No existe esta relación");
        }
        
        repository.deleteByUsuarioIdAndRestringidoId(usuarioId, restringidoId);
        log.info("Relación eliminada correctamente");
    }
}
