-- trigger 1

delimiter //
create trigger unicoAnonimo
before insert
on usuario
for each row
begin 
		if new.tipousuario = 'anonimo' then 
			if (select count(idusuario) 
				from usuario 
				where tipousuario = 'anonimo') >=1 then 
					signal sqlstate '45000' set message_text = "Error! Ya hay un usuario anonimo. Solo puede existir un usuario anonimo";
			end if;
		end if;
end //
delimiter ;

-- TRIGGER 2
-- Al agregar una respuesta, el estado de la solicitud se actualizará automáticamente a "Resuelta" o "En_Proceso".
DELIMITER //
CREATE TRIGGER Solicitud_resuelta_reabierta
AFTER INSERT ON respuesta
FOR EACH ROW
BEGIN
DECLARE usuario_tipo VARCHAR(50);

-- obtenemos el tipo de usuario, admin o registrado
 SELECT u.tipoUsuario INTO usuario_tipo
    FROM usuario u
    WHERE u.idUsuario = NEW.idUsuario;
    -- Cambiamos el estado a Resuelta
	IF usuario_tipo = 'Admin' then UPDATE solicitud
        SET estado = 'Resuelta', fechaUltimaActualizacion = Now()
        WHERE idSolicitud = NEW.idSolicitud;
	-- Pasamos el estado a En Proceso
	ELSEIF usuario_tipo= 'Registrado' then UPDATE solicitud
        SET estado = 'Reabierta', fechaUltimaActualizacion = Now()
        WHERE idSolicitud = NEW.idSolicitud;
	end if;
end //
DELIMITER ;


-- TRIGGER 3
-- si el usuario es anonimo los campos nulos son nulos, si es registrado los demas son obligatorios 
-- todo obligatorio  dependiendo de usuario y administrador 

DELIMITER //

CREATE TRIGGER Obligatorio_registrado_admin
BEFORE INSERT ON usuario
FOR EACH ROW
BEGIN
    -- Validación para usuarios Registrados
    IF NEW.tipoUsuario = 'Registrado' THEN
        IF NEW.nombreCompleto IS NULL OR
           NEW.contraseña IS NULL OR
           NEW.tipoDoc IS NULL OR
           NEW.numDoc IS NULL OR
           NEW.email IS NULL OR
           NEW.numTelefono IS NULL OR
           NEW.tipoResidencia IS NULL OR
           NEW.ubicacion IS NULL OR
           NEW.rol IS NULL THEN
            SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Campos obligatorios faltantes para un usuario Registrado';
        END IF;

    -- Validación para Administradores
    ELSEIF NEW.tipoUsuario = 'Admin' THEN
        IF NEW.nombreCompleto IS NULL OR
           NEW.contraseña IS NULL OR
           NEW.tipoDoc IS NULL OR
           NEW.numDoc IS NULL OR
           NEW.email IS NULL OR
           NEW.numTelefono IS NULL THEN
            SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Campos obligatorios faltantes para un Administrador';
		END IF;
        END IF;
end //
DELIMITER ;
-- TRIGGER 5
-- 1. La primera respuesta solo puede ser hecha por un admin
DELIMITER //

CREATE TRIGGER primera_respuesta_admin
BEFORE INSERT ON respuesta
FOR EACH ROW
BEGIN
    DECLARE contar INTEGER;
    DECLARE tipo_usuario VARCHAR(50);
    -- Consulta para saber cuántas respuestas por solicitud hay
    SELECT COUNT(*) INTO contar
    FROM respuesta
    WHERE idSolicitud = NEW.idSolicitud;
    -- Obtenemos el tipo de usuario que responde
    SELECT tipoUsuario INTO tipo_usuario
    FROM usuario
    WHERE idUsuario = NEW.idUsuario;
    -- Solo permite que el Admin haga la primera respuesta
    IF contar = 0 AND tipo_usuario <> 'Admin' THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Solo un administrador puede hacer la primera respuesta';
    END IF;
END //
DELIMITER ;


-- TRIGGER6
-- 2. Anonimo no puede responder 
-- 3. Un administrador no puede responder sus propias respuestas 
-- 4. El usuario no puede responder su mismo comentario 

DELIMITER //
CREATE TRIGGER restricciones_respuestas
BEFORE INSERT ON respuesta
FOR EACH ROW
BEGIN
	DECLARE tipo_usuario VARCHAR(50);
    DECLARE id_usuario_respuesta_anterior INTEGER;
-- Obtener tipo de usuario
    SELECT tipoUsuario INTO tipo_usuario
    FROM usuario
    WHERE idUsuario = NEW.idUsuario;
    
    IF tipo_usuario = 'Anonimo' THEN 
		SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Un usuario anónimo no puede hacer un comentario';
	
    ELSEIF tipo_usuario IN ('Registrado', 'Admin') then 
    -- Si se está respondiendo a otra respuesta (idReplica no es NULL)
		IF NEW.idReplica IS NOT NULL THEN
			-- Obtener el idUsuario de la respuesta original a la que se está replicando
			SELECT idUsuario INTO id_usuario_respuesta_anterior
			FROM respuesta
			WHERE idRespuesta = NEW.idReplica;

			-- Como anteriormente 
			IF NEW.idUsuario = id_usuario_respuesta_anterior THEN
				SIGNAL SQLSTATE '45000'
				SET MESSAGE_TEXT = 'Un usuario no puede responder a su propia respuesta';
			END IF;
		END IF;
	END IF;
END //
DELIMITER ;

-- trigger 7
-- 5. Si la solicitud está cerrada no se pueden generar respuestas
DELIMITER //

CREATE TRIGGER cerrada_respuesta
BEFORE INSERT ON respuesta
FOR EACH ROW
BEGIN
DECLARE estado_soli VARCHAR(50);
SELECT estado INTO estado_soli
FROM solicitud
where idSolicitud = NEW.idSolicitud;

	If estado_soli = "Cerrada" then 
		SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'No se puede hacer un comentario ya que la solisitud está cerrada';
	END IF;
END //
DELIMITER ;

-- evento 8
DELIMITER //

CREATE EVENT cerrar_solicitudes_resueltas
ON SCHEDULE EVERY 5 SECOND	
DO
BEGIN
    UPDATE solicitud s
    INNER JOIN (
        SELECT r.idSolicitud, MAX(r.fechaRespuesta) AS ultima_respuesta_admin
        FROM respuesta r
        INNER JOIN usuario u ON r.idUsuario = u.idUsuario
        WHERE u.tipoUsuario = 'Admin'  -- Aquí filtramos solo respuestas del admin
        GROUP BY r.idSolicitud
    ) admin_resp ON s.idSolicitud = admin_resp.idSolicitud
    SET s.estado = 'Cerrada'
    WHERE s.estado = 'Resuelta'
      AND TIMESTAMPDIFF(SECOND, admin_resp.ultima_respuesta_admin, NOW()) >= 5;
END;
//
DELIMITER ;