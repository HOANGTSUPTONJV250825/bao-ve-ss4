package com.example.tsuptonjv250825_md04_phamvanhoang.exception;

import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.FieldErrorResponse;
import com.example.tsuptonjv250825_md04_phamvanhoang.dto.response.responseWrapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


import java.util.List;


@ControllerAdvice
public class GlobalHandleException {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){
        List<FieldErrorResponse> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new FieldErrorResponse(
                        error.getField(),
                        error.getDefaultMessage()
                ))
                .toList();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseWrapper.error(errors,"du lieu dau vao khong hop le",HttpStatus.BAD_REQUEST.value()));

    }

    @ExceptionHandler(HttpConflict.class)
    public ResponseEntity<?> handleHttpConflict(HttpConflict ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(responseWrapper.error(ex.getMessage(),"du lieu dau vao khong hop le",HttpStatus.CONFLICT.value()));

    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<?> handleEntityNotFoundException(EntityNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseWrapper.error(ex.getMessage(),"du lieu dau vao khong hop le", HttpStatus.NOT_FOUND.value()));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> handleRuntimeException(RuntimeException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseWrapper.error(ex.getMessage(),"du lieu dau vao khong hop le", HttpStatus.BAD_REQUEST.value()));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<?> DataIntegrityViolationException(DataIntegrityViolationException ex){
        List<FieldErrorResponse> errors = List.of(
                new FieldErrorResponse("database", "du lieu vi pham rang buoc trong database")
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseWrapper.error(errors,"du lieu dau vao khong hop le",HttpStatus.BAD_REQUEST.value()));

    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex){
        List<String> errors = List.of("gia tri enum khong hop le");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseWrapper.error(errors,"du lieu dau vao khong hop le",HttpStatus.BAD_REQUEST.value()));

    }
}
