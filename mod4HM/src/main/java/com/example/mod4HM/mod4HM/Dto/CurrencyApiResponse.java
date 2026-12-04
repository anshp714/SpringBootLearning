package com.example.mod4HM.mod4HM.Dto;

import java.math.BigDecimal;
import java.util.Map;

public record CurrencyApiResponse(
        Map<String, BigDecimal> data
) {
}
