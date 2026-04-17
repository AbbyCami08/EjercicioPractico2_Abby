DROP USER IF EXISTS 'usuario_caso_practico_02'@'localhost';

CREATE USER 'usuario_caso_practico_02'@'localhost'
IDENTIFIED BY '12345';

GRANT ALL PRIVILEGES ON eventos.*
TO 'usuario_caso_practico_02'@'localhost';

FLUSH PRIVILEGES;

DROP DATABASE IF EXISTS eventos;
CREATE DATABASE eventos
 CHARACTER SET = utf8mb4
 COLLATE = utf8mb4_unicode_ci;
USE eventos;
-- Tabla roles
CREATE TABLE rol (
 id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
 nombre VARCHAR(100) NOT NULL UNIQUE
);
-- Tabla usuarios
CREATE TABLE usuario (
 id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
 nombre VARCHAR(150),
 email VARCHAR(200) UNIQUE,
 password VARCHAR(255),
 rol_id BIGINT UNSIGNED,
 activo BOOLEAN DEFAULT TRUE,
 fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
 FOREIGN KEY (rol_id) REFERENCES rol(id)
);
-- Tabla eventos
CREATE TABLE evento (
 id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
 nombre VARCHAR(150),
 descripcion TEXT,
 fecha DATE,
 capacidad INT,
 activo BOOLEAN DEFAULT TRUE
);
-- Datos de prueba
INSERT INTO rol (nombre) VALUES ('ADMIN'), ('ORGANIZADOR'), ('CLIENTE');
INSERT INTO usuario (nombre, email, password, rol_id) VALUES
('Admin', 'admin@email.com', '12345', 1),
('Organizador', 'org@email.com', '12345', 2),
('Cliente', 'cliente@email.com', '12345', 3);
INSERT INTO evento (nombre, descripcion, fecha, capacidad) VALUES
('Conferencia Tech', 'Evento de tecnología', '2026-05-10', 100),
('Taller Web', 'Curso práctico', '2026-06-15', 50);

UPDATE usuario 
SET password = '$2a$10$QK1yjQdnPcc6xo/jpqFeVeKUsC.1R705qHr7/nLiHmfQPizzwfwOG'
WHERE email = 'admin@email.com';

UPDATE usuario 
SET password = '$2a$10$CCvSwJAKfi2FM9cKyZ5ybeW9jU.NDPX/Ht7Vk5S2AtP5UngsdOtKK'
WHERE email = 'org@email.com';

UPDATE usuario 
SET password = '$2a$10$CCvSwJAKfi2FM9cKyZ5ybeW9jU.NDPX/Ht7Vk5S2AtP5UngsdOtKK'
WHERE email = 'cliente@email.com';