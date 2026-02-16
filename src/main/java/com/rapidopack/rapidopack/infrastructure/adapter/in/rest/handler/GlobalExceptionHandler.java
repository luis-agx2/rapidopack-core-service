package com.rapidopack.rapidopack.infrastructure.adapter.in.rest.handler;

import com.rapidopack.rapidopack.core.domain.exception.BusinessException;
import com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto.FieldError;
import com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto.ResponseError;
import com.rapidopack.rapidopack.infrastructure.adapter.in.rest.dto.ValidationResponseError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ResponseError> handleBusinessException(BusinessException ex) {
        ResponseError response = ResponseError.builder()
                .error(ex.getCode())
                .message(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationResponseError> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(error -> FieldError.builder()
                        .field(error.getField())
                        .error(toSnakeCase(error.getCode()))
                        .message(error.getDefaultMessage())
                        .build()
                )
                .toList();

        ValidationResponseError response = ValidationResponseError.builder()
                .error("invalid_data")
                .message("Invalid fields")
                .fields(fieldErrors)
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(response, HttpStatus.UNPROCESSABLE_CONTENT);
    }

    private String toSnakeCase(String camelCase) {
        if (camelCase == null) return null;
        return camelCase
                .replaceAll("([a-z])([A-Z])", "$1_$2")
                .toLowerCase();
    }
}
