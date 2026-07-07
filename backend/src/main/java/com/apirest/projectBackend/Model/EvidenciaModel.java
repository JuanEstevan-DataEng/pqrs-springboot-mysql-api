package com.apirest.projectBackend.Model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.apirest.projectBackend.Model.Enums.TipoEvidencia;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Especificamos que se va a mapear una tabla de la BD
@Entity
@Table(name = "Evidencia") // Nombre de la tabla en la BD
@Data
@AllArgsConstructor
@NoArgsConstructor

public class EvidenciaModel {
    // Definimos cada atributo que contiene la tabla en la BD
    @Id
    @Column(name = "idEvidencia")
    public Long idEvidencia;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipoEvidencia", nullable = false)
    public TipoEvidencia tipoEvidencia; 

    @Column(name = "descripcion")
    public String descripcion; 

    @Column(name = "fechaHoraCarga", updatable = false, nullable = false)
    @CreationTimestamp
    public LocalDateTime fechaHoraCarga;

    // Vamos a simular la relacion Uno a Uno entre Solicitud-Evidencia

    @OneToOne
    @JoinColumn (name = "idSolicitud")
    private SolicitudModel solicitud;

}
