package com.patient_manage.demo.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
// import org.springframework.stereotype.Controller;
// import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.patient_manage.demo.error.ApiError;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

            @ExceptionHandler(MethodArgumentNotValidException.class)
            public ResponseEntity<ApiError> hadleValidationError(
                MethodArgumentNotValidException e,
                HttpServletRequest request){
            String errormessage = "";
            for(var error:e.getBindingResult().getFieldErrors()){
                errormessage += error.getField()+":" + error.getDefaultMessage() + "; ";
            }
            ApiError apiError = new ApiError(400,"Validation Error",errormessage,request.getRequestURI());
            return ResponseEntity.badRequest().body(apiError);
            }
            
            @ExceptionHandler(EmailAlreadyExist.class)
            public ResponseEntity<ApiError> handleEmailAlreadyExist(
                EmailAlreadyExist e,
                HttpServletRequest request){
                    ApiError apierror = new ApiError(409,"Email Already Exist",e.getMessage(),request.getRequestURI());
                    return ResponseEntity.status(409).body(apierror);
            }

            @ExceptionHandler(PatientNotFoundException.class)
            public ResponseEntity<ApiError> handlePatientNotFoundException(PatientNotFoundException e,
            HttpServletRequest request){
                ApiError apierror = new ApiError(404,"Patient Not Found",e.getMessage(),request.getRequestURI());
                return ResponseEntity.status(404).body(apierror);
            }
}
