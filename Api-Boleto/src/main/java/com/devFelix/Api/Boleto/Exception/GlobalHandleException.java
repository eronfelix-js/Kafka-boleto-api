package com.devFelix.Api.Boleto.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalHandleException {

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<Object> ApplicationException(ApplicationException exception, WebRequest request){

        var response = ErroResponse.builder()
                .erro(exception.getMessage())
                .codigo(HttpStatus.BAD_REQUEST.value())
                .timeStamp(new Date())
                .path(request.getDescription(false))
                .build();
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> MethodArgumentNotValid(MethodArgumentNotValidException exception, WebRequest request){

        var erro = exception.getFieldErrors().stream()
                .map(item -> item.getField() + " "+ item.getDefaultMessage())
                .collect(Collectors.joining());

        var response = ErroResponse.builder()
                .erro(exception.getMessage())
                .codigo(HttpStatus.BAD_REQUEST.value())
                .timeStamp(new Date())
                .path(request.getDescription(false))
                .build();
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }
}
