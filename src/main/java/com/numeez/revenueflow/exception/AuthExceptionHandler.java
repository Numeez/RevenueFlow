package com.numeez.revenueflow.exception;

import com.numeez.revenueflow.dto.response.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.support.HttpRequestHandlerServlet;

@RestControllerAdvice
public class AuthExceptionHandler {
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse>HandlerUserAlreadyExistsException(UserAlreadyExistsException exception, HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ErrorResponse.builder()
                        .path(request.getRequestURI())
                        .message(exception.getMessage())
                        .status(HttpStatus.CONFLICT.value())
                .build());

    }
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse>HandlerUserNotFoundException(UserNotFoundException exception,HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ErrorResponse.builder()
                .path(request.getRequestURI())
                .message(exception.getMessage())
                .status(HttpStatus.BAD_REQUEST.value())
                .build());

    }

    @ExceptionHandler(InvalidPasswordException.class)
    public ResponseEntity<ErrorResponse>HandlerInvalidPasswordException(InvalidPasswordException exception,HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(ErrorResponse.builder()
                .path(request.getRequestURI())
                .message(exception.getMessage())
                .status(HttpStatus.NOT_ACCEPTABLE.value())
                .build());

    }
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUsernameNotFound(
            UsernameNotFoundException exception,
            HttpServletRequest request) {

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(ErrorResponse.builder()
                        .status(HttpStatus.UNAUTHORIZED.value())
                        .error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
                        .message("Invalid username or password")
                        .path(request.getRequestURI())
                        .build());
    }
}
