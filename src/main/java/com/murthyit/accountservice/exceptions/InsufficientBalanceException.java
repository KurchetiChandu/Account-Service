package com.murthyit.accountservice.exceptions;

public class InsufficientBalanceException  extends  RuntimeException{
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
