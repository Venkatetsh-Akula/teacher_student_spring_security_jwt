package com.ven.jsp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(NoStudentFoundException.class)
	public ResponseEntity<?> noStudentFoundException(NoStudentFoundException e){
		return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(e.getMessage());
	}
	
	@ExceptionHandler(NoTeacherFoundException.class)
	public ResponseEntity<?> noTeacherFoundException(NoTeacherFoundException e){
		return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(e.getMessage());
	}

}
