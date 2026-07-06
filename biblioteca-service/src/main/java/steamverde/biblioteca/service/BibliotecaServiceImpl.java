package steamverde.biblioteca.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import steamverde.biblioteca.client.JuegoClient;
import steamverde.biblioteca.client.UsuarioClient;
import steamverde.biblioteca.dto.BibliotecaItemRequestDTO;
import steamverde.biblioteca.exception.BibliotecaItemNotFoundException;
import steamverde.biblioteca.model.BibliotecaItem;
import steamverde.biblioteca.repository.BibliotecaRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor

public class BibliotecaServiceImpl implements BibliotecaService {

    private final BibliotecaRepository bibliotecaRepository;
    private final UsuarioClient usuarioClient;
    private final JuegoClient juegoClient;

    @Override
    public BibliotecaItem agregarJuego(BibliotecaItemRequestDTO dto) {
        log.info("Agregando juego {} a la bibloteca usuario {}", dto.getJuegoId(),dto.getUsuarioId());
        try {
            usuarioClient.validarUsuario(dto.getUsuarioId());
            log.info("Usuario ID {} validado correctamente",dto.getUsuarioId());
        } catch (Exception e) {
            log.error("Usuario con ID {} no existe",dto.getUsuarioId());
            throw new RuntimeException("No se pudo agregar el juego: Usuario no encontrado");
        }

        try {
            juegoClient.validarJuego(dto.getJuegoId());
            log.info("Juego con ID {} validado correctamente",dto.getJuegoId());
        } catch (Exception e) {
            log.error("Juego con ID {} no existe",dto.getJuegoId());
            throw new RuntimeException("No se puede agregar el juego: Juego no existe");
        }

        if (bibliotecaRepository.existsByUsuarioIdAndJuegoId(dto.getUsuarioId(),dto.getJuegoId())) {
           log.warn("El usuario {} ya tiene el juego {} en su bibloteca",dto.getUsuarioId(),dto.getJuegoId());
           throw new RuntimeException("El usuario ya tiene este juego en su biblioteca");
        }

        BibliotecaItem item = BibliotecaItem.builder()
                .usuarioId(dto.getUsuarioId())
                .juegoId(dto.getJuegoId())
                .build();

        BibliotecaItem guardado = bibliotecaRepository.save(item);
        log.info("Juego agregado a la biblioteca con id: {}",guardado.getId());
        return guardado;
    }

    @Override
    public List<BibliotecaItem> listarPorUsuario(Long usuarioId) {
        log.info("Listado bibloteca del usuario {}",usuarioId);
        return bibliotecaRepository.findByUsuarioId(usuarioId);
    }
    @Override
    public  boolean tieneJuego(Long usuarioId, Long juegoId){
        log.info("Verificando si usuario {} tiene juego {}",usuarioId,juegoId);
        return bibliotecaRepository.existsByUsuarioIdAndJuegoId(usuarioId,juegoId);
    }
}