package steamverde.deseado.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import steamverde.deseado.client.JuegoClient;
import steamverde.deseado.client.UsuarioClient;
import steamverde.deseado.dto.DeseadoItemRequestDTO;
import steamverde.deseado.exception.DeseadoItemNotFoundException;
import steamverde.deseado.model.DeseadoItem;
import steamverde.deseado.repository.DeseadoItemRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor

public class DeseadoItemServiceImpl implements  DeseadoItemService{

    private final DeseadoItemRepository repository;
    private final UsuarioClient usuarioClient;
    private final JuegoClient juegoClient;

    @Override
    public DeseadoItem agregar(DeseadoItemRequestDTO dto) {
        log.info("Agregando juego {} a usuario {}",dto.getJuegoId(),dto.getUsuarioId());

        try {
            usuarioClient.validarUsuario(dto.getUsuarioId());
            log.info("Usuario validado correctamente");
        } catch (Exception e) {
            log.error("error validando usuario");
            throw new RuntimeException("El usuario no existe");
        }

        try {
            juegoClient.validarJuego(dto.getJuegoId());
            log.info("Juego validado Correctamente");
        } catch (Exception e) {
            log.error("error validando juego");
            throw new RuntimeException("El juego no existe");
        }

        if (repository.existsByUsuarioIdAndJuegoId(dto.getUsuarioId(), dto.getJuegoId())){
            log.warn("la relacion ya existe");
            throw new RuntimeException("La relacion ya existe");
        }

        DeseadoItem item = DeseadoItem.builder()
                .usuarioId(dto.getUsuarioId())
                .juegoId(dto.getJuegoId())
                .build();
        return  repository.save(item);
    }

    @Override
    public List<DeseadoItem> listarPorUsuarioId(Long usuarioId){
        log.info("Listando registros de usuario {}", usuarioId);
        return  repository.findByUsuarioId(usuarioId);
    }

    @Override
    public boolean existe(Long usuarioId, Long juegoId){
        log.info("Verificando si existe la relacion");
        return repository.existsByUsuarioIdAndJuegoId(usuarioId,juegoId);
    }

    @Override
    public  void  eliminar(Long usuarioId, Long juegoId){
        log.info("Eliminando relacion");
        if(!repository.existsByUsuarioIdAndJuegoId(usuarioId,juegoId)){
            throw new DeseadoItemNotFoundException("No existe relacion");
        }
        repository.deleteByUsuarioIdAndJuegoId(usuarioId, juegoId);
        log.info("Relacion eliminada correctamente");
    }
}