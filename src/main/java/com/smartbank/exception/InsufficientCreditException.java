package com.smartbank.exception;

public class InsufficientCreditException extends SmartBankException {
    public InsufficientCreditException(String message) {
        super(message);
    }
}
