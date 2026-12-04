package com.example.mod4HM.mod4HM.Dto;


import java.math.BigDecimal;

public record CurrencyConversionResponse(

        String fromCurrency,

        String toCurrency,

        BigDecimal units,

        BigDecimal exchangeRate,

        BigDecimal convertedAmount

) {
}