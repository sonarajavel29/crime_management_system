package com.cms.config;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.cms.dto.response.ErrorMessageDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.cms.exception.ResourceNotFoundException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice

public class GlobalExceptionHandler {


    private Logger logger =  LoggerFactory.getLogger("GlobalExceptionHandler.java");
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e
    ){

        logger.info("Calling MethodArgumentNotValidException");
        BindingResult result =  e.getBindingResult();
        List<FieldError> list =  result.getFieldErrors();
        Map<String, String> map = new HashMap<>();
        list.forEach(err->{
            map.put(err.getField(), err.getDefaultMessage());
        });
        logger.error("Request failed validation");
        logger.info("Validation Rules defined in DTO in package com.springboot.ecom.dto.request");
        return ResponseEntity
                .badRequest()
                .body(map);

    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorMessageDto> handleResourceNotFoundException(
            ResourceNotFoundException e
    ){
        return ResponseEntity
                .badRequest()
                .body(new ErrorMessageDto(e.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorMessageDto> handleIllegalArgumentException(
            IllegalArgumentException e
    ){
        return ResponseEntity
                .badRequest()
                .body(new ErrorMessageDto(e.getMessage()));
    }

}
