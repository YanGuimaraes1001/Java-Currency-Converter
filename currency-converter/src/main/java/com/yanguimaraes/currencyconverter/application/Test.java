package com.yanguimaraes.currencyconverter.application;

import com.yanguimaraes.currencyconverter.infrastructure.api.ExchangeRateApiClient;
import com.yanguimaraes.currencyconverter.infrastructure.api.dto.ExchangeRateResponse;
import com.yanguimaraes.currencyconverter.service.CurrencyConverterService;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ExchangeRateApiClient client = new ExchangeRateApiClient();
        CurrencyConverterService service =
                new CurrencyConverterService(client);

        System.out.print("Insira a moeda de origem (ex: USD): ");
        String from = scanner.nextLine().trim().toUpperCase();

        System.out.print("Insira a moeda de destino (ex: BRL): ");
        String to = scanner.nextLine().trim().toUpperCase();

        System.out.print("Valor: ");
        double amount = scanner.nextDouble();

        double result = service.convert(from, to, amount);

        System.out.println("Convertendo " + amount + " " + from + " para " + result + " " + to);
    }
}

