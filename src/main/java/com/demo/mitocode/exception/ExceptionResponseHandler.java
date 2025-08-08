package com.demo.mitocode.exception;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
@RestController
public class ExceptionResponseHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Object> handleAllExceptions(Exception ex, WebRequest request) {

		String mensajeError = ex.getMessage() != null ? ex.getMessage()
				: "Ocurrió un error interno en el servidor, contacte al administrador del sistema.";

		ExceptionResponse responseEx = new ExceptionResponse(LocalDateTime.now(), mensajeError,
				request.getDescription(false));

		return new ResponseEntity<>(responseEx, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
			HttpHeaders headers, HttpStatusCode status, WebRequest request) {

		String errores = ex.getBindingResult().getAllErrors().stream().map(error -> {
			if (error instanceof FieldError fieldError) {
				return fieldError.getDefaultMessage();
			} else {
				return error.getDefaultMessage();
			}
		}).collect(Collectors.joining(", "));

		ExceptionResponse responseEx = new ExceptionResponse(LocalDateTime.now(), errores,
				request.getDescription(false));

		return new ResponseEntity<>(responseEx, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(ModelNotFoundException.class)
	public ResponseEntity<ExceptionResponse> manageModelExceptionNotFound(ModelNotFoundException ex,
			WebRequest request) {

		ExceptionResponse responseEx = new ExceptionResponse(LocalDateTime.now(), ex.getMessage(),
				request.getDescription(false));

		return new ResponseEntity<ExceptionResponse>(responseEx, HttpStatus.NOT_FOUND);

	}

}
