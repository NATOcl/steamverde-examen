CREATE TABLE IF NOT EXISTS bloqueados (
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   usuario_id BIGINT NOT NULL,
   bloqueado_id BIGINT NOT NULL,
   fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
   UNIQUE KEY uk_usuario_bloqueado (usuario_id, bloqueado_id)
);
