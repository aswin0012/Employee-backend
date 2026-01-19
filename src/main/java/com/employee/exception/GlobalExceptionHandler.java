package com.employee.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.employee.util.ErrorStructure;

@ControllerAdvice
public class GlobalExceptionHandler {

	
	
	@ExceptionHandler(exception = EmployeeNotFoundException.class)
	
	public ResponseEntity<ErrorStructure> exceptionhandler(EmployeeNotFoundException emp){
		
		
		ErrorStructure e=new ErrorStructure();
		e.setMessage("Employee Not Found");
		e.setRootcause(e.getMessage());
		e.setStatus(HttpStatus.NOT_FOUND.value());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e);
	}
}
