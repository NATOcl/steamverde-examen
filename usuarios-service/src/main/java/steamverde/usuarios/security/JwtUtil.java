package steamverde.usuarios.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * Utilidad para generar y validar tokens JWT.
 * El token se firma con una clave secreta y contiene el email del usuario
 * como "subject" y una fecha de expiracion.
 */
@Component
public class JwtUtil {

    // Clave secreta para firmar el token. En produccion deberia ir en application.properties
    // y nunca en el codigo, pero para fines academicos se deja aqui de forma simple.
    private static final String SECRET = "SteamVerdeClaveSecretaSuperLargaParaJWT2026SeguridadDuocUC";
    private static final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes());

    // El token expira en 2 horas (en milisegundos)
    private static final long EXPIRATION_MS = 2 * 60 * 60 * 1000;

    /**
     * Genera un token JWT para el usuario que inicio sesion.
     * @param email correo del usuario (se usa como identificador del token)
     * @return token JWT firmado
     */
    public String generarToken(String email) {
        Date ahora = new Date();
        Date expiracion = new Date(ahora.getTime() + EXPIRATION_MS);

        return Jwts.builder()
                .subject(email)
                .issuedAt(ahora)
                .expiration(expiracion)
                .signWith(KEY)
                .compact();
    }

    /**
     * Extrae el email (subject) desde el token.
     */
    public String obtenerEmailDesdeToken(String token) {
        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    /**
     * Valida que el token sea correcto y no haya expirado.
     */
    public boolean validarToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(KEY)
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
