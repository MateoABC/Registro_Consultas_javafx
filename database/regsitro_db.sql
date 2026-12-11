-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 10-12-2026 a las 23:58:36
-- Versión del servidor: 10.11.19-MariaDB
-- Versión de PHP: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `regsitro_db`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `consulta`
--

CREATE TABLE `consulta` (
  `id_profecional` int(11) NOT NULL,
  `id_paciente` int(11) NOT NULL,
  `fecha` date NOT NULL,
  `hora_ini` time NOT NULL,
  `hora_fina` time NOT NULL,
  `tipo_consulta` varchar(50) NOT NULL,
  `id_consulta` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `paciente`
--

CREATE TABLE `paciente` (
  `id_paciente` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `apellido` varchar(50) NOT NULL,
  `telefono_paciente` int(10) NOT NULL,
  `rut_paciente` varchar(10) NOT NULL,
  `edad` int(11) NOT NULL,
  `prevision` varchar(3) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `profecional`
--

CREATE TABLE `profecional` (
  `id_profecional` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `apellido` varchar(50) NOT NULL,
  `telefono_profecional` int(10) NOT NULL,
  `rut_profecional` varchar(10) NOT NULL,
  `edad` int(11) NOT NULL,
  `area_trabajo` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `profecional`
--

INSERT INTO `profecional` (`id_profecional`, `nombre`, `apellido`, `telefono_profecional`, `rut_profecional`, `edad`, `area_trabajo`) VALUES
(1, 'Camila', 'Valenzuela', 984512309, '16452890-3', 38, 'Medicina General'),
(2, 'Sebastián', 'Morales', 971239845, '15890342-1', 41, 'Medicina General'),
(3, 'Javier', 'Contreras', 965432189, '17234981-K', 35, 'Medicina General'),
(4, 'Valentina', 'Rojas', 992341567, '18345120-5', 31, 'Kinesiología'),
(5, 'Matías', 'Silva', 954328761, '17982341-2', 33, 'Kinesiología'),
(6, 'Fernanda', 'Castillo', 981234908, '19012456-8', 29, 'Kinesiología'),
(7, 'Diego', 'Araya', 976543210, '15234876-9', 43, 'Psicología'),
(8, 'Constanza', 'Muñoz', 963218745, '16987234-0', 37, 'Psicología'),
(9, 'Ignacio', 'Fuentes', 987651234, '18123987-4', 32, 'Psicología'),
(10, 'Sofía', 'Espinoza', 951238764, '16123459-7', 39, 'Odontología'),
(11, 'Cristóbal', 'Vargas', 998762341, '17543890-1', 34, 'Odontología'),
(12, 'Paula', 'Navarro', 974321985, '18654321-6', 30, 'Odontología'),
(13, 'Antonia', 'Sepúlveda', 961239874, '18901234-3', 29, 'Nutrición'),
(14, 'Nicolás', 'Tapia', 983456129, '17432109-8', 35, 'Nutrición'),
(15, 'Gabriela', 'Pizarro', 958761234, '19234567-K', 28, 'Nutrición');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `consulta`
--
ALTER TABLE `consulta`
  ADD PRIMARY KEY (`id_consulta`),
  ADD KEY `fx_profecional_consulta` (`id_profecional`),
  ADD KEY `fk_paciente_consulta` (`id_paciente`);

--
-- Indices de la tabla `paciente`
--
ALTER TABLE `paciente`
  ADD PRIMARY KEY (`id_paciente`);

--
-- Indices de la tabla `profecional`
--
ALTER TABLE `profecional`
  ADD PRIMARY KEY (`id_profecional`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `consulta`
--
ALTER TABLE `consulta`
  MODIFY `id_consulta` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `paciente`
--
ALTER TABLE `paciente`
  MODIFY `id_paciente` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `profecional`
--
ALTER TABLE `profecional`
  MODIFY `id_profecional` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `consulta`
--
ALTER TABLE `consulta`
  ADD CONSTRAINT `fk_consulta_paciente` FOREIGN KEY (`id_paciente`) REFERENCES `paciente` (`id_paciente`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_consulta_profecional` FOREIGN KEY (`id_profecional`) REFERENCES `profecional` (`id_profecional`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
