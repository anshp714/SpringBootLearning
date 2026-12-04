package com.example.mod4HM.mod4HM.Entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "currency_conversion")
public class CurrencyConversion extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromCurrency;

    private String toCurrency;

    private BigDecimal units;

    private BigDecimal exchangeRate;

    private BigDecimal convertedAmount;

    public CurrencyConversion() {
    }

    public CurrencyConversion(
            String fromCurrency,
            String toCurrency,
            BigDecimal units,
            BigDecimal exchangeRate,
            BigDecimal convertedAmount) {

        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.units = units;
        this.exchangeRate = exchangeRate;
        this.convertedAmount = convertedAmount;
    }

    public Long getId() {
        return id;
    }

    public String getFromCurrency() {
        return fromCurrency;
    }

    public String getToCurrency() {
        return toCurrency;
    }

    public BigDecimal getUnits() {
        return units;
    }

    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    public BigDecimal getConvertedAmount() {
        return convertedAmount;
    }
}

