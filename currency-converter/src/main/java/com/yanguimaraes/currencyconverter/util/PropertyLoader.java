package com.yanguimaraes.currencyconverter.util;

import java.io.InputStream;
import java.util.Properties;

public class PropertyLoader {

    private static final Properties properties = new Properties();

    // bloco estático: executa UMA vez quando a classe é carregada
    static {
        try (InputStream input =
                     PropertyLoader.class
                             .getClassLoader()
                             .getResourceAsStream("application.properties")) {

            if (input == null) {
                throw new RuntimeException("Arquivo application.properties não encontrado");
            }

            properties.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao carregar application.properties", e);
        }
    }

    public static String get(String key) {
        String value = properties.getProperty(key);

        if (value == null) {
            throw new RuntimeException("Propriedade não encontrada: " + key);
        }

        return value;
    }
}
