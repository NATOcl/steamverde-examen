package steamverde.usuarios.service;

import steamverde.usuarios.dto.UsuarioRequestDTO;
import steamverde.usuarios.dto.UsuarioResponseDTO;
import steamverde.usuarios.exception.UsuarioNotFoundException;
import steamverde.usuarios.model.Usuario;
import steamverde.usuarios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private static final Logger log = LoggerFactory.getLogger(UsuarioServiceImpl.class);

    private final UsuarioRepository usuarioRepository;

    // CORRECCION: Se inyecta PasswordEncoder (BCrypt) para encriptar
    // la contraseña antes de guardarla. Sin esto, las contraseñas
    // quedarian en texto plano y el login con JWT no podria validarlas
    // correctamente con passwordEncoder.matches().
    private final PasswordEncoder passwordEncoder;

    @Override
    public UsuarioResponseDTO crear(UsuarioRequestDTO dto) {
        log.info("Creando usuario con email: {}", dto.getEmail());

        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            log.warn("Ya existe un usuario con email: {}", dto.getEmail());
            throw new RuntimeException("Ya existe un usuario con ese email");
        }
        if (usuarioRepository.existsByUsername(dto.getUsername())) {
            log.warn("Ya existe un usuario con username: {}", dto.getUsername());
            throw new RuntimeException("Ya existe un usuario con ese username");
        }

        Usuario usuario = Usuario.builder()
                .nombre(dto.getNombre())
                .email(dto.getEmail())
                // CORRECCION: contraseña encriptada con BCrypt, no en texto plano
                .password(passwordEncoder.encode(dto.getPassword()))
                .username(dto.getUsername())
                .activo(true)
                .build();

        Usuario guardado = usuarioRepository.save(usuario);
        log.info("Usuario creado exitosamente con id: {}", guardado.getId());
        return toResponse(guardado);
    }

    @Override
    public UsuarioResponseDTO obtenerPorId(Long id) {
        log.info("Buscando usuario con id: {}", id);
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Usuario no encontrado con id: {}", id);
                    return new UsuarioNotFoundException("Usuario no encontrado con id: " + id);
                });
        return toResponse(usuario);
    }

    @Override
    public List<UsuarioResponseDTO> listar() {
        log.info("Listando todos los usuarios");
        return usuarioRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioResponseDTO actualizar(Long id, UsuarioRequestDTO dto) {
        log.info("Actualizando usuario con id: {}", id);
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Usuario no encontrado para actualizar con id: {}", id);
                    return new UsuarioNotFoundException("Usuario no encontrado con id: " + id);
                });

        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        // CORRECCION: tambien se encripta al actualizar
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        usuario.setUsername(dto.getUsername());

        Usuario actualizado = usuarioRepository.save(usuario);
        log.info("Usuario actualizado exitosamente con id: {}", actualizado.getId());
        return toResponse(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        log.info("Eliminando usuario con id: {}", id);
        if (!usuarioRepository.existsById(id)) {
            log.error("No se puede eliminar, usuario no encontrado con id: {}", id);
            throw new UsuarioNotFoundException("Usuario no encontrado con id: " + id);
        }
        usuarioRepository.deleteById(id);
        log.info("Usuario eliminado exitosamente con id: {}", id);
    }

    private UsuarioResponseDTO toResponse(Usuario u) {
        return UsuarioResponseDTO.builder()
                .id(u.getId())
                .nombre(u.getNombre())
                .email(u.getEmail())
                .username(u.getUsername())
                .activo(u.isActivo())
                .build();
    }
}
