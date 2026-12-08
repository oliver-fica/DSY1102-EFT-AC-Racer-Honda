CREATE DATABASE IF NOT EXISTS ac_racer_honda CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ac_racer_honda;

CREATE TABLE proveedor (
                           rut VARCHAR(12) PRIMARY KEY,
                           nombre VARCHAR(100) NOT NULL,
                           telefono CHAR(9) NOT NULL,
                           sucursal VARCHAR(20) NOT NULL
);

CREATE TABLE articulo_honda (
                                id INT AUTO_INCREMENT PRIMARY KEY,
                                codigo VARCHAR(8) NOT NULL UNIQUE,
                                nombre VARCHAR(100) NOT NULL,
                                modelo VARCHAR(50) NOT NULL,
                                anio_fabricacion INT NOT NULL,
                                condicion VARCHAR(20) NOT NULL,
                                precio_base INT NOT NULL,
                                estado VARCHAR(20) NOT NULL,
                                tipo_articulo VARCHAR(30) NOT NULL,
                                rut_proveedor VARCHAR(12) NOT NULL,
                                CONSTRAINT fk_articulo_proveedor FOREIGN KEY (rut_proveedor) REFERENCES proveedor(rut)
);

CREATE TABLE repuesto_motor (
                                id_articulo INT PRIMARY KEY,
                                cilindrada INT NOT NULL,
                                tipo_transmision VARCHAR(20) NOT NULL,
                                CONSTRAINT fk_motor_articulo FOREIGN KEY (id_articulo) REFERENCES articulo_honda(id) ON DELETE CASCADE
);

CREATE TABLE suspension_chasis (
                                   id_articulo INT PRIMARY KEY,
                                   posicion_eje VARCHAR(20) NOT NULL,
                                   peso_kg DECIMAL(5,2) NOT NULL,
                                   CONSTRAINT fk_suspension_articulo FOREIGN KEY (id_articulo) REFERENCES articulo_honda(id) ON DELETE CASCADE
);

CREATE TABLE accesorio_iluminacion (
                                       id_articulo INT PRIMARY KEY,
                                       voltaje VARCHAR(20) NOT NULL,
                                       es_original BOOLEAN NOT NULL,
                                       CONSTRAINT fk_accesorio_articulo FOREIGN KEY (id_articulo) REFERENCES articulo_honda(id) ON DELETE CASCADE
);

INSERT INTO proveedor (rut, nombre, telefono, sucursal) VALUES
                                                            ('76123456-7', 'Honda Parts Japón Ltda.', '987654321', 'Santiago'),
                                                            ('77987654-3', 'Importadora Racer Sur', '912345678', 'Rancagua');