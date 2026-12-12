CREATE DATABASE IF NOT EXISTS qa_automation;
USE qa_automation;

CREATE TABLE IF NOT EXISTS usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(100),
    password VARCHAR(100),
    correo VARCHAR(150),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS productos (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    descripcion VARCHAR(300),
    precio DECIMAL(10,2),
    imagen VARCHAR(255),
    stock INT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS compra (
    id_compra INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT,
    fecha_compra DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
);

CREATE TABLE IF NOT EXISTS detalle_compra (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY,
    id_compra INT,
    id_producto INT,
    cantidad INT,
    FOREIGN KEY (id_compra) REFERENCES compra(id_compra),
    FOREIGN KEY (id_producto) REFERENCES productos(id_producto)
);

INSERT INTO usuarios (usuario, password, correo) VALUES ('rodrigo', '12345', 'rodrigo@test.com');

INSERT INTO productos (id_producto, nombre, descripcion, precio, imagen, stock) VALUES
(1, 'Notebook Lenovo', 'Intel i7 16GB SSD 512GB', 799990, 'img/notebook1.jpg', 20),
(2, 'Tablet Samsung', 'Pantalla 10 pulgadas 128GB', 249990, 'img/tablet1.jpg', 20),
(3, 'iPad Apple', '256GB WiFi', 599990, 'img/ipad1.jpg', 20),
(7, 'Notebook HP', 'Ryzen 7 | 16GB RAM', 699990, 'img/noteboohp1.jpg', 20);