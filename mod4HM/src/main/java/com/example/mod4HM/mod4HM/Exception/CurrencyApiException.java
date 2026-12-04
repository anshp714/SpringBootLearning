package com.example.mod4HM.mod4HM.Exception;


public class CurrencyApiException extends RuntimeException {

    public CurrencyApiException(String message) {
        super(message);
    }

    public CurrencyApiException(
            String message,
            Throwable cause) {
        super(message, cause);
    }
}
