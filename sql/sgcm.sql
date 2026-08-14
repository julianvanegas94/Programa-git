CREATE DATABASE IF NOT EXISTS sgcm CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE sgcm;

CREATE TABLE IF NOT EXISTS usuarios (
 id INT AUTO_INCREMENT PRIMARY KEY,
 nombre VARCHAR(100) NOT NULL,
 correo VARCHAR(150) NOT NULL UNIQUE,
 password VARCHAR(255) NOT NULL,
 rol VARCHAR(30) NOT NULL DEFAULT 'PACIENTE'
);

CREATE TABLE IF NOT EXISTS pacientes (
 id INT AUTO_INCREMENT PRIMARY KEY,
 usuario_id INT NOT NULL UNIQUE,
 documento VARCHAR(30) NOT NULL UNIQUE,
 telefono VARCHAR(30),
 CONSTRAINT fk_paciente_usuario FOREIGN KEY(usuario_id) REFERENCES usuarios(id)
);

CREATE TABLE IF NOT EXISTS citas (
 id INT AUTO_INCREMENT PRIMARY KEY,
 paciente_id INT NOT NULL,
 especialidad VARCHAR(100) NOT NULL,
 fecha DATE NOT NULL,
 hora TIME NOT NULL,
 estado VARCHAR(30) NOT NULL DEFAULT 'AGENDADA',
 CONSTRAINT fk_cita_paciente FOREIGN KEY(paciente_id) REFERENCES pacientes(id)
);

CREATE TABLE IF NOT EXISTS disponibilidad (
 id INT AUTO_INCREMENT PRIMARY KEY,
 medico_id INT NOT NULL,
 fecha DATE NOT NULL,
 hora_inicio TIME NOT NULL,
 hora_fin TIME NOT NULL
);

CREATE INDEX idx_citas_fecha_hora ON citas(fecha,hora);
CREATE INDEX idx_citas_paciente ON citas(paciente_id);

-- Usuario de prueba:
-- correo: admin@sgcm.local
-- contraseña: 123456
INSERT INTO usuarios(nombre,correo,password,rol)
SELECT 'Administrador SGCM','admin@sgcm.local','123456','ADMIN'
WHERE NOT EXISTS (SELECT 1 FROM usuarios WHERE correo='admin@sgcm.local');
