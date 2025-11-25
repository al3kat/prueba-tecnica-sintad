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

INSERT INTO categorias (nombre, descripcion) VALUES
('Ropa de Verano', 'Prendas ligeras para clima caluroso'),
('Ropa de Invierno', 'Prendas abrigadoras para clima frío'),
('Calzado Deportivo', 'Zapatillas y calzado para actividad física'),
('Accesorios', 'Accesorios de moda para complementar atuendos'),
('Electrónica', 'Dispositivos y accesorios electrónicos'),
('Hogar y Cocina', 'Productos para el hogar y utensilios de cocina'),
('Belleza y Cuidado Personal', 'Artículos de cuidado del cuerpo'),
('Deportes', 'Equipos y productos deportivos'),
('Juguetes', 'Juguetes para niños de todas las edades'),
('Oficina', 'Artículos para uso en oficina y estudio');

INSERT INTO proveedores (nombre, contacto) VALUES
('FashionMix', 'contacto@fashionmix.com'),
('WinterWear Co', 'ventas@winterwear.com'),
('RunPro Shoes', 'info@runpro.com'),
('StyleAcces', 'support@styleacces.com'),
('TechWorld', 'contact@techworld.com'),
('HomePlus', 'ventas@homeplus.com'),
('BeautyLine', 'contact@beautyline.com'),
('SportMax', 'soporte@sportmax.com'),
('KidsFun', 'ventas@kidsfun.com'),
('OfficeSupply', 'info@officesupply.com');

INSERT INTO productos (nombre, descripcion, precio, stock, categoria_id, proveedor_id) VALUES
('Polo Ligero', 'Polo de algodón fresco para verano', 29.90, 50, 1, 1),
('Short Deportivo', 'Short para calor intenso', 39.90, 70, 1, 1),

('Casaca Térmica', 'Casaca para invierno con forro polar', 149.90, 30, 2, 2),
('Chompa de Lana', 'Chompa gruesa abrigadora', 99.90, 25, 2, 2),

('Zapatillas Running Pro', 'Zapatillas ligeras para correr', 199.90, 40, 3, 3),
('Zapatillas Training Fit', 'Zapatillas multideporte resistentes', 179.90, 60, 3, 3),

('Gorra Casual', 'Gorra de algodón ajustable', 25.90, 80, 4, 4),
('Lentes de Sol', 'Lentes UV400 estilo moderno', 49.90, 45, 4, 4),

('Audífonos Bluetooth', 'Audífonos inalámbricos con micrófono', 89.90, 100, 5, 5),
('Mouse Gamer RGB', 'Mouse ergonómico con luces RGB', 129.90, 30, 5, 5),

('Juego de Sartenes', 'Sartenes antiadherentes 3 piezas', 149.90, 25, 6, 6),
('Tostadora Compacta', 'Tostadora eléctrica de dos ranuras', 89.90, 40, 6, 6),

('Crema Hidratante', 'Crema para hidratación profunda', 45.90, 70, 7, 7),
('Shampoo Nutritivo', 'Shampoo para cabello reseco', 29.90, 50, 7, 7),

('Balón de Fútbol', 'Balón oficial tamaño 5', 59.90, 65, 8, 8),
('Guantes Deportivos', 'Guantes con agarre para entrenamiento', 39.90, 55, 8, 8),

('Rompecabezas 500 Piezas', 'Rompecabezas educativo para niños', 35.90, 80, 9, 9),
('Muñeca Interactiva', 'Muñeca con movimientos y sonidos', 89.90, 40, 9, 9),

('Cuaderno A4', 'Cuaderno A4 de 100 hojas', 12.90, 120, 10, 10),
('Set de Lapiceros', 'Lapiceros de tinta gel, 6 colores', 14.90, 100, 10, 10);
