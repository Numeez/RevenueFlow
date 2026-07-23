package com.numeez.revenueflow.exception;

public class InvalidPasswordException extends  RuntimeException{
    public InvalidPasswordException(){
        super("Invalid password");
    }
}
