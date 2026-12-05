-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 05, 2026 at 05:07 AM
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
CREATE DATABASE IF NOT EXISTS `embotelladora_calera` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `embotelladora_calera`;

-- --------------------------------------------------------

--
-- Table structure for table `bebida`
--

DROP TABLE IF EXISTS `bebida`;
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

--
-- Dumping data for table `bebida`
--

INSERT INTO `bebida` (`lote`, `nombre_bebida`, `cant_bebidas`, `ml_unidad`, `cant_sodio`, `cant_calorias`, `tipo`, `porcentaje_alcohol`, `sabor`, `fecha_vencimiento`, `id_distribuidora`) VALUES
(1, 'Mtn Dew', 22, 350, 55.00, 170.00, NULL, NULL, 'Baja Blast', '02/10/27', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `distribuidora`
--

DROP TABLE IF EXISTS `distribuidora`;
CREATE TABLE `distribuidora` (
  `run_distribuidora` int(8) NOT NULL,
  `dv_distribuidora` char(1) NOT NULL,
  `id_distribuidora` int(8) NOT NULL,
  `telefono_distribuidora` int(9) NOT NULL,
  `razon_social` varchar(60) NOT NULL,
  `correo_distribuidora` varchar(60) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `distribuidora`
--

INSERT INTO `distribuidora` (`run_distribuidora`, `dv_distribuidora`, `id_distribuidora`, `telefono_distribuidora`, `razon_social`, `correo_distribuidora`) VALUES
(76452891, '3', 1, 224819200, 'Distribuidora Los Andes Sur SpA', 'pedidos@losandessur.cl'),
(76891435, '4', 2, 322645180, 'Bebidas y Licores Valparaiso S.A.', 'ventas@licoresvalpo.cl'),
(78320813, 'K', 3, 512456790, 'Logistica Valle del Elqui SpA', '');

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
  MODIFY `lote` int(7) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `distribuidora`
--
ALTER TABLE `distribuidora`
  MODIFY `id_distribuidora` int(8) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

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
