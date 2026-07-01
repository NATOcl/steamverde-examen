CREATE TABLE IF NOT EXISTS favoritos (
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   usuario_id BIGINT NOT NULL,
   juego_id BIGINT NOT NULL,
   fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
   UNIQUE KEY uk_usuario_juego (usuario_id, juego_id)
);
