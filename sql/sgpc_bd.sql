-- Script de base de datos del SGPC (MySQL) - Módulo de gestión de usuarios
CREATE DATABASE IF NOT EXISTS sgpc_bd CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE sgpc_bd;

CREATE TABLE IF NOT EXISTS usuario (
    id_usuario   INT AUTO_INCREMENT PRIMARY KEY,
    documento    VARCHAR(20)  NOT NULL UNIQUE,
    nombres      VARCHAR(80)  NOT NULL,
    apellidos    VARCHAR(80)  NOT NULL,
    correo       VARCHAR(120) NOT NULL UNIQUE,
    telefono     VARCHAR(20),
    contrasena   VARCHAR(64)  NOT NULL,              -- hash SHA-256
    rol          ENUM('ENFERMERO','PACIENTE') NOT NULL,
    estado       TINYINT(1)   NOT NULL DEFAULT 1
);
