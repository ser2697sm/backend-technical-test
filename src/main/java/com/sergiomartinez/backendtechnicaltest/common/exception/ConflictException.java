package com.sergiomartinez.backendtechnicaltest.common.exception;


/*
  Thrown when the request conflicts with the current state (e.g. duplicate email).
*/

public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }

}
