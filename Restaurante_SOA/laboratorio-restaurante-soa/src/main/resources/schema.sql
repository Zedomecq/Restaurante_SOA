CREATE DATABASE IF NOT EXISTS restaurante_soap;
USE restaurante_soap;

CREATE TABLE IF NOT EXISTS prato (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    preco DECIMAL(10,2) NOT NULL,
    disponivel BOOLEAN DEFAULT TRUE
);