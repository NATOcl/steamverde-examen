package steamverde.usuarios.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import steamverde.usuarios.dto.UsuarioRequestDTO;
import steamverde.usuarios.dto.UsuarioResponseDTO;
import steamverde.usuarios.exception.UsuarioNotFoundException;
import steamverde.usuarios.model.Usuario;
import steamverde.usuarios.repository.UsuarioRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias del servicio de usuarios usando JUnit 5 y Mockito.
 * Se usan mocks para el repository y el password encoder, de modo que
 * estas pruebas NO necesitan una base de datos real ni el contexto
 * completo de Spring (son pruebas rapidas y aisladas).
 */
@ExtendWith(MockitoExtension.class)
class UsuarioServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    private UsuarioRequestDTO dtoValido;
    private Usuario usuarioGuardado;

    @BeforeEach
    void setUp() {
        dtoValido = new UsuarioRequestDTO();
        dtoValido.setNombre("Juan Perez");
        dtoValido.setEmail("juan@gmail.com");
        dtoValido.setPassword("123456");
        dtoValido.setUsername("juanp");

        usuarioGuardado = Usuario.builder()
                .id(1L)
                .nombre("Juan Perez")
                .email("juan@gmail.com")
                .password("passwordEncriptada")
                .username("juanp")
                .activo(true)
                .build();
    }

    @Test
    void crear_usuarioValido_retornaUsuarioCreado() {
        // Arrange
        when(usuarioRepository.existsByEmail(dtoValido.getEmail())).thenReturn(false);
        when(usuarioRepository.existsByUsername(dtoValido.getUsername())).thenReturn(false);
        when(passwordEncoder.encode(dtoValido.getPassword())).thenReturn("passwordEncriptada");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuarioGuardado);

        // Act
        UsuarioResponseDTO resultado = usuarioService.crear(dtoValido);

        // Assert
        assertNotNull(resultado);
        assertEquals("Juan Perez", resultado.getNombre());
        assertEquals("juan@gmail.com", resultado.getEmail());
        assertTrue(resultado.isActivo());
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    void crear_emailDuplicado_lanzaExcepcion() {
        // Arrange
        when(usuarioRepository.existsByEmail(dtoValido.getEmail())).thenReturn(true);

        // Act + Assert
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> usuarioService.crear(dtoValido));

        assertEquals("Ya existe un usuario con ese email", ex.getMessage());
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void crear_usernameDuplicado_lanzaExcepcion() {
        // Arrange
        when(usuarioRepository.existsByEmail(dtoValido.getEmail())).thenReturn(false);
        when(usuarioRepository.existsByUsername(dtoValido.getUsername())).thenReturn(true);

        // Act + Assert
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> usuarioService.crear(dtoValido));

        assertEquals("Ya existe un usuario con ese username", ex.getMessage());
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void obtenerPorId_existente_retornaUsuario() {
        // Arrange
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioGuardado));

        // Act
        UsuarioResponseDTO resultado = usuarioService.obtenerPorId(1L);

        // Assert
        assertEquals(1L, resultado.getId());
        assertEquals("juan@gmail.com", resultado.getEmail());
    }

    @Test
    void obtenerPorId_noExistente_lanzaUsuarioNotFoundException() {
        // Arrange
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        // Act + Assert
        assertThrows(UsuarioNotFoundException.class,
                () -> usuarioService.obtenerPorId(99L));
    }

    @Test
    void listar_retornaListaDeUsuarios() {
        // Arrange
        when(usuarioRepository.findAll()).thenReturn(List.of(usuarioGuardado));

        // Act
        List<UsuarioResponseDTO> resultado = usuarioService.listar();

        // Assert
        assertEquals(1, resultado.size());
        assertEquals("juan@gmail.com", resultado.get(0).getEmail());
    }

    @Test
    void actualizar_existente_retornaUsuarioActualizado() {
        // Arrange
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioGuardado));
        when(passwordEncoder.encode(anyString())).thenReturn("nuevaPasswordEncriptada");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuarioGuardado);

        UsuarioRequestDTO dtoActualizado = new UsuarioRequestDTO();
        dtoActualizado.setNombre("Juan Actualizado");
        dtoActualizado.setEmail("juan@gmail.com");
        dtoActualizado.setPassword("nuevaPassword");
        dtoActualizado.setUsername("juanp");

        // Act
        UsuarioResponseDTO resultado = usuarioService.actualizar(1L, dtoActualizado);

        // Assert
        assertNotNull(resultado);
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    void actualizar_noExistente_lanzaUsuarioNotFoundException() {
        // Arrange
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        // Act + Assert
        assertThrows(UsuarioNotFoundException.class,
                () -> usuarioService.actualizar(99L, dtoValido));
    }

    @Test
    void eliminar_existente_eliminaCorrectamente() {
        // Arrange
        when(usuarioRepository.existsById(1L)).thenReturn(true);

        // Act
        usuarioService.eliminar(1L);

        // Assert
        verify(usuarioRepository, times(1)).deleteById(1L);
    }

    @Test
    void eliminar_noExistente_lanzaUsuarioNotFoundException() {
        // Arrange
        when(usuarioRepository.existsById(99L)).thenReturn(false);

        // Act + Assert
        assertThrows(UsuarioNotFoundException.class,
                () -> usuarioService.eliminar(99L));

        verify(usuarioRepository, never()).deleteById(any());
    }
}
