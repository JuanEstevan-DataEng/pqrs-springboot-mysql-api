package com.apirest.projectBackend.Exception;

public class RecursoNoEncontradoException extends RuntimeException {
	public RecursoNoEncontradoException(String mensaje){
		super(mensaje);
	}
}