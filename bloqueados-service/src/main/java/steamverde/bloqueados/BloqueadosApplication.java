package steamverde.bloqueados;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient
public class BloqueadosApplication {
    public static void main(String[] args) {
        SpringApplication.run(BloqueadosApplication.class, args);
    }
}
