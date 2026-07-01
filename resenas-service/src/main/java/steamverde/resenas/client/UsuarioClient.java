package steamverde.resenas.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "usuarios-ms", url = "http://localhost:8080/api/usuarios")
public interface UsuarioClient {
    @GetMapping("/{id}")
    Object validarUsuario(@PathVariable("id") Long id);
}