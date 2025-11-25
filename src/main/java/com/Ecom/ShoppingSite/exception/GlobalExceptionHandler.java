package com.Ecom.ShoppingSite.exception;

import com.Ecom.ShoppingSite.dto.ApiResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ApiResponse> handleNotFound(NoHandlerFoundException ex) {
        ApiResponse response = new ApiResponse(
                false,
                -1,
                "Access denied for this url",
                null,
                null);
        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleException(Exception ex) {

        ApiResponse response = ApiResponse.builder()
                .hasError(true)
                .errorCode(1000)
                .message("Something went wrong")
                .debugMessage(ex.getMessage())
                .response(null)
                .build();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {

        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + " : " + error.getDefaultMessage())
                .findFirst()
                .orElse("Invalid data");

        String errorMsg = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .findFirst()
                .orElse("Invalid data");

        ApiResponse response = ApiResponse.builder()
                .hasError(true)
                .errorCode(1001)
                .message(errorMsg)
                .debugMessage(null)
                .response(null)
                .build();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse> handleConstraintViolation(DataIntegrityViolationException ex) {

        String clientMessage = "Duplicate value already exists";
        String fullDebugMessage = ex.getRootCause() != null ? ex.getRootCause().getMessage() : ex.getMessage();

        if (fullDebugMessage.toLowerCase().contains("username")) {
            clientMessage = "Username already exists";
        } else if (fullDebugMessage.toLowerCase().contains("email")) {
            clientMessage = "Email already exists";
        } else if (fullDebugMessage.toLowerCase().contains("phone")) {
            clientMessage = "Phone number already exists";
        }

        ApiResponse response = ApiResponse.builder()
                .hasError(true)
                .errorCode(1002)
                .message(clientMessage)
                .debugMessage(fullDebugMessage)
                .response(null)
                .build();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
