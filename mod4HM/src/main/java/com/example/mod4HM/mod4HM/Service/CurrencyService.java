package com.example.mod4HM.mod4HM.Service;



import org.modelmapper.ModelMapper;
import com.example.mod4HM.mod4HM.Dto.CurrencyApiResponse;
import com.example.mod4HM.mod4HM.Dto.CurrencyConversionResponse;

import com.example.mod4HM.mod4HM.Entity.CurrencyConversion;

import com.example.mod4HM.mod4HM.Repository.CurrencyConversionRepository;

import com.example.mod4HM.mod4HM.Exception.CurrencyApiException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CurrencyService {

    private static final Logger log =
            LoggerFactory.getLogger(CurrencyService.class);

    private final RestTemplate restTemplate;
    private final CurrencyConversionRepository repository;

    @Value("${currency.api.url}")
    private String apiUrl;

    @Value("${currency.api.key}")
    private String apiKey;

    public CurrencyService(
            RestTemplate restTemplate,
            CurrencyConversionRepository repository,
            ModelMapper modelMapper) {

        this.restTemplate = restTemplate;
        this.repository = repository;
        this.modelMapper = modelMapper;
    }

    private final ModelMapper modelMapper;

    public CurrencyConversionResponse convertCurrency(
            String fromCurrency,
            String toCurrency,
            BigDecimal units) {

        log.info("Currency conversion request received");

        log.trace("From: {}, To: {}, Units: {}",
                fromCurrency, toCurrency, units);

        try {

            log.info("Building external API URL");

            String url = UriComponentsBuilder
                    .fromUriString(apiUrl)
                    .queryParam("base_currency", fromCurrency)
                    .queryParam("currencies", toCurrency)
                    .toUriString();

            HttpHeaders headers = new HttpHeaders();
            headers.set("apikey", apiKey);

            HttpEntity<Void> entity = new HttpEntity<>(headers);

            log.info("Calling FreeCurrencyAPI");

            ResponseEntity<CurrencyApiResponse> apiResponse =
                    restTemplate.exchange(
                            url,
                            HttpMethod.GET,
                            entity,
                            CurrencyApiResponse.class
                    );

            log.trace("External API response received");

            CurrencyApiResponse response = apiResponse.getBody();

            if (response == null ||
                    response.data() == null ||
                    response.data().get(toCurrency) == null) {

                log.error("Exchange rate not found for {}", toCurrency);

                throw new CurrencyApiException(
                        "Exchange rate not available");
            }

            BigDecimal rate = response.data().get(toCurrency);

            log.trace("Exchange rate received: {}", rate);

            BigDecimal convertedAmount = units
                    .multiply(rate)
                    .setScale(2, RoundingMode.HALF_UP);

            log.info("Currency conversion calculated");

            log.trace("Converted amount: {}", convertedAmount);

            CurrencyConversionResponse conversionResponse =
                    new CurrencyConversionResponse(
                            fromCurrency,
                            toCurrency,
                            units,
                            rate,
                            convertedAmount
                    );

            CurrencyConversion conversion =
                    modelMapper.map(
                            conversionResponse,
                            CurrencyConversion.class
                    );

            log.info("Saving conversion record to database");

            repository.save(conversion);

            log.info("Currency conversion completed successfully");

            return conversionResponse;

        } catch (RestClientException ex) {

            log.error("External currency API error", ex);

            throw new CurrencyApiException(
                    "Unable to connect to currency API", ex);

        } catch (CurrencyApiException ex) {

            log.error("Currency conversion failed", ex);

            throw ex;
        }
    }
}
