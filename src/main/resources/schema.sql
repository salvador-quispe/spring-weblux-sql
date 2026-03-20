CREATE TABLE IF NOT EXISTS telefonos (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    marca VARCHAR(100) NOT NULL,
    modelo VARCHAR(100) NOT NULL,
    almacenamiento_gb INT,
    ram_gb INT,
    color VARCHAR(50),
    precio NUMERIC(10, 2),
    stock INT,
    pantalla_pulgadas NUMERIC(4, 2),
    camara_mp INT,
    bateria_mah INT,
    sistema_operativo VARCHAR(100),
    es_5g BOOLEAN DEFAULT FALSE,
    activo BOOLEAN DEFAULT TRUE,
    fecha_lanzamiento TIMESTAMP,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_telefonos_marca ON telefonos(marca);
CREATE INDEX IF NOT EXISTS idx_telefonos_sistema ON telefonos(sistema_operativo);
CREATE INDEX IF NOT EXISTS idx_telefonos_activo ON telefonos(activo);
CREATE INDEX IF NOT EXISTS idx_telefonos_5g ON telefonos(es_5g);
