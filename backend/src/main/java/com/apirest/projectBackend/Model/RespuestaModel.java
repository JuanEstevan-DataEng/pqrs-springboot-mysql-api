package com.apirest.projectBackend.Model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Especificamos que se va a mapear una tabla de la BD

@Entity
@Table(name = "Respuesta")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class RespuestaModel {

    // Mapeo de los atributos

    @Id
    @Column(name = "idRespuesta")
    private Long idRespuesta;

    @Column(name = "comentario", nullable = false)
    private String comentario;

    @Column(name = "puntuacion")
    private Integer puntuacion;

    @Column(name = "oficio")
    private String oficio;

    @CreationTimestamp
    @Column(name = "fechaRespuesta", updatable = false, nullable = false)
    private LocalDateTime fechaRespuesta;

    @ManyToOne
    @JoinColumn(name = "idUsuario")
    private UsuarioModel usuario;

    @ManyToOne
    @JoinColumn(name = "idSolicitud")
    private SolicitudModel solicitud;

    @ManyToOne
    @JoinColumn(name = "idReplica", nullable = true)
    private RespuestaModel replica;

}
