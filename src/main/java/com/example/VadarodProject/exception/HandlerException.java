package com.example.VadarodProject.exception;

import com.example.VadarodProject.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Collections;
import java.util.List;

@ControllerAdvice
public class HandlerException {

    @ResponseBody
    @ExceptionHandler(value= MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> fieldIsEmpty(MethodArgumentNotValidException e){
        List<String> messages = Collections.emptyList();
        List<ObjectError> errors = e.getBindingResult().getAllErrors();
        messages = errors.stream().map(ObjectError::getDefaultMessage).toList();
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setCode(401);
        errorResponse.setMessages(messages);
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ResponseBody
    @ExceptionHandler(value= AuthorizationDeniedException.class)
    public ResponseEntity<ErrorResponse> deniedException(AuthorizationDeniedException e){
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setCode(501);
        errorResponse.setMessage("Отказано в доступе");
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ResponseBody
    @ExceptionHandler(value=Exception.class)
    public ResponseEntity<ErrorResponse> otherException(Exception e){
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setCode(501);
        errorResponse.setMessage("Что-то пошло не так " + "Exception class = " + Exception.class.getName() + " " + e.getMessage());
        return ResponseEntity.internalServerError().body(errorResponse);
    }

}
