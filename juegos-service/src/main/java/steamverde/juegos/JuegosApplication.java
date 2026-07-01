package steamverde.juegos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

// CORRECCION: se agrega @EnableDiscoveryClient para registrarse en Eureka
@SpringBootApplication
@EnableDiscoveryClient
public class JuegosApplication {
	public static void main(String[] args) {
		SpringApplication.run(JuegosApplication.class, args);
	}
}
