-- Creamos la base de datos y la seleccionamos.
CREATE DATABASE tienda;
USE tienda;

-- Guardamos los usuarios de la tienda.
CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255),
    email VARCHAR(255)
);

-- Guardamos los libros disponibles.
-- cantidad representa el stock.
CREATE TABLE libros (
    isbn VARCHAR(255) PRIMARY KEY,
    titulo VARCHAR(255),
    autor VARCHAR(255),
    cantidad INT,
    precio DOUBLE
);

-- Cada pedido pertenece a un usuario.
CREATE TABLE pedidos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    fecha DATETIME(6),

    FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);

-- Cada línea indica qué libro se compra y cuántas unidades.
-- pvp guarda el precio del libro en el momento de la compra.
CREATE TABLE lineas_pedido (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    pedido_id BIGINT NOT NULL,
    libro_isbn VARCHAR(255) NOT NULL,
    cantidad INT,
    pvp DOUBLE,

    FOREIGN KEY (pedido_id) REFERENCES pedidos(id),
    FOREIGN KEY (libro_isbn) REFERENCES libros(isbn)
);

-- Añadimos usuarios.
-- No indicamos el id porque se genera automáticamente.
INSERT INTO usuarios (nombre, email)
VALUES ('Ana', 'ana@example.com');

INSERT INTO usuarios (nombre, email)
VALUES ('Luis', 'luis@example.com');

-- Añadimos libros.
INSERT INTO libros (isbn, titulo, autor, cantidad, precio)
VALUES ('9780000000001', 'Introducción a Java', 'Ana García', 20, 24.90);

INSERT INTO libros (isbn, titulo, autor, cantidad, precio)
VALUES ('9780000000002', 'Bases de datos', 'Luis Martín', 15, 29.50);

INSERT INTO libros (isbn, titulo, autor, cantidad, precio)
VALUES ('9780000000003', 'Aprendiendo Hibernate', 'Marta López', 10, 34.00);

-- Consultamos los datos.
SELECT * FROM usuarios;
SELECT * FROM libros;
