package steamverde.resenas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
// CORRECCION: se agrega @EnableDiscoveryClient para registrarse en Eureka
@EnableDiscoveryClient
public class ResenasApplication {
	public static void main(String[] args) {
		SpringApplication.run(ResenasApplication.class, args);
	}
}
