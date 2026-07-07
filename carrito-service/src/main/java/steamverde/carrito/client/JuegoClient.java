package steamverde.carrito.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import steamverde.carrito.dto.JuegoDTO;

@FeignClient(name= "juegos-ms", url = "${juegos.service.url:http://localhost:8081}")
public interface JuegoClient {
    @GetMapping("/api/juegos/{id}")
    JuegoDTO obtenerJuego(@PathVariable("id") Long juegoId);
}
