package com.spring.BlogApp.exception;

import com.spring.BlogApp.model.ResponseModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserException.class)
    public ResponseEntity<ResponseModel> handleUserException(UserException userException) {
       return ResponseEntity
               .status(HttpStatus.NOT_FOUND)
                .body(ResponseModel
                          .builder()
                          .status("failure")
                          .error(userException.getMessage())
                          .build());
    }

    @ExceptionHandler(CategoryException.class)
    public ResponseEntity<ResponseModel> handleCategoryException(CategoryException exception) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ResponseModel
                        .builder()
                        .status("failure")
                        .error(exception.getMessage())
                        .build());
    }

    @ExceptionHandler(PostException.class)
    public ResponseEntity<ResponseModel> handlePostException(PostException exception) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ResponseModel
                        .builder()
                        .status("failure")
                        .error(exception.getMessage())
                        .build());
    }



    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseModel> methodArgumentHandlerexception(MethodArgumentNotValidException exception) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ResponseModel
                        .builder()
                        .status("failure")
                        .error(exception.getBindingResult().getFieldError().getDefaultMessage())
                        .build());
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ResponseModel> handleGenericException(RuntimeException exception) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ResponseModel
                        .builder()
                        .status("failure")
                        .error(exception.getMessage())
                        .build());
    }
}
