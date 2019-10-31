package com.nisum.familyTree.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.util.*;

/**
 * Created by malik.imran on 3/31/2017.
 */
@ControllerAdvice
@RestController
public class GlobalExceptionHandler {

    @ExceptionHandler(value = ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<?> constraintViolation(ConstraintViolationException e) {
        e.printStackTrace();
        Set<ConstraintViolation<?>> violations = e.getConstraintViolations();
        String message = "";
        for (ConstraintViolation v : violations) {
            message += v.getMessage() + "\n";
        }
        return new ResponseEntity<>(message, HttpStatus.CONFLICT);

    }

    @ExceptionHandler(value = RuntimeException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<?> constraintViolation(RuntimeException e) {
        String violations = e.getMessage();
        return new ResponseEntity<>(Collections.singletonList(violations), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(value = NullPointerException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<?> constraintViolation(NullPointerException e) {
        String violations = e.getMessage();
        e.printStackTrace();
        return new ResponseEntity<>(violations, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(value = HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<?> constraintViolation(HttpMessageNotReadableException e) {
        String[] violations = e.getMostSpecificCause().getMessage().split(":");
        return new ResponseEntity<>(Collections.singletonList(violations[0]), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(value = DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map dataIntegrity(DataIntegrityViolationException e) {
        String message = e.getCause().getCause().getMessage().substring(0, 20);
        if (message.contains("ERROR: duplicate key")) {
            message = "already exist with same title.";
        }
        return Collections.singletonMap("message", message);

    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map constraintViolation(MethodArgumentNotValidException e) {
        List<FieldError> errors = e.getBindingResult().getFieldErrors();
        List<String> listofErrors = new ArrayList<>();
        for (FieldError fieldError : errors) {
            listofErrors.add(fieldError.getDefaultMessage() + "\n");
        }
        return Collections.singletonMap("message", listofErrors);
    }

    @ExceptionHandler(value = UserValidationException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<?> nullPointerException(NullPointerException e) {
        return new ResponseEntity<>("User Validation Exception.", HttpStatus.NOT_FOUND);
    }

}
