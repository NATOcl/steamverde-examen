package steamverde.juegos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;


@SpringBootApplication
@EnableDiscoveryClient
public class JuegosApplication {
	public static void main(String[] args) {
		SpringApplication.run(JuegosApplication.class, args);
	}
}
