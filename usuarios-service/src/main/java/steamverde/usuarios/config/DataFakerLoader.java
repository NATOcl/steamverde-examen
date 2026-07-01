package steamverde.usuarios.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.datafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import steamverde.usuarios.model.Usuario;
import steamverde.usuarios.repository.UsuarioRepository;

import java.util.Locale;

/**
 * CORRECCION/MEJORA: Carga datos de prueba automaticamente al iniciar
 * el microservicio usando DataFaker, para no tener que crear usuarios
 * manualmente cada vez que se reinicia la aplicacion.
 *
 * Solo se ejecuta si la tabla usuarios esta vacia, para no duplicar
 * datos en cada arranque.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataFakerLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    private static final int CANTIDAD_USUARIOS_FALSOS = 5;

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() > 0) {
            log.info("Ya existen usuarios en la base de datos, no se generan datos de prueba con DataFaker");
            return;
        }

        log.info("Generando {} usuarios de prueba con DataFaker...", CANTIDAD_USUARIOS_FALSOS);

        Faker faker = new Faker(new Locale("es"));

        for (int i = 0; i < CANTIDAD_USUARIOS_FALSOS; i++) {
            String nombre = faker.name().fullName();
            String username = faker.internet().username();
            String email = faker.internet().emailAddress();

            // Evita duplicados si DataFaker genera el mismo email/username dos veces
            if (usuarioRepository.existsByEmail(email) || usuarioRepository.existsByUsername(username)) {
                continue;
            }

            Usuario usuario = Usuario.builder()
                    .nombre(nombre)
                    .email(email)
                    .username(username)
                    // Contraseña por defecto para todos los usuarios de prueba: "123456"
                    .password(passwordEncoder.encode("123456"))
                    .activo(true)
                    .build();

            usuarioRepository.save(usuario);
            log.info("Usuario de prueba creado: {} ({})", nombre, email);
        }

        log.info("Carga de datos de prueba con DataFaker finalizada");
    }
}
