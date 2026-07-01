package steamverde.biblioteca.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import steamverde.biblioteca.client.UsuarioClient;
import steamverde.biblioteca.dto.BibliotecaItemRequestDTO;
import steamverde.biblioteca.exception.BibliotecaItemNotFoundException;
import steamverde.biblioteca.model.BibliotecaItem;
import steamverde.biblioteca.repository.BibliotecaRepository;

import java.util.List;

@Slf4j// Lombok genera automáticamente un logger llamado log
@Service// Define esta clase como un servicio de Spring
@RequiredArgsConstructor// Lombok genera automáticamente el constructor con atributos final
public class BibliotecaServiceImpl implements BibliotecaService { // Implementación del servicio encargado de la lógica de negocio de biblioteca

    private final BibliotecaRepository bibliotecaRepository;// Repositorio encargado de acceder a la base de datos
    private final UsuarioClient usuarioClient;// Cliente Feign utilizado para comunicarse con el microservicio de usuarios

    @Override
    public BibliotecaItem agregarJuego(BibliotecaItemRequestDTO dto) {// Metodo encargado de agregar un juego a la bibliote
        log.info("Agregando juego {} a la biblioteca del usuario {}", dto.getJuegoId(), dto.getUsuarioId());  // Registra la operación en logs

        // Comunicación entre microservicios: validar que el usuario exista
        try {
            usuarioClient.validarUsuario(dto.getUsuarioId());// Llama al microservicio de usuarios para validar el usuario
            log.info("Usuario ID {} validado correctamente", dto.getUsuarioId());// Registra validación exitosa
        } catch (Exception e) {
            log.error("Usuario con ID {} no existe", dto.getUsuarioId());// Registra error si el usuario no existe
            throw new RuntimeException("No se puede agregar el juego: Usuario no encontrado");// Lanza excepción si el usuario no existe
        }

        // CORRECCIÓN: Regla de negocio - un usuario no puede tener el mismo juego dos veces
        if (bibliotecaRepository.existsByUsuarioIdAndJuegoId(dto.getUsuarioId(), dto.getJuegoId())) {
            log.warn("El usuario {} ya tiene el juego {} en su biblioteca", dto.getUsuarioId(), dto.getJuegoId());// Registra advertencia si el juego ya existe
            throw new RuntimeException("El usuario ya tiene este juego en su biblioteca");// Lanza excepción si el juego ya está agregado
        }
        // Construye el objeto BibliotecaItem
        BibliotecaItem item = BibliotecaItem.builder()
                .usuarioId(dto.getUsuarioId())// Asigna el ID del usuario
                .juegoId(dto.getJuegoId())// Asigna el ID del juego
                .build();
        // Guarda el juego en la biblioteca
        BibliotecaItem guardado = bibliotecaRepository.save(item);
        log.info("Juego agregado a biblioteca con id: {}", guardado.getId());// Registra operación exitosa
        return guardado;// Retorna el ítem guardado
    }

    @Override
    public List<BibliotecaItem> listarPorUsuario(Long usuarioId) {// Metodo encargado de listar los juegos de un usuario
        log.info("Listando biblioteca del usuario {}", usuarioId);// Registra operación en logs
        return bibliotecaRepository.findByUsuarioId(usuarioId);// Retorna la lista de juegos del usuario
    }

    @Override
    public boolean tieneJuego(Long usuarioId, Long juegoId) {// Metodo encargado de verificar si un usuario posee un juego
        log.info("Verificando si usuario {} tiene juego {}", usuarioId, juegoId);// Registra operación en logs
        return bibliotecaRepository.existsByUsuarioIdAndJuegoId(usuarioId, juegoId);// Retorna true si el usuario posee el juego
    }
}
