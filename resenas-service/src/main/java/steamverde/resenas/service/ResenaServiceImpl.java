package steamverde.resenas.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import steamverde.resenas.client.UsuarioClient;
import steamverde.resenas.exception.ResenaNotFoundException;
import steamverde.resenas.model.Resena;
import steamverde.resenas.repository.ResenaRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ResenaServiceImpl implements ResenaService {// Implementación del servicio encargado de la lógica de negocio de reseñas

    private final ResenaRepository resenaRepository;// Repositorio encargado de acceder a la base de datos de reseñas
    private final UsuarioClient usuarioClient;// Cliente utilizado para comunicarse con el microservicio de usuarios

    @Override
    public Resena crearResena(Resena resena) { //Metodo encargado de crear una nueva reseña
        log.info("Intentando crear reseña para el juego ID: {}", resena.getJuegoId());// Registra en logs el intento de creación de la reseña

        try {
            usuarioClient.validarUsuario(resena.getUsuarioId());
            log.info("Usuario ID {} validado correctamente", resena.getUsuarioId()); // Verifica si el usuario existe en el microservicio de usuarios
        } catch (Exception e) {
            log.error("Error: El usuario con ID {} no existe en el sistema", resena.getUsuarioId()); // Registra el error si el usuario no existe
            throw new RuntimeException("No se puede crear la reseña: Usuario no encontrado");// Lanza excepción si el usuario no existe
        }

        if (resena.getCalificacion() < 1 || resena.getCalificacion() > 5) {// Verifica que la calificación esté entre 1 y 5
            log.warn("Calificación inválida: {}", resena.getCalificacion()); // Registra advertencia por calificación inválida
            throw new RuntimeException("La calificación debe estar entre 1 y 5");// Lanza excepción si la calificación es inválida
        }

        // Regla de negocio:
        // Un usuario no puede reseñar el mismo juego más de una vez
        if (resenaRepository.existsByUsuarioIdAndJuegoId(resena.getUsuarioId(), resena.getJuegoId())) {
            log.warn("El usuario {} ya reseñó el juego {}", resena.getUsuarioId(), resena.getJuegoId());
            throw new RuntimeException("El usuario ya ha reseñado este juego");// Lanza excepción si el usuario ya realizó una reseñ
        }

        Resena guardada = resenaRepository.save(resena);// Guarda la reseña en la base de datos
        log.info("Reseña creada exitosamente con id: {}", guardada.getId()); // Registra que la reseña fue creada correctamente
        return guardada;// Retorna la reseña guardada
    }

    @Override
    public List<Resena> listarPorJuego(Long juegoId) {
        log.info("Listando reseñas del juego {}", juegoId);
        return resenaRepository.findByJuegoId(juegoId);
    }

    @Override
    public List<Resena> listarPorUsuario(Long usuarioId) {  // Obtiene todas las reseñas de un juego específico
        log.info("Listando reseñas del usuario {}", usuarioId);// Registra la operación en logs
        return resenaRepository.findByUsuarioId(usuarioId);// Retorna la lista de reseñas del juego
    }
}
