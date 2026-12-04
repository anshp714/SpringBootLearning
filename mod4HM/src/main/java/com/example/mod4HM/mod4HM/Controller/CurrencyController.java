package com.example.mod4HM.mod4HM.Controller;

import com.example.mod4HM.mod4HM.Service.CurrencyService;
import com.example.mod4HM.mod4HM.Dto.CurrencyConversionResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Pattern;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.math.BigDecimal;

@RestController
@RequestMapping("/")
@Validated
@Tag(name = "Currency Converter")
public class CurrencyController {

    private static final Logger log =
            LoggerFactory.getLogger(CurrencyController.class);

    private final CurrencyService currencyService;

    public CurrencyController(
            CurrencyService currencyService) {

        this.currencyService = currencyService;
    }

    @GetMapping("/convertCurrency")
    @Operation(summary = "Convert one currency to another")
    public CurrencyConversionResponse convertCurrency(

            @RequestParam
            @Pattern(regexp = "^[A-Za-z]{3}$")
            String fromCurrency,

            @RequestParam
            @Pattern(regexp = "^[A-Za-z]{3}$")
            String toCurrency,

            @RequestParam
            @DecimalMin("0.01")
            BigDecimal units
    ) {

        log.info("Received currency conversion API request");

        log.trace("Request parameters: {}, {}, {}",
                fromCurrency, toCurrency, units);

        CurrencyConversionResponse response =
                currencyService.convertCurrency(
                        fromCurrency.toUpperCase(),
                        toCurrency.toUpperCase(),
                        units
                );

        log.info("Currency conversion API request completed");

        return response;
    }
}
