package com.apirest.projectBackend.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apirest.projectBackend.Exception.RecursoExistente;
import com.apirest.projectBackend.Exception.RecursoNoEncontradoException;
import com.apirest.projectBackend.Exception.RecursoNoEspecificado;
import com.apirest.projectBackend.Model.EvidenciaModel;
import com.apirest.projectBackend.Model.SolicitudModel;
import com.apirest.projectBackend.Repository.iEvidenciaRepository;

@Service
public class EvidenciaServiceImp implements iEvidenciaService {

    @Autowired iEvidenciaRepository evidenciaRepository;
    @Autowired iSolicitudService solicitudService;

    // -----------------------------
    // CREAR EVIDENCIA
    // -----------------------------

    @Override
    public EvidenciaModel guardarEvidencia(EvidenciaModel evidencia) {
       
        // Garantizamos que no llegue un campo SOLICITUD null
        if (evidencia.getSolicitud() == null || evidencia.getSolicitud().getIdSolicitud() == null){

            throw new RecursoNoEspecificado("Solicitud NO ESPECIFICADA, Intente nuevamente!");
        }

        // Garantizamos que la solicitud EXISTA

        SolicitudModel solicitudExistente = solicitudService.buscarSolicitudPorId(evidencia.getSolicitud().getIdSolicitud());
        evidencia.getSolicitud().setIdSolicitud(solicitudExistente.getIdSolicitud());

        // Garantizamos la unicidad de la EVIDENCIA

        if (evidenciaRepository.existsByIdEvidencia(evidencia.getIdEvidencia())){
            throw new RecursoExistente("La evidencia con Id: "+evidencia.getIdEvidencia()+" Ya existe!");
        }

        // Validamos que se especifique el tipo de evidencia (PDF, Imagen, Video, Audio, Otro)

        if (evidencia.getTipoEvidencia() == null) {
            throw new RecursoNoEspecificado("Tipo de evidencia NO ESPECIFICADA! (PDF, Imagen, Video, Audio, OTRO)");
        }

        return evidenciaRepository.save(evidencia);

    }

    // -----------------------------
    // LISTAR EVIDENCIAS
    // -----------------------------

    @Override
    public List<EvidenciaModel> listarEvidencias() {
        return evidenciaRepository.findAll();
    }

    // -----------------------------
    // BUSCAR EVIDENCIAS POR ID
    // -----------------------------

    @Override
    public EvidenciaModel buscarEvidencia(Long Id) {

       return evidenciaRepository.findById(Id).orElseThrow(()-> new RecursoNoEncontradoException(
        "La evidencia con id: "+Id+", No fue encontrada o no existe!" ));
    }

    // ------------------------------
    // BUSCAR EVIDENCIA POR SOLICITUD
    // ------------------------------

    @Override
    public List<EvidenciaModel> evidenciaPorSolicitud(Long Id){

        // Verificamos que exista la solicitud
        SolicitudModel solicitudExistente = solicitudService.buscarSolicitudPorId(Id);
        solicitudExistente.setIdSolicitud(Id);

        // Buscamos la evidencia cuyo id de solicitud sea igual a la pedida

        return evidenciaRepository.findBySolicitud_IdSolicitud(Id);
    }

    // -----------------------------
    // ACTUALIZAR EVIDENCIAS POR ID
    // -----------------------------

    @Override
    public EvidenciaModel actualizarEvidencia(Long Id, EvidenciaModel evidencia) {
        // Verificamos que exista la evidencia

        EvidenciaModel evidenciaExistente = buscarEvidencia(Id);

        // Setteamos los atributos que queramos actualizar
        
        if (evidencia.getTipoEvidencia() != null) {
            evidenciaExistente.setTipoEvidencia(evidencia.getTipoEvidencia());
        }

        if (evidencia.getDescripcion() != null) {
            evidenciaExistente.setDescripcion(evidencia.getDescripcion());            
        }

        // Retornamos el objeto actualizado

        return evidenciaRepository.save(evidenciaExistente);
    }

    // -----------------------------
    // ELIMINAR EVIDENCIAS
    // -----------------------------

    @Override
    public void eliminarEvidencia(Long Id) {

        // Verificamos que la evidencia exista
        EvidenciaModel evidenciaExistente = buscarEvidencia(Id);

        // Eliminamos la evidencia
        evidenciaRepository.delete(evidenciaExistente);
    }
    
}
