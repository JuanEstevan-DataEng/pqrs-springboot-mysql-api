package com.apirest.projectBackend.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apirest.projectBackend.Exception.RecursoNoEspecificado;
import com.apirest.projectBackend.Model.EvidenciaModel;
import com.apirest.projectBackend.Service.iEvidenciaService;

@RestController
@RequestMapping ("/PQRSsystem/evidencia")
public class EvidenciaController {
    @Autowired iEvidenciaService evidenciaService;

    // CREAR EVIDENCIA
    @PostMapping("/adjuntarEvidencia")
    public ResponseEntity<EvidenciaModel> crearEvidencia(@RequestBody EvidenciaModel evidencia){
        return new ResponseEntity<>(evidenciaService.guardarEvidencia(evidencia), HttpStatus.CREATED);
    }

    //  LISTAR EVIDENCIAS
    @GetMapping("/listarEvidencias")
    public ResponseEntity<List<EvidenciaModel>> listarEvidencias(){
        return new ResponseEntity<List<EvidenciaModel>>(evidenciaService.listarEvidencias(), HttpStatus.OK);
    }

    // BUSCAR EVIDENCIAS
    @GetMapping("/buscarEvidencia/{Id}")
    public ResponseEntity<EvidenciaModel> buscarEvidencia(@PathVariable Long Id){
        return new ResponseEntity<EvidenciaModel>(evidenciaService.buscarEvidencia(Id), HttpStatus.OK);
    }

    // BUSCAR SOLICITUD CON EVIDENCIAS
    @GetMapping("/buscarSolicitudConEvidencia/{Id}")
    public ResponseEntity<List<EvidenciaModel>> evidenciaPorSolicitud(@PathVariable Long Id){
        return new ResponseEntity<List<EvidenciaModel>>(evidenciaService.evidenciaPorSolicitud(Id), HttpStatus.OK);
    }

    // ACTUALIZAR EVIDENCIA 
    @PatchMapping("/actualizarEvidencia/{Id}")
    public ResponseEntity<EvidenciaModel> actualizarEvidencia(@PathVariable Long Id, @RequestBody EvidenciaModel evidencia){
        return new ResponseEntity<EvidenciaModel>(evidenciaService.actualizarEvidencia(Id, evidencia), HttpStatus.OK);
    }

    // ELIMINAR EVIDENCIA
    @DeleteMapping("/eliminarEvidencia/{Id}")
    public ResponseEntity<Void> eliminarEvidencia(@PathVariable Long Id){
        evidenciaService.eliminarEvidencia(Id);
        return ResponseEntity.noContent().build();
    }
}
