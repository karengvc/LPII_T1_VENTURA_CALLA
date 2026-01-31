CREATE DATABASE BD1_VENTURA;
USE BD1_VENTURA;

CREATE TABLE category (
    id_cat INT AUTO_INCREMENT PRIMARY KEY,
    descripcion VARCHAR(50) NOT NULL,
    frecuencia_compra VARCHAR(20) NOT NULL
);

INSERT INTO category (descripcion, frecuencia_compra) VALUES
('Limpieza','Diario'),
('Tecnología','Semanal'),
('Alimentos','Interdiario');

CREATE TABLE product (
    id_prod INT AUTO_INCREMENT PRIMARY KEY,
    nom_prod VARCHAR(50) NOT NULL,
    id_cat INT,
    stock_actual INT,
    FOREIGN KEY (id_cat) REFERENCES category(id_cat)
);

INSERT INTO product (nom_prod, id_cat, stock_actual) VALUES
('Laptop',2,10),
('Detergente',1,50),
('Arroz',3,100);

CREATE TABLE inventory (
    id_inv INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATE,
    id_prod INT,
    costo_ingreso DECIMAL(10,2),
    motivo_ingreso VARCHAR(100),
    estado INT,
    FOREIGN KEY (id_prod) REFERENCES product(id_prod)
);
