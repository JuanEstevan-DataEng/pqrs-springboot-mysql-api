package com.apirest.projectBackend.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apirest.projectBackend.Model.RespuestaModel;

public interface iRespuestaRepository extends JpaRepository<RespuestaModel, Long> {

    // Metodo abstracto para captura de errores
    boolean existsByIdRespuesta(Long idRespuesta);
    
    List<RespuestaModel> findBySolicitud_IdSolicitud(Long idSolicitud);


    // Otras consultas :)
}
