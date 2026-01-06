package com.nm068.workshop.services.exceptions;

// RuntimeException = erro que pode acontecer em execução
public class ResourceNotFoundException extends RuntimeException {

    // construtor: você passa um id, e ele monta a mensagem
    public ResourceNotFoundException(Object id) {
        super("Resource not found. Id: " + id);
    }
}
