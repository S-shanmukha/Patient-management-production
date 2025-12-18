package com.patient_manage.demo.exception;

public class EmailAlreadyExist extends RuntimeException{
    
    public EmailAlreadyExist(String message){
        super(message);
    }
    
}
