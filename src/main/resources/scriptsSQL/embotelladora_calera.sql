-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 04, 2026 at 09:55 PM
-- Server version: 10.11.16-MariaDB
-- PHP Version: 8.5.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `embotelladora_calera`
--

-- --------------------------------------------------------

--
-- Table structure for table `bebida`
--

CREATE TABLE `bebida` (
  `lote` int(7) NOT NULL,
  `nombre_bebida` varchar(60) NOT NULL,
  `cant_bebidas` int(3) NOT NULL,
  `ml_unidad` int(4) NOT NULL,
  `cant_sodio` decimal(6,2) NOT NULL,
  `cant_calorias` decimal(6,2) NOT NULL,
  `tipo` varchar(30) DEFAULT NULL,
  `porcentaje_alcohol` decimal(4,1) DEFAULT NULL,
  `sabor` varchar(30) DEFAULT NULL,
  `fecha_vencimiento` varchar(15) DEFAULT NULL,
  `id_distribuidora` int(8) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `distribuidora`
--

CREATE TABLE `distribuidora` (
  `run_distribuidora` int(8) NOT NULL,
  `dv_distribuidora` char(1) NOT NULL,
  `id_distribuidora` int(8) NOT NULL,
  `telefono_distribuidora` int(9) NOT NULL,
  `razon_social` varchar(60) NOT NULL,
  `correo_distribuidora` varchar(60) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `bebida`
--
ALTER TABLE `bebida`
  ADD PRIMARY KEY (`lote`),
  ADD KEY `id_distribuidora` (`id_distribuidora`);

--
-- Indexes for table `distribuidora`
--
ALTER TABLE `distribuidora`
  ADD PRIMARY KEY (`id_distribuidora`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `bebida`
--
ALTER TABLE `bebida`
  MODIFY `lote` int(7) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `distribuidora`
--
ALTER TABLE `distribuidora`
  MODIFY `id_distribuidora` int(8) NOT NULL AUTO_INCREMENT;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `bebida`
--
ALTER TABLE `bebida`
  ADD CONSTRAINT `fk_bebida_distribuidora` FOREIGN KEY (`id_distribuidora`) REFERENCES `distribuidora` (`id_distribuidora`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
