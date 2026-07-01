CREATE TABLE IF NOT EXISTS amigos (
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   usuario_id BIGINT NOT NULL,
   amigo_id BIGINT NOT NULL,
   fecha_amistad TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
   UNIQUE KEY uk_usuario_amigo (usuario_id, amigo_id)
);
