package com.example.swagger.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {
     @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String,String> handleErrors(MethodArgumentNotValidException exception)
    {
       Map<String,String> map=new HashMap<>();
           map.put("error","invalid input");
            return map;
    }
    public ResponseEntity<Map<String,String>> handleNotFound(ResourceNotFoundException ex)
    {
        Map<String,String> map=new HashMap<>();
         map.put("error",ex.getMessage());
         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
    }

}
