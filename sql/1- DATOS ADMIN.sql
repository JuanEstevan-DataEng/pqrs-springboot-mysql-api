-- Creando al USUARIO ANONIMO

INSERT INTO usuario (idUsuario, tipoUsuario, nombreUsuario)
VALUES (
	1, -- idUsuario 
	'Anonimo', -- tipoUsuario
    'anonimo' -- nombreUsuario 
); 

-- CREACION DE USUARIOS ADMIN

INSERT INTO usuario (idUsuario, tipoUsuario, nombreUsuario, nombreCompleto, contraseña, tipoDoc, numDoc, email, numTelefono, estadoUsuario)
VALUES (
	2, -- idUsuario 
	'Admin', -- tipoUsuario
    'admon1', -- nombreUsuario 
    'Juan Estevan Viera Cano', -- nombreCompleto
    'admin1*123', -- Contraseña
    'Cedula', -- tipoDoc
    1111665738, -- numDoc
    'admon1@example.com', -- email
    3194660662, 'Inactivo'); -- numTelefono  

INSERT INTO usuario (idUsuario, tipoUsuario, nombreUsuario, nombreCompleto, contraseña, tipoDoc, numDoc, email, numTelefono)
VALUES (
	3, -- idUsuario 
	'Admin', -- tipoUsuario
    'admon2', -- nombreUsuario 
    'Juan Esteban Paredes Alvarez', -- nombreCompleto
    'admin2*123', -- Contraseña
    'Cedula', -- tipoDoc
    1111665739, -- numDoc
    'admon2@example.com', -- email
    3194660663); -- numTelefono