CREATE TABLE usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL
);

CREATE TABLE categoria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE producto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio INT NOT NULL,
    imagen VARCHAR(255),
    categoria_id INT NOT NULL,
    FOREIGN KEY (categoria_id) REFERENCES categoria(id)
);

CREATE TABLE boleta (
    id INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
    total INT NOT NULL,
    usuario_id INT NOT NULL,
    FOREIGN KEY (usuario_id) REFERENCES usuario(id)
);

CREATE TABLE detalle_boleta (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cantidad INT NOT NULL,
    precio_unitario INT NOT NULL,
    boleta_id INT NOT NULL,
    producto_id INT NOT NULL,
    FOREIGN KEY (boleta_id) REFERENCES boleta(id),
    FOREIGN KEY (producto_id) REFERENCES producto(id)
);

INSERT INTO categoria (nombre) VALUES ('Vandal'), ('Phantom'), ('Operator'), ('Packs');
INSERT INTO producto (nombre, precio, imagen, categoria_id) VALUES
('Vandal Reaver', 1500, 'https://wiki.playvalorant.com/en-us/images/Reaver_Vandal.png?85da5', 1),
('Vandal Prime', 1500, 'https://wiki.playvalorant.com/en-us/images/Prime_Vandal.png?ef041', 1);