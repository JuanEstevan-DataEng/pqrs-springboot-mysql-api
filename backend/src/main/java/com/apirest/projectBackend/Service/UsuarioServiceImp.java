package com.apirest.projectBackend.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.apirest.projectBackend.Exception.RecursoExistente;
import com.apirest.projectBackend.Exception.RecursoNoEncontradoException;
import com.apirest.projectBackend.Model.UsuarioModel;
import com.apirest.projectBackend.Model.Enums.TipoUsuario;
import com.apirest.projectBackend.Repository.iUsuarioRepository;

@Service
public class UsuarioServiceImp implements iUsuarioService {
    @Autowired iUsuarioRepository usuarioRepository;

    // -----------------------------
    // CREAR USUARIO
    // -----------------------------
    @Override
    public UsuarioModel guardarUsuario(UsuarioModel usuario) {


        // Estructura de control para garantizar unicidad de los atributos definidos como UNIQUE

        if(usuarioRepository.existsByTipoUsuario(usuario.getTipoUsuario()) && usuario.getTipoUsuario() == TipoUsuario.Anonimo){
            throw new RecursoExistente("El usuario de tipo '"+usuario.getTipoUsuario()+"' No puede ser creado!");
        }

        if(usuarioRepository.existsByIdUsuario(usuario.getIdUsuario())){
            throw new RecursoExistente("El usuario con id '"+usuario.getIdUsuario()+"' Ya existe!");
        }

        if(usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new RecursoExistente("El email '" +usuario.getEmail()+ "' Ya está registrado!");
        }

        if(usuarioRepository.existsByNombreUsuario(usuario.getNombreUsuario())){
            throw new RecursoExistente("El nombre de usuario '" +usuario.getNombreUsuario()+"' Ya está registrado!");
        }

        if(usuarioRepository.existsByNumDoc(usuario.getNumDoc())){
            throw new RecursoExistente("El numero de documento '"+usuario.getNumDoc()+"' Ya está registrado!");
        }

        if(usuarioRepository.existsByNumTelefono(usuario.getNumTelefono())){
            throw new RecursoExistente("El numero telefonico '"+usuario.getNumTelefono()+"' Ya existe!");
        }

        // ESTRUCTURA DE CONTROL PARA QUE LOS CAMPOS OBLIGATORIOS SEAN LLENADOS -- PROXIMAMENTE

        return usuarioRepository.save(usuario);
    }

    // -----------------------------
    // LISTAR TODOS LOS USUARIOS
    // -----------------------------

    @Override
    public List<UsuarioModel> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    // -----------------------------
    // BUSCAR USUARIOS POR ID
    // -----------------------------

    @Override
    public UsuarioModel buscarUsuarioPorId(Long Id) {
        return usuarioRepository.findById(Id).orElseThrow(()-> new RecursoNoEncontradoException(
            "El usuario con id = '"+Id+"', no fue encontrado o no existe."));
    }

    // -----------------------------
    // ACTUALIZAR USUARIOS POR ID
    // -----------------------------
    
    @Override
    public UsuarioModel actualizarUsuarioPorId(Long Id, UsuarioModel usuario) {

        // Controlamos que exista el usuario con el metodo que creamos de buscar por Id

        UsuarioModel usuarioExistente = buscarUsuarioPorId(Id);

        // Si el id no existe no saltara a la siguiente linea de codigo
        // y ese error ya lo controlamos en el metodo buscarUsuarioPorId()

        // Garantizamos que los datos proporcionados para actualizar los atributos UNICOS
        // no contengan repetidos. Esto mediante una estructura de control donde comparamos
        // con los metodos creados en el repositorio. 


        // Para el EMAIL
        if (usuario.getEmail() != null && !usuario.getEmail().equals(usuarioExistente.getEmail())) {
            if (usuarioRepository.existsByEmail(usuario.getEmail())) {

                throw new RecursoExistente("El email '"+usuario.getEmail()+"' Ya está registrado!");

                }

                usuarioExistente.setEmail(usuario.getEmail());

            }
        

        // Para el NOMBRE DE USUARIO
        if (usuario.getNombreUsuario() != null && !usuario.getNombreUsuario().equals(usuarioExistente.getEmail())) {
            if (usuarioRepository.existsByNombreUsuario(usuario.getNombreUsuario())) {

                throw new RecursoExistente("El nombre de usuario '" +usuario.getNombreUsuario()+"' Ya está registrado!");

                }

                usuarioExistente.setNombreUsuario(usuario.getNombreUsuario());

        }
        

        // Para el NUMERO DE DOCUMENTO 
        if (usuario.getNumDoc() != null && !usuario.getNumDoc().equals(usuarioExistente.getNumDoc())) {
            if (usuarioRepository.existsByNumDoc(usuario.getNumDoc())) {

                throw new RecursoExistente("El numero de documento '"+usuario.getNumDoc()+"' Ya está registrado!");

            }

                usuarioExistente.setNumDoc(usuario.getNumDoc());

        }


        // Para el NUMERO DE TELEFONO
        if (usuario.getNumTelefono() != null && !usuario.getNumTelefono().equals(usuarioExistente.getNumTelefono())) {
            if (usuarioRepository.existsByNumTelefono(usuario.getNumTelefono())) {

                throw new RecursoExistente("El numero telefonico '"+usuario.getNumTelefono()+"' Ya existe!");

            }

                usuarioExistente.setNumTelefono(usuario.getNumTelefono());

        }


        // setteamos los valores restantes que no tienen problemas con la unicidad
        // Creamos una estructura de control para que solo se actualice el objeto si el atributo no es nulo
        // Sí es nullo, permanecera igual

        if (usuario.getNombreCompleto() != null) {
            usuarioExistente.setNombreCompleto(usuario.getNombreCompleto());
        }

        if (usuario.getContraseña() != null) {
            usuarioExistente.setContraseña(usuario.getContraseña());
        }

        if (usuario.getTipoDoc() != null) {
            usuarioExistente.setTipoDoc(usuario.getTipoDoc());
        }

        if (usuario.getTipoResidencia() != null) {
            usuarioExistente.setTipoResidencia(usuario.getTipoResidencia());
        }

        if (usuario.getUbicacion() != null) {
            usuarioExistente.setUbicacion(usuario.getUbicacion());
        }

        if (usuario.getRol() != null) {
            usuarioExistente.setRol(usuario.getRol());
        }

        if (usuario.getEstado() != null) {
            usuarioExistente.setEstado(usuario.getEstado());
        } 

       //Retornamos el objeto actualizado
        return usuarioRepository.save(usuarioExistente);
        
    }
    // ------------------------------------
}
