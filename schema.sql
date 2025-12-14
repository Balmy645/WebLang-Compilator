CREATE DATABASE IF NOT EXISTS tiendaDB;
USE tiendaDB;

CREATE TABLE productos (
  id SERIAL PRIMARY KEY,
  nombre VARCHAR(255),
  precio VARCHAR(255),
  stock VARCHAR(255)
);

CREATE TABLE clientes (
  id SERIAL PRIMARY KEY,
  nombre VARCHAR(255),
  email VARCHAR(255),
  telefono VARCHAR(255)
);

CREATE TABLE ventas (
  id SERIAL PRIMARY KEY,
  producto_id VARCHAR(255),
  cliente_id VARCHAR(255),
  total VARCHAR(255)
);

