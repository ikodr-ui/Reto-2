-- =============================================================
-- 01-esquema.sql · Creación de las tablas
-- Proyecto: RETO · <Nombre de la organización>
-- SGBD: <MySQL 8 / MariaDB 10>
-- Ejecución: mysql -u root -p <nombre_bd> < bbdd/sql/01-esquema.sql
-- =============================================================
-- LAB 03: sustituid este contenido por vuestro esquema real
-- (o exportadlo con: mysqldump -u root -p --no-data <nombre_bd>).
-- El ejemplo está comentado para que no cree tablas por error.

CREATE DATABASE IF NOT EXISTS GrupoUranzu;

USE GrupoUranzu;

CREATE TABLE IF NOT EXISTS Cliente (
    idCliente INT PRIMARY KEY,
    Nombre VARCHAR (50),
    Apellido VARCHAR (50),
    Telefono VARCHAR (20),
    Direccion VARCHAR (100),
    DNI VARCHAR (9),
    NIF VARCHAR (9)
);


CREATE TABLE IF NOT EXISTS Viajes (
    CodViaje INT PRIMARY KEY,
    FechaHora DATETIME,
    Distancia DECIMAL (10,2),
    Origen VARCHAR (50),
    Destino VARCHAR (50),
    Duracion VARCHAR (20)
);

CREATE TABLE IF NOT EXISTS Camionero (
    DNI VARCHAR (20) PRIMARY KEY,
    NumLicencia VARCHAR (50),
    Nombre VARCHAR (50),
    Apellido VARCHAR (50)
);

CREATE TABLE IF NOT EXISTS Camion (
    Matricula VARCHAR (20) PRIMARY KEY,
    Modelo VARCHAR (50),
    Marca VARCHAR (50),
    CapacidadCarga DECIMAL (10,2),
    CodViaje INT,
    FOREIGN KEY (CodViaje) REFERENCES Viajes(CodViaje)
);

CREATE TABLE IF NOT EXISTS Paquete (
    CodPaquete INT PRIMARY KEY,
    Valor DECIMAL (10,2),
    Tipo VARCHAR (50),
    Volumen DECIMAL (10,2),
    Peso DECIMAL (10,2),
    Matricula VARCHAR (20),
    idCliente INT,
    idClienteCli INT,
    FOREIGN KEY (Matricula) REFERENCES Camion(Matricula),
    FOREIGN KEY (idCliente) REFERENCES Cliente(idCliente),
    FOREIGN KEY (idClienteCli) REFERENCES Cliente(idCliente)
);


CREATE TABLE IF NOT EXISTS Conducir (
    DNI VARCHAR (20),
    Matricula VARCHAR (20),
    PRIMARY KEY (DNI, Matricula),
    FOREIGN KEY (DNI) REFERENCES Camionero(DNI),
    FOREIGN KEY (Matricula) REFERENCES Camion(Matricula)
);

