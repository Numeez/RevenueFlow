package com.numeez.revenueflow.exception;

public class UserAlreadyExistsException extends  RuntimeException{
    public UserAlreadyExistsException(String username){
        super("user with "+username+" already exists");
    }
}
