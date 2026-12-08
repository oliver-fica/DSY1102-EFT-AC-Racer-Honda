DROP DATABASE IF EXISTS acracerhonda;
CREATE DATABASE acracerhonda CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE acracerhonda;

-- Catálogo de tipos de artículo
CREATE TABLE tipo_articulo (
                               id_tipo      INT          NOT NULL,
                               descripcion  VARCHAR(30)  NOT NULL,
                               CONSTRAINT pk_tipo_articulo PRIMARY KEY (id_tipo),
                               CONSTRAINT uq_tipo_articulo_descripcion UNIQUE (descripcion)
);

-- Catálogo de estados (id_estado indica el orden del flujo)
CREATE TABLE estado_articulo (
                                 id_estado    INT          NOT NULL,
                                 descripcion  VARCHAR(20)  NOT NULL,
                                 CONSTRAINT pk_estado_articulo PRIMARY KEY (id_estado),
                                 CONSTRAINT uq_estado_articulo_descripcion UNIQUE (descripcion)
);

-- Entidad relacionada: proveedor
CREATE TABLE proveedor (
                           id        INT          NOT NULL AUTO_INCREMENT,
                           rut       VARCHAR(12)  NOT NULL,
                           nombre    VARCHAR(80)  NOT NULL,
                           telefono  CHAR(9)      NOT NULL,
                           sucursal  VARCHAR(20)  NOT NULL,
                           CONSTRAINT pk_proveedor PRIMARY KEY (id),
                           CONSTRAINT uq_proveedor_rut UNIQUE (rut),
    CONSTRAINT ck_proveedor_sucursal CHECK (sucursal IN ('Santiago', 'Rancagua'))
);

-- Artículos.
CREATE TABLE articulo (
                          id                INT           NOT NULL AUTO_INCREMENT,
                          codigo            VARCHAR(8)    NOT NULL,
                          id_tipo           INT           NOT NULL,
                          id_estado         INT           NOT NULL DEFAULT 1,
                          id_proveedor      INT           NOT NULL,
                          nombre            VARCHAR(80)   NOT NULL,
                          modelo            VARCHAR(40)   NOT NULL,
                          anio_fabricacion  INT           NOT NULL,
                          condicion         VARCHAR(10)   NOT NULL,
                          precio_base       INT           NOT NULL,
                          cilindrada_motor  INT           NULL,
                          tipo_transmision  VARCHAR(15)   NULL,
                          posicion_eje      VARCHAR(15)   NULL,
                          peso_kg           DECIMAL(5,2)  NULL,
                          voltaje           VARCHAR(10)   NULL,
                          es_original       BOOLEAN       NULL,
                          CONSTRAINT pk_articulo PRIMARY KEY (id),
                          CONSTRAINT uq_articulo_codigo UNIQUE (codigo),
                          CONSTRAINT fk_articulo_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_articulo (id_tipo),
                          CONSTRAINT fk_articulo_estado FOREIGN KEY (id_estado) REFERENCES estado_articulo (id_estado),
                          CONSTRAINT fk_articulo_proveedor FOREIGN KEY (id_proveedor) REFERENCES proveedor (id),
    CONSTRAINT ck_articulo_anio CHECK (anio_fabricacion BETWEEN 1985 AND 2026),
    CONSTRAINT ck_articulo_condicion CHECK (condicion IN ('Nuevo', 'Importado')),
    CONSTRAINT ck_articulo_precio_base CHECK (precio_base > 0),
    CONSTRAINT ck_articulo_cilindrada CHECK (cilindrada_motor BETWEEN 1000 AND 3500),
    CONSTRAINT ck_articulo_transmision CHECK (tipo_transmision IN ('Mecánica', 'Automática', 'Ambas')),
    CONSTRAINT ck_articulo_eje CHECK (posicion_eje IN ('Delantero', 'Trasero', 'Ambos')),
    CONSTRAINT ck_articulo_peso CHECK (peso_kg > 0 AND peso_kg <= 80),
    CONSTRAINT ck_articulo_voltaje CHECK (voltaje IN ('12V', '24V', 'No aplica'))
);

-- Datos iniciales
INSERT INTO tipo_articulo (id_tipo, descripcion) VALUES (1, 'Repuesto Motor/Transmisión');
INSERT INTO tipo_articulo (id_tipo, descripcion) VALUES (2, 'Suspensión/Chasis');
INSERT INTO tipo_articulo (id_tipo, descripcion) VALUES (3, 'Accesorio/Iluminación');

INSERT INTO estado_articulo (id_estado, descripcion) VALUES (1, 'Ingresado');
INSERT INTO estado_articulo (id_estado, descripcion) VALUES (2, 'En revisión');
INSERT INTO estado_articulo (id_estado, descripcion) VALUES (3, 'Disponible');
INSERT INTO estado_articulo (id_estado, descripcion) VALUES (4, 'Agotado');