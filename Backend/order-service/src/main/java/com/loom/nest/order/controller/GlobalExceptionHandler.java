package com.loom.nest.order.controller;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.loom.nest.order.dto.order.HandlerExceptionDTO;
import com.loom.nest.order.exception.InvalidOrderException;
import com.loom.nest.order.exception.InvalidOrderItemException;
import com.loom.nest.order.exception.OrderItemNotFoundException;
import com.loom.nest.order.exception.OrderNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<HandlerExceptionDTO> handleOrderNotFoundException(OrderNotFoundException e){
        HandlerExceptionDTO error = new HandlerExceptionDTO("ORDER_NOT_FOUND", e.getMessage(), HttpStatus.NOT_FOUND.value(), new Date());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(InvalidOrderException.class)
    public ResponseEntity<HandlerExceptionDTO> handleInvalidOrderException(InvalidOrderException e){
        HandlerExceptionDTO error = new HandlerExceptionDTO("INVALID_ORDER", e.getMessage(), HttpStatus.BAD_REQUEST.value(), new Date());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(OrderItemNotFoundException.class)
    public ResponseEntity<HandlerExceptionDTO> handleOrderItemNotFoundException(OrderNotFoundException e){
        HandlerExceptionDTO error = setErrorValues("ORDER_ITEM_NOT_FOUND", e.getMessage(), HttpStatus.NOT_FOUND.value(), new Date());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(InvalidOrderItemException.class)
    public ResponseEntity<HandlerExceptionDTO> handleInvalidOrderItemException(InvalidOrderItemException e){
        HandlerExceptionDTO error = new HandlerExceptionDTO("INVALID_ORDER_ITEM", e.getMessage(), HttpStatus.BAD_REQUEST.value(), new Date());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    public HandlerExceptionDTO setErrorValues(String errorType, String errorMessage, Integer statusCode, Date date){
        return new HandlerExceptionDTO(errorType, errorMessage, statusCode, date);
    }
}
