-- CORRECCIÓN: El SQL original del carrito no tenía FKs ni restricciones.
-- Se agrega integridad referencial y la restricción de cantidad positiva.

CREATE TABLE IF NOT EXISTS carrito_items (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT  NOT NULL,
    juego_id   BIGINT  NOT NULL,
    cantidad   INT     NOT NULL DEFAULT 1 CHECK (cantidad > 0),
    CONSTRAINT fk_carrito_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
    CONSTRAINT fk_carrito_juego   FOREIGN KEY (juego_id)   REFERENCES juegos(id)
    );
