package steamverde.biblioteca.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "usuarios-ms", url = "http://localhost:8080/api/usuarios")
public interface UsuarioClient {
    @GetMapping("/{id}")// Realiza una petición HTTP GET al endpoint /{id}
    Object validarUsuario(@PathVariable("id") Long id);
    // Envía el ID del usuario en la URL
    // y valida si el usuario existe
}