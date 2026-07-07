package com.apirest.projectBackend.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apirest.projectBackend.Exception.RecursoExistente;
import com.apirest.projectBackend.Exception.RecursoNoEncontradoException;
import com.apirest.projectBackend.Model.RespuestaModel;
import com.apirest.projectBackend.Model.SolicitudModel;
import com.apirest.projectBackend.Model.UsuarioModel;
import com.apirest.projectBackend.Repository.iRespuestaRepository;

@Service
public class RespuestaServiceImp implements iRespuestaService{

    @Autowired iRespuestaRepository respuestaRepository;
    @Autowired UsuarioServiceImp usuarioService;
    @Autowired SolicitudServiceImp solicitudService;


    // -----------------------------
    // BUSCAR RESPUESTAS POR ID - nota: Invertí el orden de definicion de metodos porque se requiere para validar que 
    // -----------------------------    las respuestas a las que hacen referencia las replicas
    @Override
    public RespuestaModel buscarRespuestaPorId(Long Id) {
        return respuestaRepository.findById(Id).orElseThrow(()-> new RecursoNoEncontradoException(
            "La respuesta con id "+Id+ ", No fue encontrada o no existe!"));
    }

    // -----------------------------
    // CREAR RESPUESTA
    // -----------------------------
    @Override
    public RespuestaModel crearRespuesta(RespuestaModel respuesta) {
        
        // Garantizar que no se envien idUsuario, idSolicitud nulls

        // Despues lo hago :b


        // Garantizamos la Unicidad 

        if (respuestaRepository.existsByIdRespuesta(respuesta.getIdRespuesta())) {
            throw new RecursoExistente("La respuesta con id "+respuesta.getIdRespuesta()+ "Ya existe!");
        }


        // Necesitamos validar que las llaves foraneas existan

        // Para usuario
        UsuarioModel usuarioExistente = usuarioService.buscarUsuarioPorId(respuesta.getUsuario().getIdUsuario());
        respuesta.getUsuario().setIdUsuario(usuarioExistente.getIdUsuario());

        // Para solicitud
        SolicitudModel solicitudExistente = solicitudService.buscarSolicitudPorId(respuesta.getSolicitud().getIdSolicitud());
        respuesta.getSolicitud().setIdSolicitud(solicitudExistente.getIdSolicitud());

        // Para la respuesta
        if (respuesta.getReplica() != null) {
            RespuestaModel respuestaExistente = buscarRespuestaPorId(respuesta.getReplica().getIdRespuesta());
            respuesta.getReplica().setIdRespuesta(respuestaExistente.getIdRespuesta());
            }
        
        return respuestaRepository.save(respuesta);
        }

    // -----------------------------
    // LISTAR TODAS LAS RESPUESTAS
    // -----------------------------

    @Override
    public List<RespuestaModel> listarRespuestas(){
        return respuestaRepository.findAll();
    }

    // -------------------------------------------
    // LISTAR RESPUESTAS ANIDADAS A UNA SOLICITUD
    // -------------------------------------------

    @Override
    public List<RespuestaModel> respuestasPorSolicitud(Long Id) {
        
        // Garantizar que exista la solicitud
        
        SolicitudModel solicitudExistente = solicitudService.buscarSolicitudPorId(Id);
        solicitudExistente.setIdSolicitud(Id);

        // Buscamos las respuestas cuyo id de solicitud sean la pedida
        return respuestaRepository.findBySolicitud_IdSolicitud(Id);
        
    }
    
}
