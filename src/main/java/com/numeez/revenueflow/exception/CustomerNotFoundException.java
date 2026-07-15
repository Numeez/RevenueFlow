package com.numeez.revenueflow.exception;

import java.util.UUID;


public class CustomerNotFoundException extends RuntimeException{
    public CustomerNotFoundException(UUID id){
        super("Customer with id '" + id + "' is not present.");

    }
}
