package com.workintech.s18d1.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BurgerException.class)
    public ResponseEntity<BurgerErrorResponse> handleBurgerException(BurgerException burgerException) {

        BurgerErrorResponse burgerErrorResponse =
                new BurgerErrorResponse(burgerException.getMessage());

        ResponseEntity<BurgerErrorResponse> responseEntity =
                new ResponseEntity<>(
                        burgerErrorResponse,
                        burgerException.getHttpStatus()
                );

        return responseEntity;
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<BurgerErrorResponse> handleGenericException(RuntimeException runtimeException) {

        BurgerErrorResponse burgerErrorResponse =
                new BurgerErrorResponse(runtimeException.getMessage());

        ResponseEntity<BurgerErrorResponse> responseEntity =
                new ResponseEntity<>(
                        burgerErrorResponse,
                        HttpStatus.INTERNAL_SERVER_ERROR
                );

        return responseEntity;
    }
}
