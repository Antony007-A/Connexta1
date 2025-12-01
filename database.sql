-- database.sql: create database and sample tables
CREATE DATABASE IF NOT EXISTS connexta_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE connexta_db;

-- Investors
CREATE TABLE IF NOT EXISTS investor (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  email VARCHAR(255) UNIQUE,
  cpf VARCHAR(32),
  password VARCHAR(255),
  birth_date DATE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Companies
CREATE TABLE IF NOT EXISTS company (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  email VARCHAR(255) UNIQUE,
  cnpj VARCHAR(32),
  password VARCHAR(255),
  responsible_name VARCHAR(255),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
