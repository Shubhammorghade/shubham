package com.java.exception;

import com.java.dto.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class GlobelExceptionHandlar {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> globelExceptionHandler(Exception e, WebRequest request){

        ErrorDto dto = new ErrorDto(new Date(),e.toString(),request.getDescription(false));
        return new ResponseEntity<>(dto, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ResourceNotFoundEception.class)
    public ResponseEntity<ErrorDto> resourceNotFoundEceptionHandle(ResourceNotFoundEception e, WebRequest request){

        ErrorDto dto = new ErrorDto(new Date(),e.toString(),request.getDescription(false));
        return new ResponseEntity<>(dto, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
