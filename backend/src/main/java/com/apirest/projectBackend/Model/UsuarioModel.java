package com.apirest.projectBackend.Model;


import com.apirest.projectBackend.Model.Enums.EstadoUsuario;
import com.apirest.projectBackend.Model.Enums.RolUsuario;
import com.apirest.projectBackend.Model.Enums.TipoDocUsuario;
import com.apirest.projectBackend.Model.Enums.TipoResidenciaUsuario;
import com.apirest.projectBackend.Model.Enums.TipoUsuario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Vamos a especificar que esta clase va a mapear una tabla en la BD

@Entity
@Table (name = "Usuario", // Nombre de la tabla a la que hacemos referencia en la BD
uniqueConstraints = {

        /*
        ¡NOTA IMPORTANTE!

        Algunas etiquetas utilizadas sirven para la autogeneracion de la BD, pero 
        teniendo en cuenta que ya la generamos, sirven para darle mayor legibilidad al 
        codigo y ayuda a la compilacion, ya que las validaciones se hacen desde el backend
        y nos permite capturar los errores sin esperar a que se presenten en la BD. 

        algunas como @Column, @UniqueConstrait, @Enumerated no son estrictamente obligatorias
        dado que generamos la BD manualmente. Demás etiquetas si son obligatorias para el
        funcionamiento del codigo. 
        */

        // La etiqueta "@UniqueConstrait" marca a las columnas definidas como "Unicas"
        // No es obligatoria. 
        @UniqueConstraint(name = "nombreUsuario_UNIQUE", columnNames = {"email"}),
        @UniqueConstraint(name = "numDoc_UNIQUE", columnNames = {"nombreUsuario"}),
        @UniqueConstraint(name = "email_UNIQUE", columnNames = {"numDoc"}),
        @UniqueConstraint(name = "numTelefono_UNIQUE", columnNames = {"numTelefono"})
    })

@Data // Genera automaticamente los metodos GETTERS AND SETTERS
@AllArgsConstructor // Genera un constructor con todos los Argumentos
@NoArgsConstructor // Genera un constructor sin argumentos

public class UsuarioModel {
    // Se mapean los atributos de la tabla Usuario

    @Id // Etiqueta para el identificador unico, es obligatoria!
    @Column(name = "idUsuario") // permite poner restricciones de nombres, nulos etc. No es obligatoria
    private Long idUsuario;

    @Enumerated(EnumType.STRING) // permite identificar el tipo de ENUM al que se hace referencia. No es obligatorio
    @Column(name = "tipoUsuario", nullable = false) 
    private TipoUsuario tipoUsuario;

    @Column(name = "nombreUsuario", nullable = false, unique = true)
    private String nombreUsuario;

    @Column(name = "nombreCompleto")
    private String nombreCompleto;

    @Column(name = "contraseña")
    private String contraseña;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipoDoc")
    private TipoDocUsuario tipoDoc;

    @Column(name = "numDoc")
    private Long numDoc;

    @Column(name = "email")
    private String email;

    @Column(name = "numTelefono", unique = true)
    private Long numTelefono;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipoResidencia")
    private TipoResidenciaUsuario tipoResidencia;

    @Column(name = "ubicacion")
    private String ubicacion;

    @Enumerated(EnumType.STRING)
    @Column(name = "rol")
    private RolUsuario rol;

    @Enumerated(EnumType.STRING)
    @Column(name = "estadoUsuario", nullable = false)

    // Para asignar un valor como DEFAULT a una columna, debemos indicarlo desde la definicion de la columna. 
    // De esta manera, al no pasarle valor en el atributo se pondra el valor por defecto. 
    
    private EstadoUsuario estado = EstadoUsuario.Activo; 
}
