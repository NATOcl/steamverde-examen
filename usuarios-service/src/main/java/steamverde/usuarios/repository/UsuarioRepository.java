package steamverde.usuarios.repository;

import steamverde.usuarios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);
    // Busca un usuario por su email
    // Retorna un Optional para evitar errores si no existe
    Optional<Usuario> findByUsername(String username);
    // Busca un usuario por su username
    // Retorna un Optional con el usuario encontrado
    boolean existsByEmail(String email);
    // Verifica si ya existe un usuario con ese email
    // Retorna true si existe, false si no
    boolean existsByUsername(String username);
    // Verifica si ya existe un usuario con ese username
    // Retorna true si existe, false si no
}