package steamverde.restringidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "usuarios-service", url = "${usuarios.service.url:http://localhost:8080}")
public interface UsuarioClient {

    @GetMapping("/api/usuarios/{usuarioId}/validar")
    void validarUsuario(@PathVariable Long usuarioId);
}
