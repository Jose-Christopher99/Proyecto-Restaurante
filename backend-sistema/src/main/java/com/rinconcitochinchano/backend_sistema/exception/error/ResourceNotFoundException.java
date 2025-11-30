package com.rinconcitochinchano.backend_sistema.exception.error;

public class ResourceNotFoundException extends RuntimeException{
    private String message;
    public ResourceNotFoundException(String message){
        super(message);
        this.message=message;
    }
}
