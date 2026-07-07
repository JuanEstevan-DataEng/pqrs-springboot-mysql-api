-- SOLICITUDES

INSERT INTO solicitud (idSolicitud, categoria, tipo, estado, descripcion, fechaHoraCreacion, fechaUltimaActualizacion, idUsuario) VALUES 
(1, 'Seguridad', 'Queja', 'Cerrada', 'Luces del parqueadero apagadas', '2024-10-02 08:30:00', '2024-10-06 08:30:00', 4),
(2, 'Areas_Comunes', 'Peticion', 'Resuelta', 'Solicitud de poda de jardines', '2025-03-21 10:00:00', '2025-03-22 10:00:00', 5),
(3, 'Servicios_Generales', 'Reclamo', 'En_Proceso', 'Falta de agua en la torre 3', '2024-11-22 12:45:00', '2025-11-22 13:45:00', 6),
(4, 'Areas_Comunes', 'Sugerencia', 'Resuelta', 'El parque central deberia tener una zona infantil', '2025-03-23 12:22:00', '2025-03-25 12:45:00', 7),
(5, 'Areas_Comunes', 'Queja', 'Reabierta', 'En la Torre 1 Apartamento 103 hacen fiestas muy ruidosas', '2025-03-24 12:45:00', '2025-03-26 12:45:00', 8),
(6, 'Servicios_Generales', 'Sugerencia', 'Radicada', 'Deberia implementarse un area para objetos perdidos', '2025-03-25 16:21:00', '2025-03-27 13:22:00', 1),
(7, 'Servicios_Generales', 'Reclamo', 'Resuelta', 'Fuga de agua en el baño de la cocina', '2024-10-05 08:15:00', '2024-10-07 11:30:00', 4),
(8, 'Seguridad', 'Queja', 'Cerrada', 'Persona sospechosa merodeando por la zona de parqueaderos', '2024-10-10 19:30:00', '2024-10-12 09:15:00', 5),
(9, 'Areas_Comunes', 'Peticion', 'Resuelta', 'Solicitud para colocar bancas en el parque infantil', '2024-10-15 10:45:00', '2024-10-18 14:20:00', 6),
(10, 'Servicios_Generales', 'Reclamo', 'En_Proceso', 'No llega el servicio de agua caliente en la torre 2', '2024-10-20 07:00:00', '2024-10-22 12:00:00', 7),
(11, 'Seguridad', 'Sugerencia', 'Radicada', 'Instalar cámaras en los ascensores', '2024-10-25 15:30:00', '2024-10-25 15:30:00', 1), -- Anónimo
(12, 'Areas_Comunes', 'Queja', 'Reabierta', 'Ruido excesivo en la piscina los fines de semana', '2024-11-01 14:00:00', '2024-11-05 16:45:00', 8),
(13, 'Servicios_Generales', 'Peticion', 'Resuelta', 'Necesito ayuda para cambiar una llave de paso', '2024-11-05 09:20:00', '2024-11-07 10:00:00', 9),
(14, 'Seguridad', 'Reclamo', 'Cerrada', 'Puerta principal del edificio no cierra bien', '2024-11-10 18:00:00', '2024-11-13 09:30:00', 10),
(15, 'Areas_Comunes', 'Sugerencia', 'Radicada', 'Crear un espacio para mascotas', '2024-11-15 11:15:00', '2024-11-15 11:15:00', 1), -- Anónimo
(16, 'Servicios_Generales', 'Queja', 'En_Proceso', 'Aire acondicionado del gimnasio no funciona', '2024-11-20 16:45:00', '2024-11-22 10:00:00', 11),
(17, 'Seguridad', 'Peticion', 'Resuelta', 'Solicito copia de llaves del buzón', '2024-11-25 10:30:00', '2024-11-27 15:00:00', 12),
(18, 'Areas_Comunes', 'Reclamo', 'Cerrada', 'Basura acumulada en el área de reciclaje', '2024-12-01 08:00:00', '2024-12-04 09:00:00', 13),
(19, 'Servicios_Generales', 'Sugerencia', 'Radicada', 'Implementar horarios para lavandería', '2024-12-05 14:20:00', '2024-12-05 14:20:00', 1), -- Anónimo
(20, 'Seguridad', 'Queja', 'Reabierta', 'Luces del pasillo del piso 3 no funcionan', '2024-12-10 19:00:00', '2024-12-13 08:30:00', 14),
(21, 'Areas_Comunes', 'Peticion', 'Resuelta', 'Reparar el columpio del parque infantil', '2024-12-10 09:00:00', '2024-12-18 11:00:00', 15),
(22, 'Servicios_Generales', 'Reclamo', 'En_Proceso', 'Fuga de gas en el apartamento 302', '2024-10-15 07:30:00', '2024-10-18 08:00:00', 16),
(23, 'Seguridad', 'Sugerencia', 'Radicada', 'Aumentar la vigilancia nocturna', '2025-01-15 22:00:00', '2025-01-15 22:00:00', 1), -- Anónimo
(24, 'Areas_Comunes', 'Queja', 'Cerrada', 'Mesa de ping pong dañada', '2024-10-20 16:00:00', '2024-10-23 10:00:00', 17),
(25, 'Servicios_Generales', 'Peticion', 'Resuelta', 'Ayuda para destapar el desagüe del lavadero', '2025-01-25 11:00:00', '2025-01-27 09:00:00', 18),
(26, 'Seguridad', 'Reclamo', 'En_Proceso', 'Extravío de paquete en recepción', '2025-02-01 15:00:00', '2025-02-04 10:00:00', 19),
(27, 'Areas_Comunes', 'Sugerencia', 'Radicada', 'Organizar taller de reciclaje', '2025-02-05 10:30:00', '2025-02-05 10:30:00', 1), -- Anónimo
(28, 'Servicios_Generales', 'Queja', 'Reabierta', 'Problemas con el ascensor de la torre 4', '2025-02-10 08:15:00', '2025-02-13 14:00:00', 20),
(29, 'Seguridad', 'Peticion', 'Resuelta', 'Solicitud de cambio de cerradura', '2025-02-15 09:45:00', '2025-02-18 16:00:00', 21),
(30, 'Areas_Comunes', 'Reclamo', 'Cerrada', 'Área BBQ sucia después de eventos', '2025-02-20 18:00:00', '2025-02-23 09:00:00', 22),
(31, 'Servicios_Generales', 'Sugerencia', 'Radicada', 'Instalar dispensadores de agua', '2024-10-25 12:00:00', '2024-10-25 12:00:00', 1), -- Anónimo
(32, 'Seguridad', 'Queja', 'En_Proceso', 'Vehículo estacionado en lugar prohibido', '2024-11-30 07:00:00', '2024-12-02 09:00:00', 23),
(33, 'Areas_Comunes', 'Peticion', 'Resuelta', 'Necesitamos más sombrillas en la piscina', '2025-01-15 14:00:00', '2025-01-18 11:00:00', 24),
(34, 'Servicios_Generales', 'Reclamo', 'Cerrada', 'Problemas con la calefacción en invierno', '2024-12-20 09:30:00', '2024-12-23 10:00:00', 25),
(35, 'Seguridad', 'Sugerencia', 'Radicada', 'Mejorar iluminación del parqueadero', '2025-02-25 20:00:00', '2025-02-25 20:00:00', 1), -- Anónimo
(36, 'Areas_Comunes', 'Queja', 'Reabierta', 'Ruido en el gimnasio a altas horas', '2024-12-15 23:00:00', '2024-12-18 09:00:00', 26),
(37, 'Servicios_Generales', 'Peticion', 'Resuelta', 'Ayuda para instalar un mueble', '2025-01-30 10:00:00', '2025-02-02 15:00:00', 27),
(38, 'Seguridad', 'Reclamo', 'En_Proceso', 'Puerta de emergencia bloqueada', '2025-02-05 08:00:00', '2025-02-08 10:00:00', 28),
(39, 'Areas_Comunes', 'Sugerencia', 'Radicada', 'Crear huerto comunitario', '2024-11-20 11:00:00', '2024-11-20 11:00:00', 1), -- Anónimo
(40, 'Servicios_Generales', 'Queja', 'Cerrada', 'Mala calidad del agua potable', '2025-01-10 07:30:00', '2025-01-13 09:00:00', 29),
(41, 'Seguridad', 'Peticion', 'Resuelta', 'Solicitud de vigilancia adicional para fiestas', '2024-12-05 16:00:00', '2024-12-08 14:00:00', 30),
(42, 'Areas_Comunes', 'Reclamo', 'En_Proceso', 'Máquina de ejercicio dañada', '2025-01-20 09:00:00', '2025-01-23 10:00:00', 31),
(43, 'Servicios_Generales', 'Sugerencia', 'Radicada', 'Implementar sistema de reservas online', '2024-10-30 13:00:00', '2024-10-30 13:00:00', 1), -- Anónimo
(44, 'Seguridad', 'Queja', 'Reabierta', 'Mascotas sin correa en áreas comunes', '2025-02-15 17:00:00', '2025-02-18 09:00:00', 32),
(45, 'Areas_Comunes', 'Peticion', 'Resuelta', 'Reparar el techo del salón comunal', '2025-02-25 08:30:00', '2025-02-28 16:00:00', 33),
(46, 'Servicios_Generales', 'Reclamo', 'Cerrada', 'Problemas con el sistema de calefacción', '2025-01-15 07:00:00', '2025-01-18 09:00:00', 34),
(47, 'Seguridad', 'Sugerencia', 'Radicada', 'Talleres de seguridad para residentes', '2024-12-10 10:30:00', '2024-12-10 10:30:00', 1), -- Anónimo
(48, 'Areas_Comunes', 'Queja', 'En_Proceso', 'Falta de mantenimiento en jardines', '2025-02-25 14:00:00', '2025-02-28 11:00:00', 35),
(49, 'Servicios_Generales', 'Peticion', 'Resuelta', 'Ayuda para instalar cortinas', '2025-02-15 11:00:00', '2025-02-18 15:00:00', 36),
(50, 'Seguridad', 'Reclamo', 'Cerrada', 'Extravío de correspondencia', '2025-01-05 12:00:00', '2025-01-08 09:00:00', 4),
(51, 'Areas_Comunes', 'Sugerencia', 'Radicada', 'Crear grupo de lectura', '2025-03-05 15:00:00', '2025-03-05 15:00:00', 1), -- Anónimo
(52, 'Servicios_Generales', 'Queja', 'Reabierta', 'Ascensor atascado entre pisos', '2025-03-20 09:30:00', '2025-03-23 11:00:00', 5),
(53, 'Seguridad', 'Peticion', 'Resuelta', 'Solicitud de copia de llaves del trastero', '2025-01-25 10:00:00', '2025-01-28 16:00:00', 6),
(54, 'Areas_Comunes', 'Reclamo', 'En_Proceso', 'Mesa de picnic rota', '2025-01-10 16:00:00', '2025-01-13 10:00:00', 7),
(55, 'Servicios_Generales', 'Sugerencia', 'Radicada', 'Mejorar señalización de emergencia', '2025-02-10 11:30:00', '2025-02-10 11:30:00', 1), -- Anónimo
(56, 'Seguridad', 'Queja', 'Cerrada', 'Ruido en construcción fuera de horario', '2024-10-15 07:00:00', '2024-10-18 09:00:00', 8),
(57, 'Areas_Comunes', 'Peticion', 'Resuelta', 'Necesitamos más contenedores de basura', '2025-01-30 14:00:00', '2025-02-02 11:00:00', 9),
(58, 'Servicios_Generales', 'Reclamo', 'En_Proceso', 'Problemas con la presión del agua', '2025-02-05 08:00:00', '2025-02-08 10:00:00', 10),
(59, 'Seguridad', 'Sugerencia', 'Radicada', 'Implementar sistema de acceso con tarjeta', '2024-11-25 10:00:00', '2024-11-25 10:00:00', 1), -- Anónimo
(60, 'Areas_Comunes', 'Queja', 'Reabierta', 'Uso indebido del salón comunal', '2025-02-20 18:00:00', '2025-02-23 09:00:00', 11),
(61, 'Servicios_Generales', 'Peticion', 'Resuelta', 'Ayuda para instalar estanterías', '2025-03-12 11:00:00', '2025-3-20 15:00:00', 12),
(62, 'Seguridad', 'Reclamo', 'Cerrada', 'Vehículo desconocido en parqueadero', '2025-01-15 20:00:00', '2025-01-18 09:00:00', 13),
(63, 'Areas_Comunes', 'Sugerencia', 'Radicada', 'Organizar mercado campesino', '2024-12-20 12:00:00', '2024-12-20 12:00:00', 1), -- Anónimo
(64, 'Servicios_Generales', 'Queja', 'En_Proceso', 'Aire acondicionado del salón no funciona', '2025-02-10 16:00:00', '2025-02-13 10:00:00', 14),
(65, 'Seguridad', 'Peticion', 'Resuelta', 'Solicitud de cambio de cerradura', '2025-01-20 09:30:00', '2025-01-23 16:00:00', 15),
(66, 'Areas_Comunes', 'Reclamo', 'Cerrada', 'Área de juegos sucia', '2025-01-05 10:00:00', '2025-01-08 09:00:00', 16),
(67, 'Servicios_Generales', 'Sugerencia', 'Radicada', 'Implementar compostaje comunitario', '2024-10-25 14:00:00', '2024-10-25 14:00:00', 1), -- Anónimo
(68, 'Seguridad', 'Queja', 'Reabierta', 'Luces del pasillo principal no funcionan', '2025-02-15 19:00:00', '2025-02-18 08:30:00', 17),
(69, 'Areas_Comunes', 'Peticion', 'Resuelta', 'Reparar el cerco del jardín', '2025-03-10 09:00:00', '2025-03-13 11:00:00', 18),
(70, 'Servicios_Generales', 'Reclamo', 'En_Proceso', 'Problemas con el suministro de gas', '2025-01-25 07:30:00', '2025-01-28 08:00:00', 19),
(71, 'Seguridad', 'Sugerencia', 'Radicada', 'Talleres de autodefensa para mujeres', '2024-11-30 10:30:00', '2024-11-30 10:30:00', 1), -- Anónimo
(72, 'Areas_Comunes', 'Queja', 'Cerrada', 'Mesa de ping pong dañada nuevamente', '2025-01-15 16:00:00', '2025-01-18 10:00:00', 20),
(73, 'Servicios_Generales', 'Peticion', 'Resuelta', 'Ayuda para instalar cortinas blackout', '2025-02-20 11:00:00', '2025-02-23 15:00:00', 21),
(74, 'Seguridad', 'Reclamo', 'En_Proceso', 'Extravío de paquete en recepción', '2025-02-05 15:00:00', '2025-02-08 10:00:00', 22),
(75, 'Areas_Comunes', 'Sugerencia', 'Radicada', 'Crear club de cine', '2024-10-15 18:00:00', '2024-10-15 18:00:00', 1), -- Anónimo
(76, 'Servicios_Generales', 'Queja', 'Reabierta', 'Problemas con el ascensor de la torre 1', '2025-01-10 08:15:00', '2025-01-13 14:00:00', 23),
(77, 'Seguridad', 'Peticion', 'Resuelta', 'Solicitud de vigilancia para evento familiar', '2025-01-25 09:45:00', '2025-01-28 16:00:00', 24),
(78, 'Areas_Comunes', 'Reclamo', 'Cerrada', 'Piscina sucia después de fiesta', '2025-02-20 18:00:00', '2025-02-23 09:00:00', 25),
(79, 'Servicios_Generales', 'Sugerencia', 'Radicada', 'Instalar purificadores de agua', '2024-12-10 12:00:00', '2024-12-10 12:00:00', 1), -- Anónimo
(80, 'Seguridad', 'Queja', 'En_Proceso', 'Vehículo estacionado en zona de discapacitados', '2025-01-25 07:00:00', '2025-01-28 09:00:00', 26),
(81, 'Areas_Comunes', 'Peticion', 'Resuelta', 'Necesitamos más sombrillas en la terraza', '2025-03-15 14:00:00', '2025-03-18 11:00:00', 27),
(82, 'Servicios_Generales', 'Reclamo', 'Cerrada', 'Problemas con la calefacción en mi apartamento', '2025-02-10 09:30:00', '2025-02-13 10:00:00', 28),
(83, 'Seguridad', 'Sugerencia', 'Radicada', 'Mejorar iluminación del parque infantil', '2024-03-20 20:00:00', '2024-12-20 20:00:00', 1), -- Anónimo
(84, 'Areas_Comunes', 'Queja', 'Reabierta', 'Ruido en el gimnasio a altas horas', '2025-01-15 23:00:00', '2025-01-18 09:00:00', 29),
(85, 'Servicios_Generales', 'Peticion', 'Resuelta', 'Ayuda para montar mueble de cocina', '2025-02-02 10:00:00', '2025-02-07 15:00:00', 30),
(86, 'Seguridad', 'Reclamo', 'En_Proceso', 'Puerta de emergencia atascada', '2025-02-05 08:00:00', '2025-02-08 10:00:00', 31),
(87, 'Areas_Comunes', 'Sugerencia', 'Radicada', 'Crear huerto de hierbas aromáticas', '2024-11-10 11:00:00', '2024-11-10 11:00:00', 1), -- Anónimo
(88, 'Servicios_Generales', 'Queja', 'Cerrada', 'Problemas con el suministro de agua caliente', '2025-01-20 07:30:00', '2025-01-23 09:00:00', 32),
(89, 'Seguridad', 'Peticion', 'Resuelta', 'Solicitud de copia de llaves del trastero', '2025-03-15 10:30:00', '2025-03-18 16:00:00', 33),
(90, 'Areas_Comunes', 'Reclamo', 'En_Proceso', 'Máquina de ejercicio dañada', '2025-02-15 09:00:00', '2025-02-18 10:00:00', 34),
(91, 'Servicios_Generales', 'Sugerencia', 'Radicada', 'Implementar app para reservas', '2025-01-10 13:00:00', '2025-01-10 13:00:00', 1), -- Anónimo
(92, 'Seguridad', 'Queja', 'Reabierta', 'Mascotas sin supervisión en áreas comunes', '2025-01-25 17:00:00', '2025-01-28 09:00:00', 35),
(93, 'Areas_Comunes', 'Peticion', 'Resuelta', 'Reparar el techo del quincho', '2025-02-20 08:30:00', '2025-02-23 16:00:00', 36),
(94, 'Servicios_Generales', 'Reclamo', 'Cerrada', 'Problemas con el sistema de calefacción central', '2025-01-15 07:00:00', '2025-01-18 09:00:00', 4),
(95, 'Seguridad', 'Sugerencia', 'Radicada', 'Talleres de seguridad para adultos mayores', '2025-01-25 10:30:00', '2025-01-25 10:30:00', 1), -- Anónimo
(96, 'Areas_Comunes', 'Queja', 'En_Proceso', 'Falta de mantenimiento en senderos', '2024-10-20 14:00:00', '2024-10-23 11:00:00', 5),
(97, 'Servicios_Generales', 'Peticion', 'Resuelta', 'Ayuda para instalar persianas', '2025-02-10 11:00:00', '2025-02-13 15:00:00', 6),
(98, 'Seguridad', 'Reclamo', 'Cerrada', 'Extravío de paquete importante', '2025-03-15 12:00:00', '2025-03-16 09:00:00', 7),
(99, 'Areas_Comunes', 'Sugerencia', 'Radicada', 'Organizar club de jardinería', '2025-01-05 15:00:00', '2025-01-05 15:00:00', 1), -- Anónimo
(100, 'Servicios_Generales', 'Queja', 'Reabierta', 'Ascensor atascado en la torre 3', '2025-02-20 09:30:00', '2025-02-23 11:00:00', 8),
(101, 'Servicios_Generales', 'Queja', 'Resuelta', 'En mi casa hay una fuga de gas y de agua', '2025-02-13 08:22:00', '2025-02-13 15:39:00', 6);

-- Insertar evidencias OPCIONALES
INSERT INTO evidencia (idEvidencia, tipoEvidencia, descripcion, fechaHoraCarga, idSolicitud) VALUES
(1, 'Imagen', 'luzapagada.JPEG', '2024-10-02 08:30:00', 1),
(2, 'PDF', 'PeticionFormalPoda.PDF', '2025-03-21 10:15:00', 2),
(3, 'Video', 'SinAgua.MP4', '2024-11-22 12:45:00', 3),
(5, 'Video', 'FiestaRuidosa.MP4', '2025-03-24 12:45:00', 5 ),
(6, 'Imagen', 'fuga_agua.jpg', '2024-10-05 08:20:00', 7),
(7, 'Video', 'persona_sospechosa.mp4', '2024-10-10 19:35:00', 8),
(8, 'PDF', 'solicitud_bancas.pdf', '2024-10-15 10:50:00', 9),
(9, 'Imagen', 'agua_fria.jpg', '2024-10-20 07:05:00', 10),
(10, 'PDF', 'propuesta_camaras.pdf', '2024-10-25 15:35:00', 11), -- Anónimo
(11, 'Audio', 'ruido_piscina.mp3', '2024-11-01 14:05:00', 12),
(12, 'Imagen', 'llave_rota.jpg', '2024-11-05 09:25:00', 13),
(13, 'Video', 'puerta_rota.mp4', '2024-11-10 18:05:00', 14),
(14, 'PDF', 'propuesta_huerto.pdf', '2024-11-15 11:20:00', 15), -- Anónimo
(15, 'Imagen', 'aire_danado.jpg', '2024-11-20 16:50:00', 16),
(16, 'PDF', 'solicitud_vigilancia.pdf', '2025-01-05 09:05:00', 21),
(17, 'Video', 'fuga_gas.MP4', '2025-01-10 07:35:00', 22),
(18, 'PDF', 'propuesta_vigilancia.pdf', '2025-01-15 22:05:00', 23), -- Anónimo
(19, 'Video', 'mesa_rota.mp4', '2025-01-20 16:05:00', 24),
(20, 'Imagen', 'desague_tapado.jpg', '2025-01-25 11:05:00', 25),
(21, 'PDF', 'reclamo_paquete.pdf', '2024-12-10 09:00:00', 26),
(22, 'PDF', 'taller_reciclaje.pdf', '2025-01-15 07:30:00', 27), -- Anónimo
(23, 'Video', 'ascensor_atascado.mp4', '2025-02-10 08:20:00', 28),
(24, 'Imagen', 'cerradura_rota.jpg', '2024-10-20 16:00:00', 29),
(25, 'Video', 'area_sucia.mp4', '2025-02-20 18:05:00', 30),
(26, 'PDF', 'dispensadores_agua.pdf', '2024-10-25 12:05:00', 31), -- Anónimo
(27, 'Imagen', 'vehiculo_prohibido.jpg', '2024-11-30 07:05:00', 32),
(28, 'PDF', 'solicitud_sombrillas.pdf', '2025-01-15 14:05:00', 33),
(29, 'Video', 'problema_calefaccion.mp4', '2024-12-20 09:35:00', 34),
(30, 'PDF', 'iluminacion_parqueadero.pdf', '2025-02-25 20:05:00', 35), -- Anónimo
(31, 'Audio', 'ruido_gimnasio.mp3', '2024-12-15 23:05:00', 36),
(32, 'Imagen', 'mueble_instalar.jpg', '2025-01-30 10:05:00', 37),
(33, 'Video', 'puerta_bloqueada.mp4', '2025-02-05 08:05:00', 38),
(34, 'PDF', 'huerto_comunitario.pdf', '2024-11-20 11:05:00', 39), -- Anónimo
(35, 'Imagen', 'agua_turbia.jpg', '2025-01-10 07:35:00', 40);

