package com.test.eams.attendance_service.exception;

import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.method.MethodValidationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(AttendanceAlreadyMarkedException.class)
	public ResponseEntity<String> handleAttendanceAlreadyMarked(AttendanceAlreadyMarkedException ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
	}
	
	@ExceptionHandler(AttendanceNotFoundException.class)
	public ResponseEntity<String> handleAttendanceNotFound(AttendanceNotFoundException ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());	
	}
	
	
	@ExceptionHandler(AttendanceAlreadyCheckedoutException.class)
	public ResponseEntity<String> handleAttendanceAlreadyCheckedout(AttendanceAlreadyCheckedoutException ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());	
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<HashMap<String,String>> handleValidationException(MethodArgumentNotValidException ex){
		HashMap<String,String> hmap = new HashMap<>();
		ex.getBindingResult().getFieldErrors().forEach(error-> hmap.put(error.getField(),
				error.getDefaultMessage()));
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(hmap);
	}
}
