package com.apirest.projectBackend.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apirest.projectBackend.Model.UsuarioModel;
import com.apirest.projectBackend.Service.iUsuarioService;

import jakarta.persistence.Id;

@RestController
@RequestMapping ("/PQRSsystem/usuario")
public class UsuarioController {
    @Autowired iUsuarioService usuarioService;
    @PostMapping ("/agregarUsuario")
    public ResponseEntity <UsuarioModel> guardarUsuario(@RequestBody UsuarioModel usuario){
        return new ResponseEntity<UsuarioModel>(usuarioService.guardarUsuario(usuario),HttpStatus.CREATED);
    }

    @GetMapping ("/listarUsuarios")
    public ResponseEntity <List<UsuarioModel>> listarCategoria(){
        return new ResponseEntity<List<UsuarioModel>>(usuarioService.listarUsuarios(),HttpStatus.OK);
    }

    @GetMapping ("/buscarPorId/{Id}")
    public ResponseEntity<UsuarioModel> buscarUsuarioPorId(@PathVariable Long Id){
        return new ResponseEntity<UsuarioModel>(usuarioService.buscarUsuarioPorId(Id),HttpStatus.OK);
    }

    @PatchMapping ("/actualizarPorId/{Id}")
    public ResponseEntity<UsuarioModel> actualizarUsuarioPorId (@PathVariable Long Id, @RequestBody UsuarioModel usuario){
        return new ResponseEntity<UsuarioModel>(usuarioService.actualizarUsuarioPorId(Id, usuario), HttpStatus.OK);
    }
}
