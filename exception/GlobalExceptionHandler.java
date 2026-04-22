package com.example.Taskflow.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<?> handleRuntimeException(RuntimeException ex){
		return  new ResponseEntity(
				new ErrorResponse(ex.getMessage()),
				HttpStatus.BAD_REQUEST
				);
		
	}
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleException(Exception e){
		return new ResponseEntity(
				new ErrorResponse("something went wrong"),
				HttpStatus.INTERNAL_SERVER_ERROR
				);
	}
}
