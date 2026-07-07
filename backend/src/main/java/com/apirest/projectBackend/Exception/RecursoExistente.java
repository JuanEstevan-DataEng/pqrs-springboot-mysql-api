package com.apirest.projectBackend.Exception;

public class RecursoExistente extends RuntimeException {
    public RecursoExistente(String mensaje){
        super(mensaje);
    }
}
