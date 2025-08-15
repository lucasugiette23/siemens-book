package org.example.siemensbook.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND) // Retorna 404 automaticamente
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
