CREATE DATABASE IF NOT EXISTS tiendaDB;
USE tiendaDB;

CREATE TABLE productos (
  id SERIAL PRIMARY KEY,
  id VARCHAR(255),
  nombre VARCHAR(255),
  precio VARCHAR(255),
  existencia VARCHAR(255)
);

CREATE TABLE clientes (
  id SERIAL PRIMARY KEY,
  id VARCHAR(255),
  nombre VARCHAR(255),
  correo VARCHAR(255),
  telefono VARCHAR(255)
);

CREATE TABLE ventas (
  id SERIAL PRIMARY KEY,
  id VARCHAR(255),
  fecha VARCHAR(255),
  total VARCHAR(255)
);

