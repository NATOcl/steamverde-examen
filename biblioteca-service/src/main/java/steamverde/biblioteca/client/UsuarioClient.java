package steamverde.biblioteca.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "usuarios-ms", url = "${usuarios.service.url}/api/usuarios")
public interface UsuarioClient {
    @GetMapping("/{id}/validar")
    Object validarUsuario(@PathVariable("id") Long id);

}
