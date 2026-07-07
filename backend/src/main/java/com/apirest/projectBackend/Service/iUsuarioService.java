package com.apirest.projectBackend.Service;

import java.util.List;

import com.apirest.projectBackend.Model.UsuarioModel;

public interface iUsuarioService {
    // Declaramos todas las operaciones CRUD

    // Metodo para CREAR un Nuevo usuario
    public UsuarioModel guardarUsuario(UsuarioModel usuario);

    // Metodo Para LISTAR todos los usuarios
    public List<UsuarioModel> listarUsuarios();

    // Metodo para BUSCAR Usuario por ID
    public UsuarioModel buscarUsuarioPorId(Long Id);

    // Metodo para ACTUALIZAR Usuario
    public UsuarioModel actualizarUsuarioPorId(Long Id, UsuarioModel usuario);

    // Metodo para DESACTIVAR Un usuario (proximamente... )
    // Puede plantearse con base en lo que se vaya requiriendo

}