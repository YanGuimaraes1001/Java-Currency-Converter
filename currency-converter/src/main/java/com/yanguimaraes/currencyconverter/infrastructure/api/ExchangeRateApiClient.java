package com.yanguimaraes.currencyconverter.infrastructure.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.yanguimaraes.currencyconverter.infrastructure.api.dto.ExchangeRateResponse;
import com.yanguimaraes.currencyconverter.util.PropertyLoader;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeRateApiClient {
    private final ObjectMapper mapper = new ObjectMapper();

    public ExchangeRateResponse getRates(String baseCurrency){

        String apiKey = PropertyLoader.get("api.key");
        String baseUrl = PropertyLoader.get("api.url");

        String url = baseUrl + "/" + apiKey + "/latest/" + baseCurrency;

        System.out.println("URL gerada: " + url);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try{
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());


            return mapper.readValue(response.body(), ExchangeRateResponse.class);
        }
        catch(Exception e) {
            throw new RuntimeException(e);
        }


    }


}
