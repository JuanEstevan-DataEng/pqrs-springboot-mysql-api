package com.apirest.projectBackend.Service;

import java.util.List;

import com.apirest.projectBackend.Model.SolicitudModel;

public interface iSolicitudService {
    // Declaramos nuestras operaciones CRUD y consultas necesarias

    // Metodo para CREAR una solicitud
    public SolicitudModel guardarSolicitud(SolicitudModel solicitud);

    // Metodo para LISTAR todas las solicitudes
    public List<SolicitudModel> listarSolicitudes();

    // Metodo para BUSCAR solicitud por ID
    public SolicitudModel buscarSolicitudPorId(Long Id);

    // Metodo para ACTUALIZAR solicitud por ID
    public SolicitudModel actualizarSolicitudPorId(Long Id, SolicitudModel solicitud);

    // Metodo para ELIMINAR solicitud por ID
    public void eliminarSolicitud(Long Id); 

}
