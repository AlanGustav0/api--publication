package com.circuit.publication.handler;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.circuit.publication.domain.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handlerMethodException(Exception exception, HttpServletRequest httpServletRequest){
        ErrorResponse error = ErrorResponse.builder()
                .timeStamp(System.currentTimeMillis())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message(exception.getMessage())
                .path(httpServletRequest.getRequestURI())
                .build();

        //log.error("[ERROR] paylod={}",error,exception);
        return ResponseEntity.internalServerError().body(error);

    }
}
