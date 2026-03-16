package com.om.Online_Grocery.exception;

public class ResourceNotFoundException extends RuntimeException{
  public   ResourceNotFoundException(String message){
        super(message);
    }
}
