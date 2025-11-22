-- SECUENCIAS PERSONALIZADAS
CREATE SEQUENCE IF NOT EXISTS categoria_seq START 1;
CREATE SEQUENCE IF NOT EXISTS proveedor_seq START 1;
CREATE SEQUENCE IF NOT EXISTS producto_seq START 1;
CREATE SEQUENCE IF NOT EXISTS usuario_seq START 1;

-- TABLA CATEGORIAS
CREATE TABLE IF NOT EXISTS categorias (
    id INT PRIMARY KEY DEFAULT nextval('categoria_seq'),
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT
);

-- TABLA PROVEEDORES
CREATE TABLE IF NOT EXISTS proveedores (
    id INT PRIMARY KEY DEFAULT nextval('proveedor_seq'),
    nombre VARCHAR(150) NOT NULL,
    contacto VARCHAR(150)
);

-- TABLA PRODUCTOS
CREATE TABLE IF NOT EXISTS productos (
    id INT PRIMARY KEY DEFAULT nextval('producto_seq'),
    nombre VARCHAR(150) NOT NULL,
    descripcion TEXT,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    categoria_id INT REFERENCES categorias(id),
    proveedor_id INT REFERENCES proveedores(id)
);

-- TABLA USUARIOS
CREATE TABLE IF NOT EXISTS usuarios (
    id INT PRIMARY KEY DEFAULT nextval('usuario_seq'),
    nombre VARCHAR(100) NOT NULL,
    usuario VARCHAR(100) UNIQUE NOT NULL,
    clave_encriptada VARCHAR(200) NOT NULL,
    rol VARCHAR(50) NOT NULL
);