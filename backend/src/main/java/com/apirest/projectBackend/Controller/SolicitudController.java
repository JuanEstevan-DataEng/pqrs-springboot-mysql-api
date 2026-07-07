package com.apirest.projectBackend.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apirest.projectBackend.Model.SolicitudModel;
import com.apirest.projectBackend.Service.iSolicitudService;

@RestController
@RequestMapping ("/PQRSsystem/solicitud")
public class SolicitudController {
    @Autowired iSolicitudService solicitudService; 
    @PostMapping ("/crearSolicitud")
    public ResponseEntity<SolicitudModel> crearSolicitud(@RequestBody SolicitudModel solicitud){
        return new ResponseEntity<SolicitudModel>(solicitudService.guardarSolicitud(solicitud), HttpStatus.CREATED);
    }

    @GetMapping ("/listarSolicitudes")
    public ResponseEntity<List<SolicitudModel>> listarSolicitudes(){
        return new ResponseEntity<List<SolicitudModel>>(solicitudService.listarSolicitudes(), HttpStatus.OK);
    }

    @GetMapping ("/buscarSolicitud/{Id}")
    public ResponseEntity<SolicitudModel> buscarSolicitud(@PathVariable Long Id){
        return new ResponseEntity<SolicitudModel>(solicitudService.buscarSolicitudPorId(Id), HttpStatus.OK);
    }

    @PatchMapping ("/actualizarSolicitud/{Id}")
    public ResponseEntity<SolicitudModel> actualizarSolicitud(@PathVariable Long Id, @RequestBody SolicitudModel solicitud){
        return new ResponseEntity<SolicitudModel>(solicitudService.actualizarSolicitudPorId(Id, solicitud), HttpStatus.OK);
    }
 }
