package com.sergiomartinez.backendtechnicaltest.common.exception;


/*
  Thrown when the requested resource does not exist.
*/
public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
