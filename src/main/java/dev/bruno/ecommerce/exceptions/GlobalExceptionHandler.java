package dev.bruno.ecommerce.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BasketNotFoundException.class)
    public ResponseEntity<HashMap<HttpStatus, String>> handleException(BasketNotFoundException e) {
        HashMap<HttpStatus, String> map = new HashMap<>();
        map.put(HttpStatus.NOT_FOUND, e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
    }

    @ExceptionHandler(ClientAndStatusOpenException.class)
    public ResponseEntity<HashMap<HttpStatus, String>> handleException(ClientAndStatusOpenException e) {
        HashMap<HttpStatus, String> map = new HashMap<>();
        map.put(HttpStatus.BAD_REQUEST, e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(map);
    }
}
