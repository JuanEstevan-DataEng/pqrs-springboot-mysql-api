package com.apirest.projectBackend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apirest.projectBackend.Model.SolicitudModel;

public interface iSolicitudRepository extends JpaRepository<SolicitudModel, Long>{


    // Metodo de Spring Data JPA "existsBy". Se usara para las capturas de errores. 
    boolean existsByIdSolicitud(Long idSolicitud);

    // Otras consultas :)
}
