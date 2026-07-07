package com.apirest.projectBackend.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apirest.projectBackend.Model.RespuestaModel;
import com.apirest.projectBackend.Service.iRespuestaService;

@RestController
@RequestMapping ("/PQRSsystem/respuesta")
public class RespuestaController {
    @Autowired iRespuestaService respuestaService;

    // BUSCAR POR ID
    @GetMapping ("/buscarRespuesta/{Id}")
    public ResponseEntity<RespuestaModel> buscarRespuesta(@PathVariable Long Id){
        return new ResponseEntity<RespuestaModel>(respuestaService.buscarRespuestaPorId(Id),HttpStatus.OK);
    }

    // CREAR RESPUESTA
    @PostMapping("/adjuntarRespuesta")
    public ResponseEntity<RespuestaModel> crearRespuesta(@RequestBody RespuestaModel respuesta){
        return new ResponseEntity<RespuestaModel>(respuestaService.crearRespuesta(respuesta), HttpStatus.CREATED);
    }

    // LISTAR TODAS LAS RESPUESTAS/REPLICAS
    @GetMapping("/listarRespuestas")
    public ResponseEntity<List<RespuestaModel>> listaRespuestas(){
        return new ResponseEntity<List<RespuestaModel>>(respuestaService.listarRespuestas(), HttpStatus.OK);
    }

    // RESPUESTAS POR SOLICITUD
    @GetMapping("/respuestasPorSolicitud/{Id}")
    public ResponseEntity<List<RespuestaModel>> respuestasPorSolicitud(@PathVariable Long Id){
        return new ResponseEntity<List<RespuestaModel>>(respuestaService.respuestasPorSolicitud(Id), HttpStatus.OK);
    }   
}
