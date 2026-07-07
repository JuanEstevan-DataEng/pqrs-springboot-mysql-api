package com.apirest.projectBackend.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apirest.projectBackend.Model.EvidenciaModel;

public interface iEvidenciaRepository extends JpaRepository<EvidenciaModel, Long> {
    
    // Metdodo abstracto para captura de errores relacionadas con la unicidad

    boolean existsByIdEvidencia(Long idEvidencia);
    List<EvidenciaModel> findBySolicitud_IdSolicitud(Long idSolicitud);
    
    // Otras Consultas :)
}
