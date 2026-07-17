package com.api_exmaple.exception;

import com.api_exmaple.dto.URLDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<URLDto> runTimeExceptionHandler(
            RuntimeException e,
            WebRequest request
    ){
        URLDto error=new URLDto();
        error.setMassage(e.getMessage());
        error.setUrl(request.getDescription(true));
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(RecordNotFoundException.class)
    public ResponseEntity<URLDto> recordNotFoundExceptionHandler(
            RecordNotFoundException e,
            WebRequest request
    ){
        URLDto error=new URLDto();
        error.setMassage(e.getMessage());
        error.setUrl(request.getDescription(true));
        return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
