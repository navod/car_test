package com.eyepax.rentalvehicle.advicer;

import com.eyepax.rentalvehicle.exception.BadRequestException;
import com.eyepax.rentalvehicle.exception.NotFoundException;
import com.eyepax.rentalvehicle.util.StandardResponse;
import org.springframework.core.convert.ConversionFailedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppWideExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<StandardResponse> handleNotFound(NotFoundException ex) {
        StandardResponse rs = new StandardResponse(404, "Not Found", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rs);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<StandardResponse> handleBadRequest(BadRequestException ex) {
        StandardResponse rs = new StandardResponse(400, "Bad Request", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(rs);
    }

    @ExceptionHandler({RuntimeException.class})
    public ResponseEntity<StandardResponse> handleException(RuntimeException ex){
        StandardResponse rs = new StandardResponse(500, "Error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(rs);
    }

    @ExceptionHandler({StackOverflowError.class})
    public ResponseEntity<StandardResponse> handleStackOverFlowException(StackOverflowError error){
        StandardResponse rs = new StandardResponse(500, "Error", null);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(rs);
    }

    @ExceptionHandler({ConversionFailedException.class})
    public ResponseEntity<StandardResponse> handleConversionFailedException(ConversionFailedException error){
        StandardResponse rs = new StandardResponse(400, "Bad Request", null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(rs);
    }
}