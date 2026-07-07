package com.apirest.projectBackend.Service;

import java.util.List;

import com.apirest.projectBackend.Model.RespuestaModel;

public interface iRespuestaService {
    
    // Definimos nuestras CRUD y consultas relacionadas

    // Metodo para buscar respuestas/replicas por ID
    public RespuestaModel buscarRespuestaPorId(Long Id);

    // Metodo para crear una respuesta/replica
    public RespuestaModel crearRespuesta(RespuestaModel respuesta);

    // Metodo para listar respuestas/replicas
    public List<RespuestaModel> listarRespuestas();

    // Metodo para buscar respuestas/replicas anidadas a una solicitud
    public List<RespuestaModel> respuestasPorSolicitud(Long Id);

    // Podriamos hacer un trigger para que solo se pueda actualizar durante n tiempo, asi implementariamos
    // de mejor manera una operacion de actualizacion :)

    
}
