package com.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.DTO.ErrorHandlingResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<?> ResourceNotFoundHandler(ResourceNotFoundException re) {

		return new ResponseEntity(new ErrorHandlingResponse().builder().msg("User Not Found").build(),
				HttpStatus.NOT_FOUND);
	}

	private ErrorHandlingResponse handleallerrors() {
		return new ErrorHandlingResponse().builder().msg("User Not Found").build();
	}

	@ExceptionHandler(UserAlreadyExistException.class)
	public ResponseEntity<?> UserAlreadyFound(UserAlreadyExistException ue) {

		return new ResponseEntity(new ErrorHandlingResponse().builder().msg("User Already Exist").build(),
				HttpStatus.ALREADY_REPORTED);

	}

}
