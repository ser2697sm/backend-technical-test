package com.sergiomartinez.backendtechnicaltest.common.exception;

/*
  Thrown when the request data is invalid
*/

public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
