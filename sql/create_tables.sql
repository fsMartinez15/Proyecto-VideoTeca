-- SQL para crear la base de datos y tablas
CREATE DATABASE IF NOT EXISTS videoteca CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE videoteca;

CREATE TABLE IF NOT EXISTS genero (
  id_genero BIGINT AUTO_INCREMENT PRIMARY KEY,
  descripcion VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS actor (
  id_actor BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(255),
  nacionalidad VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS pelicula (
  id_pelicula BIGINT AUTO_INCREMENT PRIMARY KEY,
  titulo VARCHAR(255),
  anio_estreno INT,
  sinopsis TEXT,
  id_genero BIGINT,
  CONSTRAINT fk_pelicula_genero FOREIGN KEY (id_genero) REFERENCES genero(id_genero) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS pelicula_actor (
  id_pelicula BIGINT,
  id_actor BIGINT,
  PRIMARY KEY (id_pelicula, id_actor),
  CONSTRAINT fk_pa_pelicula FOREIGN KEY (id_pelicula) REFERENCES pelicula(id_pelicula) ON DELETE CASCADE,
  CONSTRAINT fk_pa_actor FOREIGN KEY (id_actor) REFERENCES actor(id_actor) ON DELETE CASCADE
);
