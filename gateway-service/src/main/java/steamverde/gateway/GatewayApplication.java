package steamverde.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * API Gateway: punto de entrada unico para todos los microservicios.
 * Usa Eureka para descubrir donde esta cada microservicio y redirige
 * las peticiones segun las rutas configuradas en application.properties.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class GatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
}
