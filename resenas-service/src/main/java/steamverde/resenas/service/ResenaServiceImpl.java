package steamverde.resenas.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import steamverde.resenas.client.JuegoClient;
import steamverde.resenas.client.UsuarioClient;
import steamverde.resenas.model.Resena;
import steamverde.resenas.repository.ResenaRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor

public class ResenaServiceImpl implements ResenaService{
    private final ResenaRepository resenaRepository;
    private final UsuarioClient usuarioClient;
    private final JuegoClient juegoClient;

    @Override
    public Resena crearResena(Resena resena){
        log.info("Intentado crear reseña para el juego ID: {}",resena.getJuegoId());

        try {
            usuarioClient.validarUsuario(resena.getUsuarioId());
            log.info("Usuario ID {} validado correctamente",resena.getUsuarioId());
        } catch (Exception e){
            log.error("Error: el error con ID {} no existe",resena.getUsuarioId());
            throw new RuntimeException("No se puede crear la reseña: el usuario no existe");
        }

        try {
            juegoClient.validarJuego(resena.getJuegoId());
            log.info("Juego ID {} validado correctamente",resena.getJuegoId());
        } catch (Exception e){
            log.error("Error:El juego con ID {} no existe",resena.getJuegoId());
            throw new RuntimeException("No se puede crear la reseña: juego no encotrado");

        }

        if (resena.getCalificacion() < 1 || resena.getCalificacion() > 5){
            log.warn("Clasificacion invalida: {}", resena.getCalificacion());
            throw new RuntimeException("La clasificacion debe estar entre 1 y 5");
        }

        if (resenaRepository.existsByUsuarioIdAndJuegoId(resena.getUsuarioId(),resena.getJuegoId())){
            log.warn("El usuario {} ya reseño el juego {}",resena.getUsuarioId(),resena.getJuegoId());
            throw new RuntimeException("El usuario ya ha reseñado este juego");
        }

        Resena guardada = resenaRepository.save(resena);
        log.info("Reseña creada existosamente con ID: {}",guardada.getId());
        return guardada;
    }

    @Override
    public List<Resena> listarPorJuego(Long juegoId){
        log.info("Listando reseñas del juego {}",juegoId);
        return resenaRepository.findByJuegoId(juegoId);
    }

    @Override
    public List<Resena> listarPorUsuario(Long usuarioId){
        log.info("Listando reseñas del usuario {}", usuarioId);
        return resenaRepository.findByUsuarioId(usuarioId);
    }
}