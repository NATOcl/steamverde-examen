-- Script de inicializacion de SteamVerde
-- Se ejecuta automaticamente al crear el contenedor MySQL

USE steam_verde;

CREATE TABLE IF NOT EXISTS usuarios (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre   VARCHAR(255) NOT NULL,
    email    VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    username VARCHAR(255) UNIQUE,
    activo   BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS juegos (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(255) NOT NULL,
    descripcion VARCHAR(400),
    precio      DOUBLE NOT NULL,
    categoria   VARCHAR(100),
    stock       INT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS carrito_items (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    juego_id   BIGINT NOT NULL,
    cantidad   INT    NOT NULL DEFAULT 1 CHECK (cantidad > 0),
    CONSTRAINT fk_carrito_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
    CONSTRAINT fk_carrito_juego   FOREIGN KEY (juego_id)   REFERENCES juegos(id)
);

CREATE TABLE IF NOT EXISTS biblioteca_items (
    id                BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id        BIGINT NOT NULL,
    juego_id          BIGINT NOT NULL,
    fecha_adquisicion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS resenas (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    comentario   TEXT NOT NULL,
    calificacion INT  NOT NULL CHECK (calificacion >= 1 AND calificacion <= 5),
    usuario_id   BIGINT NOT NULL,
    juego_id     BIGINT NOT NULL,
    CONSTRAINT fk_resena_usuario      FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
    CONSTRAINT fk_resena_juego        FOREIGN KEY (juego_id)   REFERENCES juegos(id),
    CONSTRAINT uq_resena_usuario_juego UNIQUE (usuario_id, juego_id)
);

CREATE TABLE IF NOT EXISTS amigos (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id    BIGINT NOT NULL,
    amigo_id      BIGINT NOT NULL,
    fecha_amistad TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_usuario_amigo (usuario_id, amigo_id)
);

CREATE TABLE IF NOT EXISTS bloqueados (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id     BIGINT NOT NULL,
    bloqueado_id   BIGINT NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_usuario_bloqueado (usuario_id, bloqueado_id)
);

CREATE TABLE IF NOT EXISTS deseados (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id     BIGINT NOT NULL,
    juego_id       BIGINT NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_usuario_juego_des (usuario_id, juego_id)
);

CREATE TABLE IF NOT EXISTS favoritos (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id     BIGINT NOT NULL,
    juego_id       BIGINT NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_usuario_juego_fav (usuario_id, juego_id)
);

CREATE TABLE IF NOT EXISTS restringidos (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id     BIGINT NOT NULL,
    restringido_id BIGINT NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_usuario_restringido (usuario_id, restringido_id)
);
