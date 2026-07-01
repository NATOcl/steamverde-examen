package steamverde.usuarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * CORRECCION: Se agrega @EnableDiscoveryClient para que este microservicio
 * se registre automaticamente en Eureka Server al arrancar.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class UsuariosApplication {
	public static void main(String[] args) {
		SpringApplication.run(UsuariosApplication.class, args);
	}
}
