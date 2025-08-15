CREATE DATABASE IF NOT EXISTS proveedoresdb CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE proveedoresdb;

CREATE TABLE IF NOT EXISTS proveedores (
                                           id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                           ruc VARCHAR(13) NOT NULL UNIQUE,
    razonSocial VARCHAR(120) NOT NULL,
    email VARCHAR(120) NOT NULL,
    direccion VARCHAR(200) NOT NULL
    );
