-- -----------------------------------------------------
-- Schema bd_adproyecto
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `bd_adproyecto` DEFAULT CHARACTER SET utf8 ;
USE `bd_adproyecto` ;

-- -----------------------------------------------------
-- Table `bd_adproyecto`.`Usuario`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `bd_adproyecto`.`Usuario` (
  `idUsuario` INT NOT NULL,
  `tipoUsuario` ENUM('Admin', 'Registrado', 'Anonimo') NOT NULL,
  `nombreUsuario` VARCHAR(50) NOT NULL,
  `nombreCompleto` VARCHAR(50) NULL,
  `contraseña` VARCHAR(45) NULL,
  `tipoDoc` ENUM('Tarjeta_de_Identidad', 'Cedula', 'Cedula_Extrangeria') NULL,
  `numDoc` BIGINT(11) NULL,
  `email` VARCHAR(50) NULL,
  `numTelefono` BIGINT(11) NULL,
  `tipoResidencia` ENUM('Apartamento', 'Casa') NULL,
  `ubicacion` VARCHAR(50) NULL,
  `rol` ENUM('Propietario', 'Inquilino') NULL,
  `estadoUsuario` ENUM ('Activo', 'Inactivo') NOT NULL DEFAULT 'Activo',
  PRIMARY KEY (`idUsuario`),
  UNIQUE INDEX `nombreUsuario_UNIQUE` (`nombreUsuario` ASC),
  UNIQUE INDEX `numDoc_UNIQUE` (`numDoc` ASC),
  UNIQUE INDEX `email_UNIQUE` (`email` ASC),
  UNIQUE INDEX `numTelefono_UNIQUE` (`numTelefono` ASC));

-- -----------------------------------------------------
-- Table `bd_adproyecto`.`Solicitud`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `bd_adproyecto`.`Solicitud` (
  `idSolicitud` INT NOT NULL,
  `categoria` ENUM('Servicios_Generales', 'Seguridad', 'Areas_Comunes') NOT NULL,
  `tipo` ENUM('Peticion', 'Queja', 'Reclamo', 'Sugerencia') NOT NULL,
  `estado` ENUM('Radicada', 'En_Proceso', 'Resuelta', 'Cerrada', 'Reabierta') DEFAULT 'Radicada',
  `descripcion` TINYTEXT NOT NULL,
  `fechaHoraCreacion` DATETIME NOT NULL,
  `fechaUltimaActualizacion` DATETIME NOT NULL,
  `idUsuario` INT NOT NULL,
  PRIMARY KEY (`idSolicitud`),
  INDEX `fk_Solicitud_Usuario_idx` (`idUsuario` ASC),
  CONSTRAINT `fk_Solicitud_Usuario`
    FOREIGN KEY (`idUsuario`)
    REFERENCES `bd_adproyecto`.`Usuario` (`idUsuario`));


-- -----------------------------------------------------
-- Table `bd_adproyecto`.`Evidencia`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `bd_adproyecto`.`Evidencia` (
  `idEvidencia` INT NOT NULL,
  `tipoEvidencia` ENUM('PDF', 'Imagen', 'Video', 'Audio', 'Otro') NOT NULL,
  `descripcion` TINYTEXT NULL,
  `fechaHoraCarga` DATETIME NOT NULL,
  `idSolicitud` INT NOT NULL,
  PRIMARY KEY (`idEvidencia`),
  INDEX `fk_Evidencia_Solicitud1_idx` (`idSolicitud` ASC),
  CONSTRAINT `fk_Evidencia_Solicitud1`
    FOREIGN KEY (`idSolicitud`)
    REFERENCES `bd_adproyecto`.`Solicitud` (`idSolicitud`));


-- -----------------------------------------------------
-- Table `bd_adproyecto`.`Respuesta`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `bd_adproyecto`.`Respuesta` (
  `idRespuesta` INT NOT NULL,
  `comentario` TINYTEXT NOT NULL,
  `oficio` VARCHAR(75) NULL,
  `puntuacion` INT NULL,
  `fechaRespuesta` DATETIME NOT NULL,
  `idUsuario` INT NOT NULL,
  `idSolicitud` INT NOT NULL,
  `idReplica` INT NULL,
  PRIMARY KEY (`idRespuesta`),
  INDEX `fk_Respuesta_Usuario1_idx` (`idUsuario` ASC),
  INDEX `fk_Respuesta_Solicitud1_idx` (`idSolicitud` ASC),
  INDEX `fk_Respuesta_Respuesta1_idx` (`idReplica` ASC),
  CONSTRAINT `fk_Respuesta_Usuario1`
    FOREIGN KEY (`idUsuario`)
    REFERENCES `bd_adproyecto`.`Usuario` (`idUsuario`),
  CONSTRAINT `fk_Respuesta_Solicitud1`
    FOREIGN KEY (`idSolicitud`)
    REFERENCES `bd_adproyecto`.`Solicitud` (`idSolicitud`),
  CONSTRAINT `fk_Respuesta_Respuesta1`
    FOREIGN KEY (`idReplica`)
    REFERENCES `bd_adproyecto`.`Respuesta` (`idRespuesta`),
    CONSTRAINT CK_puntuacion CHECK (
		puntuacion BETWEEN 1 AND 5));