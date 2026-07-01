package steamverde.resenas.service;

import steamverde.resenas.model.Resena;
import java.util.List;


public interface ResenaService {
    Resena crearResena(Resena resena);
    List<Resena> listarPorJuego(Long juegoId);
    List<Resena> listarPorUsuario(Long usuarioId); // nuevo
}
