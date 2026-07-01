CREATE TABLE IF NOT EXISTS restringidos (
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   usuario_id BIGINT NOT NULL,
   restringido_id BIGINT NOT NULL,
   fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
   UNIQUE KEY uk_usuario_restringido (usuario_id, restringido_id)
);
