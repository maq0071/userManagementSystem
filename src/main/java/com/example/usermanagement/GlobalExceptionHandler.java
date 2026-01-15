package com.example.usermanagement;



	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.ExceptionHandler;
	import org.springframework.web.bind.annotation.RestControllerAdvice;

	import java.time.LocalDateTime;
	import java.util.HashMap;
	import java.util.Map;

	@RestControllerAdvice
	public class GlobalExceptionHandler {

	    @ExceptionHandler(UserNotFoundException.class)
	    public ResponseEntity<Map<String, Object>> handleUserNotFound(UserNotFoundException ex) {

	        Map<String, Object> errorResponse = new HashMap<>();
	        errorResponse.put("timestamp", LocalDateTime.now());
	        errorResponse.put("message", ex.getMessage());
	        errorResponse.put("status", HttpStatus.NOT_FOUND.value());

	        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<Map<String, Object>> handleGlobalException(Exception ex) {

	        Map<String, Object> errorResponse = new HashMap<>();
	        errorResponse.put("timestamp", LocalDateTime.now());
	        errorResponse.put("message", "Internal Server Error");
	        errorResponse.put("details", ex.getMessage());

	        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}



