package com.SDETL1StockData.Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class configReader {

	private Properties properties;

    public configReader() {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/resources/config.properties");
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("⚠️ Failed to load config.properties file", e);
        }
    }

    // Method to fetch property by key
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("⚠️ Property '" + key + "' not found in config.properties");
        }
        return value;
    }
}

