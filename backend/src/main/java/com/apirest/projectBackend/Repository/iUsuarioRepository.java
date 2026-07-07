package com.apirest.projectBackend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apirest.projectBackend.Model.UsuarioModel;
import com.apirest.projectBackend.Model.Enums.TipoUsuario;

public interface iUsuarioRepository extends JpaRepository<UsuarioModel, Long> {

// Indicamos que esta interface extiende del repositorio Jpa que utilizamos para la persistencia de datos

    /*  
    Definimos los siguientes metodos abstractos los cuales crean internamente una consulta.
    Spring genera automaticamente la implementacion de estos metodos en el inicio de la 
    Aplicacion. existsBy ya está definido dentro del repositorio de Spring Data JPA.
    
    Los metodos existBy[Atributo] devulven "true" o "false" por medio de una consulta dentro de
    la base de datos. Por ejemplo existByIdUsuario(Long Id) Recibe un Id de y retorna "true" si 
    existe y "false" en caso contrario. Es util para hacer verifiicaciones y capturas de errores.

    Se definen principalmente para atributos unicos o para tipos de ocurrencias que solo se pueden dar
    una vez (Ejemplo tipoUsuario = Anonimo solo puede existir una vez). 
    */

    boolean existsByIdUsuario(Long idUsuario); 
    boolean existsByEmail(String email);
    boolean existsByNombreUsuario(String nombreUsuario);
    boolean existsByNumDoc(Long numDoc);
    boolean existsByNumTelefono(Long numTelefono);
    boolean existsByTipoUsuario(TipoUsuario tipoUsuario);
    
    // Aqui implementamos consultas especificas.
    
}
