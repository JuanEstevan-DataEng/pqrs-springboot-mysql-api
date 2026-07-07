package com.apirest.projectBackend.Service;

import java.util.List;

import com.apirest.projectBackend.Model.EvidenciaModel;

public interface iEvidenciaService {
    // Definimos nuestras CRUD y consultas necesarias

    // Metodo para CREAR una evidencia
    public EvidenciaModel guardarEvidencia(EvidenciaModel evidencia);

    // Metodo para LISTAR todas las evidencias
    public List<EvidenciaModel> listarEvidencias();

    // Metodo para BUSCAR una evidencia por ID
    public EvidenciaModel buscarEvidencia(Long Id); 

    // Metodo para ACTUALIZAR una evidencia por ID
    public EvidenciaModel actualizarEvidencia(Long Id, EvidenciaModel evidencia);

    // Metodo para BUSCAR evidencias por ID de SOLICITUD
    public List<EvidenciaModel> evidenciaPorSolicitud(Long Id); 

    // Metodo para ELIMINAR una evidencia
    public void eliminarEvidencia(Long Id);
}
