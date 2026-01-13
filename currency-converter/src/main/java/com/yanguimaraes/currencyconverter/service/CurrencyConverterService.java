package com.yanguimaraes.currencyconverter.service;

import com.yanguimaraes.currencyconverter.infrastructure.api.ExchangeRateApiClient;
import com.yanguimaraes.currencyconverter.infrastructure.api.dto.ExchangeRateResponse;

import java.util.Map;

public class CurrencyConverterService {
    private final ExchangeRateApiClient apiClient;

    public CurrencyConverterService(ExchangeRateApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public double convert(String from, String to, double amount){
        ExchangeRateResponse response = apiClient.getRates(from);
        Map<String, Double> rates = response.getConversion_rates();

        Double rate = rates.get(to);

        if (rate == null){
            throw new RuntimeException("Moeda Inválida: " + to);
        }
        return rate * amount;
    }

}
