-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 01-12-2026 a las 04:50:55
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `bdclinicaint`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cama`
--

CREATE TABLE `cama` (
  `codigoCama` int(11) NOT NULL,
  `categoria` varchar(40) DEFAULT NULL,
  `numeroCama` varchar(30) DEFAULT NULL,
  `precioDia` decimal(8,2) DEFAULT NULL,
  `estado` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Volcado de datos para la tabla `cama`
--

INSERT INTO `cama` (`codigoCama`, `categoria`, `numeroCama`, `precioDia`, `estado`) VALUES
(1, 'Articulada', '1', 30.00, 'Disponible'),
(2, 'Articulada', '2', 14.00, 'Disponible'),
(3, 'Ortopédica', '3', 30.00, 'Disponible'),
(4, 'Ortopédica', '4', 30.00, 'Disponible'),
(5, 'Ortopédica', '5', 20.00, 'Disponible'),
(6, 'Traumatológica', '6', 30.00, 'Disponible'),
(7, 'Traumatológica', '7', 25.00, 'Disponible'),
(8, 'Articulada', '8', 30.00, 'Disponible'),
(9, 'Articulada', '9', 30.00, 'Disponible');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `consulta`
--

CREATE TABLE `consulta` (
  `codigoConsulta` int(11) NOT NULL,
  `codigoPaciente` int(11) DEFAULT NULL,
  `codigoMedico` int(11) DEFAULT NULL,
  `fechaRegistro` date DEFAULT NULL,
  `fechaAtencion` date DEFAULT NULL,
  `horaAtencion` time DEFAULT NULL,
  `totalPagar` decimal(8,2) DEFAULT NULL,
  `estadoConsulta` varchar(50) DEFAULT NULL,
  `observacion` varchar(600) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Volcado de datos para la tabla `consulta`
--

INSERT INTO `consulta` (`codigoConsulta`, `codigoPaciente`, `codigoMedico`, `fechaRegistro`, `fechaAtencion`, `horaAtencion`, `totalPagar`, `estadoConsulta`, `observacion`) VALUES
(1, 6, 8, '2026-10-13', '2026-10-13', '00:40:00', 25.00, 'Atendido', 'dolor de corazón'),
(2, 3, 9, '2026-10-14', '2026-10-14', '10:31:00', 30.00, 'Atendido', 'cuidarse del sol por tema de manchas oscuras notorias'),
(3, 6, 2, '2026-10-14', '2026-10-14', '12:43:00', 45.00, 'Atendido', 'se encuentra en un cuadro de resfriado'),
(4, 1, 7, '2026-10-14', '2026-10-14', '15:20:00', 25.00, 'No Atendido', NULL),
(5, 6, 6, '2026-10-14', '2026-10-14', '15:34:00', 86.00, 'Atendido', 'dolor de pie izquierdo'),
(6, 5, 5, '2026-10-14', '2026-10-14', '17:15:00', 86.00, 'No Atendido', NULL);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `especialidad`
--

CREATE TABLE `especialidad` (
  `codigoEspecialidad` int(11) NOT NULL,
  `nombre` varchar(70) DEFAULT NULL,
  `precio` decimal(8,2) DEFAULT NULL,
  `eliminado` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Volcado de datos para la tabla `especialidad`
--

INSERT INTO `especialidad` (`codigoEspecialidad`, `nombre`, `precio`, `eliminado`) VALUES
(1, 'Cardiologia', 30.00, 0),
(2, 'Medicina General', 45.00, 0),
(3, 'Traumatologia', 86.00, 0),
(4, 'Endocrinología', 25.00, 0),
(5, 'Dermatología', 30.00, 0),
(6, 'Gastroenterología', 25.00, 0);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `internamiento`
--

CREATE TABLE `internamiento` (
  `codigoInternamiento` int(11) NOT NULL,
  `codigoPaciente` int(11) DEFAULT NULL,
  `codigoMedico` int(11) DEFAULT NULL,
  `codigoCama` int(11) DEFAULT NULL,
  `fechaIngreso` date DEFAULT NULL,
  `horaIngreso` time DEFAULT NULL,
  `fechaSalida` date DEFAULT NULL,
  `horaSalida` time DEFAULT NULL,
  `totalPagar` decimal(8,2) DEFAULT NULL,
  `estado` varchar(20) DEFAULT NULL,
  `observacion` varchar(400) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Volcado de datos para la tabla `internamiento`
--

INSERT INTO `internamiento` (`codigoInternamiento`, `codigoPaciente`, `codigoMedico`, `codigoCama`, `fechaIngreso`, `horaIngreso`, `fechaSalida`, `horaSalida`, `totalPagar`, `estado`, `observacion`) VALUES
(1, 1, 1, 5, '2026-10-13', '00:35:00', '2026-10-13', '00:40:00', 20.00, 'Salida', 'ninguna');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `medicina`
--

CREATE TABLE `medicina` (
  `codigoMedicina` int(11) NOT NULL,
  `laboratorio` varchar(100) DEFAULT NULL,
  `nombre` varchar(100) DEFAULT NULL,
  `eliminado` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Volcado de datos para la tabla `medicina`
--

INSERT INTO `medicina` (`codigoMedicina`, `laboratorio`, `nombre`, `eliminado`) VALUES
(1, 'Medicsur', 'Analgésico', 0),
(2, 'Laboratorios roemmers', 'Anestésico', 0),
(3, 'Medicsur', 'Antibiótico', 0),
(4, 'Medicsur', 'Artesunato', 0),
(5, 'Medicsur', 'Aztreonam de reserva', 0),
(6, 'MultiLab', 'Budesonida', 0),
(7, 'Medicsur', 'Cefalosporinas - 4ª generación', 0);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `medico`
--

CREATE TABLE `medico` (
  `codigoMedico` int(11) NOT NULL,
  `codigoEspecialidad` int(11) DEFAULT NULL,
  `nombres` varchar(100) DEFAULT NULL,
  `apellidos` varchar(100) DEFAULT NULL,
  `telefono` char(9) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL,
  `fechaIngreso` date DEFAULT NULL,
  `eliminado` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Volcado de datos para la tabla `medico`
--

INSERT INTO `medico` (`codigoMedico`, `codigoEspecialidad`, `nombres`, `apellidos`, `telefono`, `correo`, `fechaIngreso`, `eliminado`) VALUES
(1, 1, 'Manuel', 'Campos Gutierrez', '954236523', 'juan.campos@gmail.com', '2011-12-01', 0),
(2, 2, 'Carla', 'Alarcon Jimenez', '987563215', 'carla.alarcon@gmail.com', '2016-10-16', 0),
(3, 2, 'Jimena', 'Barraza Fernandez', '965412365', 'jimena.barraza@gmail.com', '2018-12-01', 0),
(4, 2, 'Fernando', 'Alpino Contreras', '965412365', 'fernando.alpino@gmail.com', '2020-01-13', 0),
(5, 3, 'Laura', 'Guzman Sotomayor', '962000125', 'laura.guzman@gmail.com', '2021-07-03', 0),
(6, 3, 'Jorge', 'Fernandez Zulman', '969698542', 'jorge.fernandez@gmail.com', '2022-05-11', 0),
(7, 4, 'Calixto', 'Fernandez Dulan', '965423666', 'calixto.fernandez@gmail.com', '2018-02-19', 0),
(8, 4, 'Alan', 'Leon Larico', '987568999', 'alan.leon@gmail.com', '2016-06-12', 0),
(9, 5, 'Sergio', 'Bazo Cerron', '954125252', 'sergio.bazo@gmail.com', '2014-08-24', 0);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `paciente`
--

CREATE TABLE `paciente` (
  `codigoPaciente` int(11) NOT NULL,
  `nombres` varchar(100) DEFAULT NULL,
  `apellidos` varchar(100) DEFAULT NULL,
  `telefono` char(9) DEFAULT NULL,
  `tipoDocumento` varchar(50) DEFAULT NULL,
  `documentoIdentidad` varchar(20) DEFAULT NULL,
  `eliminado` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Volcado de datos para la tabla `paciente`
--

INSERT INTO `paciente` (`codigoPaciente`, `nombres`, `apellidos`, `telefono`, `tipoDocumento`, `documentoIdentidad`, `eliminado`) VALUES
(1, 'Maria', 'Fernandez Aguilar', '2545632', 'DNI', '12352323', 0),
(2, 'Mateo', 'Mendoza Morales', '987565425', 'DNI', '01256325', 0),
(3, 'Claudia', 'Aguilar Zulmaran', '985423336', 'DNI', '12456985', 0),
(4, 'Giovani', 'Gonzales Aguilar', '999856541', 'DNI', '45236589', 0),
(5, 'Arturo', 'Cervantes Llamoca', '980284935', 'DNI', '83021275', 0),
(6, 'Humberto', 'Navarro Martinez', '987565426', 'DNI', '55563254', 0),
(7, 'Arturo', 'Cervantes Llamoca', '980284935', 'DNI', '73021275', 0);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `receta`
--

CREATE TABLE `receta` (
  `codigoReceta` int(11) NOT NULL,
  `codigoConsulta` int(11) DEFAULT NULL,
  `codigoMedicina` int(11) DEFAULT NULL,
  `cantidad` int(11) DEFAULT NULL,
  `comentario` varchar(120) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Volcado de datos para la tabla `receta`
--

INSERT INTO `receta` (`codigoReceta`, `codigoConsulta`, `codigoMedicina`, `cantidad`, `comentario`) VALUES
(1, 2, 3, 1, 'bloqueador 90'),
(2, 3, 3, 1, 'penicilina 500mg'),
(3, 5, 1, 1, 'ibuprofeno');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `cama`
--
ALTER TABLE `cama`
  ADD PRIMARY KEY (`codigoCama`);

--
-- Indices de la tabla `consulta`
--
ALTER TABLE `consulta`
  ADD PRIMARY KEY (`codigoConsulta`),
  ADD KEY `codigoMedico` (`codigoMedico`),
  ADD KEY `codigoPaciente` (`codigoPaciente`);

--
-- Indices de la tabla `especialidad`
--
ALTER TABLE `especialidad`
  ADD PRIMARY KEY (`codigoEspecialidad`);

--
-- Indices de la tabla `internamiento`
--
ALTER TABLE `internamiento`
  ADD PRIMARY KEY (`codigoInternamiento`),
  ADD KEY `codigoPaciente` (`codigoPaciente`),
  ADD KEY `codigoCama` (`codigoCama`),
  ADD KEY `codigoMedico` (`codigoMedico`);

--
-- Indices de la tabla `medicina`
--
ALTER TABLE `medicina`
  ADD PRIMARY KEY (`codigoMedicina`);

--
-- Indices de la tabla `medico`
--
ALTER TABLE `medico`
  ADD PRIMARY KEY (`codigoMedico`),
  ADD KEY `codigoEspecialidad` (`codigoEspecialidad`);

--
-- Indices de la tabla `paciente`
--
ALTER TABLE `paciente`
  ADD PRIMARY KEY (`codigoPaciente`);

--
-- Indices de la tabla `receta`
--
ALTER TABLE `receta`
  ADD PRIMARY KEY (`codigoReceta`),
  ADD KEY `codigoConsulta` (`codigoConsulta`),
  ADD KEY `codigoMedicina` (`codigoMedicina`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `cama`
--
ALTER TABLE `cama`
  MODIFY `codigoCama` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT de la tabla `consulta`
--
ALTER TABLE `consulta`
  MODIFY `codigoConsulta` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT de la tabla `especialidad`
--
ALTER TABLE `especialidad`
  MODIFY `codigoEspecialidad` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT de la tabla `internamiento`
--
ALTER TABLE `internamiento`
  MODIFY `codigoInternamiento` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `medicina`
--
ALTER TABLE `medicina`
  MODIFY `codigoMedicina` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `medico`
--
ALTER TABLE `medico`
  MODIFY `codigoMedico` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT de la tabla `paciente`
--
ALTER TABLE `paciente`
  MODIFY `codigoPaciente` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `receta`
--
ALTER TABLE `receta`
  MODIFY `codigoReceta` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `consulta`
--
ALTER TABLE `consulta`
  ADD CONSTRAINT `consulta_ibfk_1` FOREIGN KEY (`codigoMedico`) REFERENCES `medico` (`codigoMedico`),
  ADD CONSTRAINT `consulta_ibfk_2` FOREIGN KEY (`codigoPaciente`) REFERENCES `paciente` (`codigoPaciente`);

--
-- Filtros para la tabla `internamiento`
--
ALTER TABLE `internamiento`
  ADD CONSTRAINT `internamiento_ibfk_1` FOREIGN KEY (`codigoPaciente`) REFERENCES `paciente` (`codigoPaciente`),
  ADD CONSTRAINT `internamiento_ibfk_2` FOREIGN KEY (`codigoCama`) REFERENCES `cama` (`codigoCama`),
  ADD CONSTRAINT `internamiento_ibfk_3` FOREIGN KEY (`codigoMedico`) REFERENCES `medico` (`codigoMedico`);

--
-- Filtros para la tabla `medico`
--
ALTER TABLE `medico`
  ADD CONSTRAINT `medico_ibfk_1` FOREIGN KEY (`codigoEspecialidad`) REFERENCES `especialidad` (`codigoEspecialidad`);

--
-- Filtros para la tabla `receta`
--
ALTER TABLE `receta`
  ADD CONSTRAINT `receta_ibfk_1` FOREIGN KEY (`codigoConsulta`) REFERENCES `consulta` (`codigoConsulta`),
  ADD CONSTRAINT `receta_ibfk_2` FOREIGN KEY (`codigoMedicina`) REFERENCES `medicina` (`codigoMedicina`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
