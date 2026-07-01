package steamverde.amigos.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import steamverde.amigos.client.UsuarioClient;
import steamverde.amigos.dto.AmigoRequestDTO;
import steamverde.amigos.exception.AmigoNotFoundException;
import steamverde.amigos.model.Amigo;
import steamverde.amigos.repository.AmigoRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AmigoServiceImpl implements AmigoService {

    private final AmigoRepository amigoRepository;
    private final UsuarioClient usuarioClient;

    @Override
    public Amigo agregarAmigo(AmigoRequestDTO dto) {
        log.info("Agregando amigo {} al usuario {}", dto.getAmigoId(), dto.getUsuarioId());

        // Validar que ambos usuarios existan
        try {
            usuarioClient.validarUsuario(dto.getUsuarioId());
            usuarioClient.validarUsuario(dto.getAmigoId());
            log.info("Usuarios validados correctamente");
        } catch (Exception e) {
            log.error("Error validando usuarios");
            throw new RuntimeException("No se puede agregar el amigo: Uno o ambos usuarios no existen");
        }

        // Regla de negocio: no se puede ser amigo de sí mismo
        if (dto.getUsuarioId().equals(dto.getAmigoId())) {
            log.warn("Intento de agregar al usuario como amigo de sí mismo");
            throw new RuntimeException("No puedes agregarte a ti mismo como amigo");
        }

        // Regla de negocio: evitar duplicados
        if (amigoRepository.existsByUsuarioIdAndAmigoId(dto.getUsuarioId(), dto.getAmigoId())) {
            log.warn("El usuario {} ya es amigo de {}", dto.getAmigoId(), dto.getUsuarioId());
            throw new RuntimeException("Ya son amigos");
        }

        Amigo amigo = Amigo.builder()
                .usuarioId(dto.getUsuarioId())
                .amigoId(dto.getAmigoId())
                .build();

        Amigo guardado = amigoRepository.save(amigo);
        log.info("Amigo agregado con id: {}", guardado.getId());
        return guardado;
    }

    @Override
    public List<Amigo> listarAmigosPorUsuario(Long usuarioId) {
        log.info("Listando amigos del usuario {}", usuarioId);
        return amigoRepository.findByUsuarioId(usuarioId);
    }

    @Override
    public boolean esAmigo(Long usuarioId, Long amigoId) {
        log.info("Verificando si {} es amigo de {}", amigoId, usuarioId);
        return amigoRepository.existsByUsuarioIdAndAmigoId(usuarioId, amigoId);
    }

    @Override
    public void eliminarAmigo(Long usuarioId, Long amigoId) {
        log.info("Eliminando amigo {} del usuario {}", amigoId, usuarioId);
        
        if (!amigoRepository.existsByUsuarioIdAndAmigoId(usuarioId, amigoId)) {
            throw new AmigoNotFoundException("No existe esta relación de amistad");
        }
        
        amigoRepository.deleteByUsuarioIdAndAmigoId(usuarioId, amigoId);
        log.info("Amigo eliminado correctamente");
    }
}
