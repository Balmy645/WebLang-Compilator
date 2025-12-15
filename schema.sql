CREATE DATABASE IF NOT EXISTS empresa;
USE empresa;

CREATE TABLE materiaPrima (
  id SERIAL PRIMARY KEY,
  nombre VARCHAR(255),
  tipo VARCHAR(255),
  composicion VARCHAR(255),
  categoria VARCHAR(255)
);

CREATE TABLE empleados (
  id SERIAL PRIMARY KEY,
  nombre VARCHAR(255),
  tipo VARCHAR(255),
  composicion VARCHAR(255),
  categoria VARCHAR(255)
);

