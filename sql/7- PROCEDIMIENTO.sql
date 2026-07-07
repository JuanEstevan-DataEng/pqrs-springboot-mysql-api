-- procesos almacenados proyecto

delimiter //
create procedure SolicitudesPorMes (in mes int)
begin
	select year(fechaHoraCreacion) as anualidad, count(idsolicitud) as totalSolicitudes
    from solicitud
    where month(fechaHoraCreacion)= mes
    group by anualidad;
end //
delimiter ;