package steamverde.favorito.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "juegos-service", url = "${juegos.service.url:http://localhost:8081}")
public interface JuegoClient {

    @GetMapping("/api/juegos/{id}")
    Object validarJuego(@PathVariable("id") Long juegoId);
}