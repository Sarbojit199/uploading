package com.in.cafe.exception;

public class AccountDeactivatedException extends RuntimeException{

    public AccountDeactivatedException(String message) {
        super(message);
    }
}
