package com.mdwairy.system.exception;

import com.auth0.jwt.exceptions.JWTDecodeException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.validation.ConstraintViolationException;

import static java.lang.System.currentTimeMillis;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private final AppErrorResponse errorResponse = new AppErrorResponse();

    @ExceptionHandler(value = {UsernameNotFoundException.class})
    public ResponseEntity<Object> userDoesNotExistsExceptionHandler(UsernameNotFoundException e) {
        errorResponse.setStatus(NOT_FOUND.value());
        errorResponse.setMessage(e.getMessage());
        errorResponse.setTimestamp(currentTimeMillis());
        return new ResponseEntity<>(errorResponse, NOT_FOUND);
    }

    @ExceptionHandler(value = {JWTException.class})
    public ResponseEntity<Object> jwtException(JWTException e) {
        errorResponse.setStatus(BAD_REQUEST.value());
        errorResponse.setMessage(e.getMessage());
        errorResponse.setTimestamp(currentTimeMillis());
        return new ResponseEntity<>(errorResponse, BAD_REQUEST);
    }

    @ExceptionHandler(value = {InvalidJsonKeyException.class, InvalidJsonValueException.class})
    public ResponseEntity<Object> invalidJsonKeyExceptionHandler(RuntimeException e) {
        errorResponse.setStatus(BAD_REQUEST.value());
        errorResponse.setMessage(e.getMessage());
        errorResponse.setTimestamp(currentTimeMillis());
        return new ResponseEntity<>(errorResponse, BAD_REQUEST);
    }

    @ExceptionHandler(value = {ResourceNotFoundException.class})
    public ResponseEntity<Object> notFoundExceptionHandler(ResourceNotFoundException e) {
        errorResponse.setStatus(NOT_FOUND.value());
        errorResponse.setMessage(e.getMessage());
        errorResponse.setTimestamp(currentTimeMillis());
        return new ResponseEntity<>(errorResponse, NOT_FOUND);
    }

    @ExceptionHandler(value = {HttpMessageNotReadableException.class})
    public ResponseEntity<Object> httpMessageNotReadableExceptionHandler(HttpMessageNotReadableException e) {
        errorResponse.setMessage("Invalid HTTP message format");
        errorResponse.setTimestamp(currentTimeMillis());
        errorResponse.setStatus(BAD_REQUEST.value());
        return new ResponseEntity<>(errorResponse, BAD_REQUEST);
    }

    @ExceptionHandler(value = {HttpRequestMethodNotSupportedException.class, ConstraintViolationException.class})
    public ResponseEntity<Object> httpRequestMethodNotSupportedExceptionHandler(RuntimeException e) {
        errorResponse.setMessage(e.getMessage());
        errorResponse.setTimestamp(currentTimeMillis());
        errorResponse.setStatus(BAD_REQUEST.value());
        return new ResponseEntity<>(errorResponse, BAD_REQUEST);
    }

}
