package steamverde.usuarios.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import steamverde.usuarios.dto.LoginRequestDTO;
import steamverde.usuarios.dto.LoginResponseDTO;
import steamverde.usuarios.model.Usuario;
import steamverde.usuarios.repository.UsuarioRepository;
import steamverde.usuarios.security.JwtUtil;

import java.util.Map;

/**
 * Controller encargado del login y generacion de tokens JWT.
 * Endpoint publico: no requiere token para acceder.
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDTO dto) {
        log.info("Intento de login para email: {}", dto.getEmail());

        Usuario usuario = usuarioRepository.findByEmail(dto.getEmail())
                .orElse(null);

        if (usuario == null || !passwordEncoder.matches(dto.getPassword(), usuario.getPassword())) {
            log.warn("Login fallido para email: {}", dto.getEmail());
            return ResponseEntity.status(401).body(Map.of("error", "Credenciales invalidas"));
        }

        String token = jwtUtil.generarToken(usuario.getEmail());
        log.info("Login exitoso para email: {}", dto.getEmail());

        return ResponseEntity.ok(LoginResponseDTO.builder()
                .token(token)
                .tipo("Bearer")
                .email(usuario.getEmail())
                .build());
    }
}
