package com.yanguimaraes.currencyconverter.infrastructure.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)

public class ExchangeRateResponse {

    private String base_code;
    private Map<String, Double> conversion_rates;

    public String getBase_code() {
        return base_code;
    }
    public Map<String, Double> getConversion_rates() {
        return conversion_rates;

    }


}
