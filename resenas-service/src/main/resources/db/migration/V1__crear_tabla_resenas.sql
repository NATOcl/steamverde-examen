
CREATE TABLE IF NOT EXISTS resenas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    comentario TEXT        NOT NULL,
    calificacion INT       NOT NULL CHECK (calificacion >= 1 AND calificacion <= 5),
    usuario_id BIGINT      NOT NULL,
    juego_id   BIGINT      NOT NULL,
    --
    CONSTRAINT fk_resena_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
    --
    CONSTRAINT fk_resena_juego   FOREIGN KEY (juego_id)   REFERENCES juegos(id),
    --
    CONSTRAINT uq_resena_usuario_juego UNIQUE (usuario_id, juego_id)
    );
