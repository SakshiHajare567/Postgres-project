package com.example.Book.my.show.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);


    @ExceptionHandler(EmailExistException.class)
    public ResponseEntity<String> handleInvalidEmail(EmailExistException e) {
        log.error("Global exception handle called with error message "+ e.getMessage());
        e.printStackTrace();
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(MobileExistException.class)
    public ResponseEntity<String> handleInvalidMobNo (MobileExistException e){
        log.error("Global exception handle called with error message "+ e.getMessage());
        e.printStackTrace();
        return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
    }



    @ExceptionHandler(InvalidEmailException.class)
    public ResponseEntity<String>handleInvalidEmail(InvalidEmailException e){
        log.error("Global exception handle called with error message "+ e.getMessage());
        e.printStackTrace();
        return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidMobNumberException.class)
    public ResponseEntity<String>handleInvalidMobileNumber(InvalidMobNumberException e){
        log.error("Global exception handle called with error message "+ e.getMessage());
        e.printStackTrace();
        return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MovieNameExistException.class)
    public ResponseEntity<String>handleInvalidMobileNumber(MovieNameExistException e){
        log.error("Global exception handle called with error message "+ e.getMessage());
        e.printStackTrace();
        return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
    }


}
