package com.apirest.projectBackend.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apirest.projectBackend.Exception.RecursoExistente;
import com.apirest.projectBackend.Exception.RecursoNoEncontradoException;
import com.apirest.projectBackend.Exception.RecursoNoEspecificado;
import com.apirest.projectBackend.Model.SolicitudModel;
import com.apirest.projectBackend.Model.UsuarioModel;
import com.apirest.projectBackend.Repository.iSolicitudRepository;

@Service
public class SolicitudServiceImp implements iSolicitudService {

    @Autowired iSolicitudRepository solicitudRepository;
    @Autowired iUsuarioService usuarioService;

    // -----------------------------
    // CREAR SOLICITUD
    // -----------------------------
    @Override
    public SolicitudModel guardarSolicitud(SolicitudModel solicitud) {

        // Garantizamos que no llegue un campo usuario vacio
        if (solicitud.getUsuario() == null || solicitud.getUsuario().getIdUsuario() == null) {

            throw new RecursoNoEspecificado("Usuario NO ESPECIFICADO. Intente nuevamente!"); 

        }

        // Garantizamos que el usuarioexista
        UsuarioModel usuarioExistente = usuarioService.buscarUsuarioPorId(solicitud.getUsuario().getIdUsuario());
        solicitud.getUsuario().setIdUsuario(usuarioExistente.getIdUsuario());

        // Ahora garantizamos la unicidad de los atributos correspondientes en Solicitud

        if (solicitudRepository.existsByIdSolicitud(solicitud.getIdSolicitud())){
            throw new RecursoExistente("La solicitud con id: '"+solicitud.getIdSolicitud()+"' Ya existe!");
        }

        // Validamos que se ingresen los atributos obligatorios. 
        if (solicitud.getDescripcion() == null || solicitud.getDescripcion().trim().isEmpty()) {
            throw new RecursoNoEspecificado("La solicitud DEBE incluir una DESCRIPCION!");
        }

        // Hacerlo para los siguientes atributos...

        return solicitudRepository.save(solicitud);
    }
    
    // -----------------------------
    // LISTAR TODAS LAS SOLICITUDES
    // -----------------------------

    @Override
    public List<SolicitudModel> listarSolicitudes() {
        return solicitudRepository.findAll(); 
    }

    // -----------------------------
    // BUSCAR SOLICITUD POR ID
    // -----------------------------

    @Override
    public SolicitudModel buscarSolicitudPorId(Long Id) {
        return solicitudRepository.findById(Id).orElseThrow(()-> new RecursoNoEncontradoException(
        "La solicitud con id = '"+Id+"', No fue encontrada o no existe"));
    }

    // -----------------------------
    // ACTUALIZAR SOLICITUDES POR ID
    // -----------------------------

    @Override
    public SolicitudModel actualizarSolicitudPorId(Long Id, SolicitudModel solicitud) {
        //Comprobamos que la solicitud exista con el metodo creado anteriormente

        SolicitudModel solicitudExistente = buscarSolicitudPorId(Id);

        // Setteamos los valores que queramos actualizar

        // Si ponemos un atributo cuyo contenido no puede cambiarse simplemente saldrá OK. ¿Que se puede hacer en ese caso?

        if (solicitud.getCategoria() != null){
            solicitudExistente.setCategoria(solicitud.getCategoria());
        }

        if (solicitud.getTipo() != null){
            solicitudExistente.setTipo(solicitud.getTipo());
        }

        if (solicitud.getDescripcion() != null){
            solicitudExistente.setDescripcion(solicitud.getDescripcion());
        }

        return solicitudRepository.save(solicitudExistente);
    }


    // -----------------------------
    // ELIMINAR SOLICITUD (Proximamente...) - Se debe definir como funcionaria la eliminacion de las solicitudes. 
    // -----------------------------

    @Override
    public void eliminarSolicitud(Long Id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminarSolicitud'");
    }
    
    
    
    
}
