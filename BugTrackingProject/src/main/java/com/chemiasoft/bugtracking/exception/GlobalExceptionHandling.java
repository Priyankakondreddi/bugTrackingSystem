package com.chemiasoft.bugtracking.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.chemiasoft.bugtracking.errorResponseDto.ErrorResponseDto;
import com.chemiasoft.bugtracking.utility.StatusCodes;

@RestControllerAdvice
public class GlobalExceptionHandling {

    @ExceptionHandler(IncorrectPasswordException.class)
    public ResponseEntity<ErrorResponseDto> handleIncorrectPasswordException(IncorrectPasswordException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponseDto(e.getMessage(), HttpStatus.BAD_REQUEST.value(), StatusCodes.FAILED));
    }

    @ExceptionHandler(InvalidDetailsException.class)
    public ResponseEntity<ErrorResponseDto> handleInvalidDetailsException(InvalidDetailsException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponseDto(e.getMessage(), HttpStatus.BAD_REQUEST.value(), StatusCodes.FAILED));
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleEntityNotFoundException(EntityNotFoundException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponseDto(e.getMessage(), HttpStatus.NOT_FOUND.value(), StatusCodes.FAILED));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDto> handleIllegalArgumentException(IllegalArgumentException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponseDto(e.getMessage(), HttpStatus.BAD_REQUEST.value(), StatusCodes.FAILED));
    }

    @ExceptionHandler(BadResponseException.class)
    public ResponseEntity<ErrorResponseDto> handleBadResponseException(BadResponseException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponseDto(e.getMessage(), HttpStatus.BAD_REQUEST.value(), StatusCodes.FAILED));
    }
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleResourceNotFoundException(ResourceNotFoundException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponseDto(e.getMessage(), HttpStatus.NOT_FOUND.value(), StatusCodes.FAILED));
    }
    
    @ExceptionHandler(InvalidStateException.class)
    public ResponseEntity<ErrorResponseDto> handleInvalidStateException(InvalidStateException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponseDto(e.getMessage(), HttpStatus.NOT_FOUND.value(), StatusCodes.FAILED));
    }
    
}