-- 1. ¿Cual es la calificacion promedio de las respuestas dadas por la administracion?

SELECT CONCAT(AVG(puntuacion), ' puntos') AS PuntuacionPromedio FROM respuesta;

-- 2. ¿Cuáles son las categorías de solicitudes más frecuentes?

select s.categoria, count(s.categoria) as Frecuencia_Categoria
from solicitud as s
group by categoria
order by Frecuencia_Categoria desc; 


-- 3.¿Cuál es la categoría con el mayor porcentaje de solicitudes reabiertas?

-- utilizacion de case para retornar un valor 1 si esta reabierta, 0 si es otro estado, se suman los valores y eso da la columna de reabiertas
-- a nivel del segundo case realiza la misma suma, sin embargo se multiplica por 100 para el porcentaje y se divide entre la cantidad de solicitudes realizadas que es una subconsulta


-- utilizando la funcion 
select categoria, count(idsolicitud) as TotalSolicitudesCategoria,
	sum(case
			when estado ='reabierta' then 1 else 0 end) as Numero_Reabiertas,
	(sum(case
			when estado='reabierta' then 1 else 0 end) * 100 / (Total_Solicitudes())) as Porcentaje_Reabiertas
from solicitud 
group by categoria
order by Porcentaje_Reabiertas desc;

-- crear una funcion para utilizarla en la consulta(en otro archivo)
delimiter //
create function Total_Solicitudes()
returns int
deterministic
begin 
	declare totalsolicitudes int;
	select count(idsolicitud) 
    into totalsolicitudes
    from solicitud;
	return totalsolicitudes; 
end //
delimiter ;

-- 4.¿Cuáles son los administradores con un promedio de calificación menor a 5 en sus respuestas?

select  u.idusuario, u.nombrecompleto, avg(respuestaConPuntuacion.puntuacion) as puntuacionPromedio
-- se renombra la tabla a respuesta con puntuacion porque se toman solo las respuestas con puntuacion 
from respuesta as respuestaConPuntuacion 
-- se une a la misma tabla respuesta y se renombre como respuesta admin, para realcionar la respuesta que hizo un admin 
-- se emplea para unir la respuesta con puntuacion con la respuesta admin que se evalua, usando idreplica de la respuesta con puntuacion e idrespuesta de la respuesta del admin
inner join respuesta as respuestadmin on respuestaConPuntuacion.idReplica = respuestadmin.idRespuesta
-- unimos la tabla respuesta con la tabla usuario para mirar el id del usuario 
-- se hace el inner join para saber cual es el id del usuario que fua calificado, es decir que admin fue calificado 
inner join usuario as u on respuestadmin.idUsuario = u.idUsuario
where respuestaConPuntuacion.puntuacion is not null and u.tipoUsuario = 'admin'
group by u.idusuario, u.nombrecompleto
having puntuacionpromedio < 5;


-- 5.¿Cuál es el tiempo promedio en días que tarda la administración en resolver una solicitud?

select avg(datediff(fechaUltimaActualizacion, fechaHoraCreacion))  as PromDias
from solicitud
where estado = 'cerrada';

-- 6. ¿Cuál es el tipo de evidencia más usada en las solicitudes?

-- se hace con subconsultas
select tipo, count(idevidencia) as TotalEvidencias
from evidencia 
group by tipo
having TotalEvidencias =
	(select max(filtrarmaximo) 
		from (select count(idevidencia) as filtrarmaximo
        from evidencia
		group by tipo) as sub);


-- 7.¿Cuáles son las solicitudes con más comentarios?

select s.idSolicitud, count(r.idrespuesta) as TotalComentario
from solicitud as s inner join respuesta as r using(idsolicitud)
group by s.idsolicitud
order by totalcomentario desc limit 14;

-- 8.¿Qué porcentaje de solicitudes han hecho los usuarios registrados y anónimo?

select u.tipousuario, count(s.idsolicitud) as totalportipo,
	(count(s.idsolicitud)*100/(total_solicitudes())) as porcentajeTipoUser
from solicitud as s inner join usuario as u using(idusuario)
group by u.tipousuario; 

-- 9. ¿Cuál es el porcentaje de solicitudes en cada estado actualmente?

select estado, count(idSolicitud) as TotalPorEstado, 
	(count(idSolicitud)*100 /(Total_Solicitudes())) as PorcetajeEstado
from solicitud 
group by estado;

-- 10.¿Cuántas solicitudes hay dependiendo del tipo de residencia del usuario (apartamento o casa)?

select count(s.idusuario) as Totalsolicitudes, u.tipoResidencia
from usuario as u inner join solicitud as s using(idusuario)
where u.tipoResidencia = 'apartamento' or u.tiporesidencia ='casa'
group by u.tipoResidencia
order by totalsolicitudes desc;
