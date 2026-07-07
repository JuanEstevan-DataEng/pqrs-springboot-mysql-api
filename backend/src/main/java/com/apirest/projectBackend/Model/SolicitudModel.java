package com.apirest.projectBackend.Model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.apirest.projectBackend.Model.Enums.Categoria;
import com.apirest.projectBackend.Model.Enums.Estado;
import com.apirest.projectBackend.Model.Enums.Tipo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Vamos a especificar que esta clase va a mapear una tabla en la BD

@Entity
@Table (name = "Solicitud") // Nombre de la tabla a la que referenciamos en la BD
@Data   // Para que no tengamos que escribir metodos GETTERS AND SETTERS
@AllArgsConstructor
@NoArgsConstructor


public class SolicitudModel {
    // Definimos los atributos de la clase (es decir, cada columna de la tabla)
    @Id
    @Column(name = "idSolicitud")
    private Long idSolicitud;

    @Enumerated(EnumType.STRING)
    @Column(name = "categoria", nullable = false)
    private Categoria categoria;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private Tipo tipo;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado = Estado.Radicada;

    @Column(name = "descripcion", nullable = false)
    private String descripcion;

    @Column(name = "fechaHoraCreacion", updatable = false, nullable = false)
    @CreationTimestamp // Genera automaticamente la fecha y hora al crear
    private LocalDateTime fechaHoraCreacion;

    @Column (name = "fechaUltimaActualizacion", nullable = false)
    @UpdateTimestamp // Actualiza automaticamente con cualquier modificacion de la tabla
    private LocalDateTime fechaUltimaActualizacion;


    // Simulamos la relacion Uno a Muchos entre usuario y solicitud
    @ManyToOne
    @JoinColumn (name = "idUsuario")
    private UsuarioModel usuario;

}


