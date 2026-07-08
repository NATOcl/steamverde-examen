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
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceImplTest{

    @Mock
    private UsuarioRepository usuarioRepository;
    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    private UsuarioRequestDTO dtoValido;
    private Usuario usuarioGuardado;

    @BeforeEach
    void setUp(){
        dtoValido = new UsuarioRequestDTO();
        dtoValido.setNombre("Nicolas Testeado");
        dtoValido.setEmail("Troncoso@gmail.com");
        dtoValido.setPassword("123123");
        dtoValido.setUsername("natocl");

        usuarioGuardado = Usuario.builder()
                .id(1L)
                .nombre("Nicolas Testeado")
                .email("Troncoso@gmail.com")
                .password("123123")
                .username("natocl")
                .activo(true)
                .build();
    }

    @Test
    void crear_usuarioValido_retornaUsuarioCreado(){
        when(usuarioRepository.existsByEmail(dtoValido.getEmail())).thenReturn(false);
        when(usuarioRepository.existsByUsername(dtoValido.getUsername())).thenReturn(false);
        when(passwordEncoder.encode(dtoValido.getPassword())).thenReturn("passwordEncriptada");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuarioGuardado);

        UsuarioResponseDTO resultado = usuarioService.crear(dtoValido);

        assertNotNull(resultado);
        assertEquals("Nicolas Testeado",resultado.getNombre());
        assertEquals("Troncoso@gmail.com",resultado.getEmail());
        assertTrue(resultado.isActivo());
        verify(usuarioRepository, times(1)).save(any(Usuario.class));

    }

    @Test
    void crear_emailDuplicado_lanzaExcepcion(){
        when(usuarioRepository.existsByEmail(dtoValido.getEmail())).thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> usuarioService.crear(dtoValido));

        assertEquals("Ya existe un usuario con ese email",ex.getMessage());
        verify(usuarioRepository,never()).save(any(Usuario.class));
    }

    @Test
    void crear_usernameDuplicado_lanzaExcepcion() {
        when(usuarioRepository.existsByEmail(dtoValido.getEmail())).thenReturn(false);
        when(usuarioRepository.existsByUsername(dtoValido.getUsername())).thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> usuarioService.crear(dtoValido));

        assertEquals("Ya existe un usuario con ese username", ex.getMessage());
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void obtenerPorId_existente_retornaUsuario(){
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioGuardado));

        UsuarioResponseDTO resultado = usuarioService.obtenerPorId(1L);

        assertEquals(1L,resultado.getId());
        assertEquals("Troncoso@gmail.com",resultado.getEmail());

    }

    @Test
    void obtenerPorId_noExistente_lanzaUsuarioNotFoundException(){
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(UsuarioNotFoundException.class,
                () -> usuarioService.obtenerPorId(99L));
    }

    @Test
    void listar_retornaListaDeUsuarios(){
        when(usuarioRepository.findAll()).thenReturn(List.of(usuarioGuardado));

        List<UsuarioResponseDTO> resultado = usuarioService.listar();

        assertEquals(1,resultado.size());
        assertEquals("Troncoso@gmail.com",resultado.get(0).getEmail());
    }

    @Test
    void actualizar_existente_retornaUsuarioActualizado(){
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioGuardado));
        when(passwordEncoder.encode(anyString())).thenReturn("nuevaPasswordEncriptada");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuarioGuardado);

        UsuarioRequestDTO dtoActualizado = new UsuarioRequestDTO();
        dtoActualizado.setNombre("Nicolas Testeado");
        dtoActualizado.setEmail("Troncoso@gmail.com");
        dtoActualizado.setPassword("123123");
        dtoActualizado.setUsername("natocl");

        UsuarioResponseDTO resultado = usuarioService.actualizar(1L,dtoActualizado);

        assertNotNull(resultado);
        verify(usuarioRepository,times(1)).save(any(Usuario.class));

    }

    @Test
    void actualizar_noExistente_lanzaUsuarioNotFoundException(){
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(UsuarioNotFoundException.class,
                () -> usuarioService.actualizar(99L,dtoValido));
    }

    @Test
    void eliminar_existente_eliminaCorrectamente(){
        when(usuarioRepository.existsById(1L)).thenReturn(true);

        usuarioService.eliminar(1L);

        verify(usuarioRepository,times(1)).deleteById(1L);
    }

    @Test
    void eliminar_noExistente_lanzaUsuarioNotFoundException(){
        when(usuarioRepository.existsById(99L)).thenReturn(false);

        assertThrows(UsuarioNotFoundException.class,
                () -> usuarioService.eliminar(99L));

        verify(usuarioRepository,never()).deleteById(any());
    }


}