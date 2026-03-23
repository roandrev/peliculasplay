package com.curse.movie_play.web.exception;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.curse.movie_play.domain.exception.MovieAlredyExistsException;

public class RestExceptionHandler {

    @ExceptionHandler(MovieAlredyExistsException.class)
    public ResponseEntity<Error> handleException(MovieAlredyExistsException ex) {
        Error error= new Error("movie-already-exists", ex.getMessage());
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<Error>> handleException(MethodArgumentNotValidException ex)
    {
        List<Error> errors= new ArrayList<>();

        ex.getBindingResult().getFieldErrors().forEach(error->{errors.add(
            new Error(error.getField(), error.getDefaultMessage())
        );});
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Error> handleException(Exception ex) {
        Error error= new Error("unknown-error", ex.getMessage());
        return ResponseEntity.badRequest().body(error);
    }
}
