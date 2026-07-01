package steamverde.usuarios.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import steamverde.usuarios.dto.UsuarioRequestDTO;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Pruebas de integracion del UsuarioController.
 * Levanta el contexto completo de Spring (con base de datos real configurada
 * en application.properties) y prueba los endpoints REST end-to-end.
 *
 * @Transactional revierte los cambios en la BD despues de cada test,
 * para que las pruebas no dejen datos basura.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class UsuarioControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void crear_usuarioValido_retorna201() throws Exception {
        UsuarioRequestDTO dto = new UsuarioRequestDTO();
        dto.setNombre("Test Usuario");
        dto.setEmail("test_integration@gmail.com");
        dto.setPassword("123456");
        dto.setUsername("test_integration_user");

        mockMvc.perform(post("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("test_integration@gmail.com"))
                .andExpect(jsonPath("$.activo").value(true));
    }

    @Test
    void crear_datosInvalidos_retorna400() throws Exception {
        UsuarioRequestDTO dto = new UsuarioRequestDTO();
        dto.setNombre(""); // nombre vacio -> falla @NotBlank
        dto.setEmail("correo-invalido"); // email mal formado -> falla @Email
        dto.setPassword("123"); // muy corto -> falla @Size
        dto.setUsername("ab"); // muy corto -> falla @Size

        mockMvc.perform(post("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser // Simula un usuario autenticado para endpoints protegidos
    void listar_retorna200() throws Exception {
        mockMvc.perform(get("/api/usuarios"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser
    void obtenerPorId_noExistente_retorna404() throws Exception {
        mockMvc.perform(get("/api/usuarios/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void listar_sinToken_retorna401o403() throws Exception {
        // Sin @WithMockUser, no hay token -> Spring Security bloquea el acceso
        mockMvc.perform(get("/api/usuarios"))
                .andExpect(status().is4xxClientError());
    }
}
