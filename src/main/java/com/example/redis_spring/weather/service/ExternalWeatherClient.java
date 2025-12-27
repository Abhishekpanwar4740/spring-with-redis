package com.example.redis_spring.weather.service;

import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class ExternalWeatherClient {
    @CachePut(value = "weather", key = "#zipCode")
    public Integer getTemperature(Integer zipCode) {
        // Simulate an external API call to fetch temperature
        return ThreadLocalRandom.current().nextInt(60,100); // Dummy temperature value
    }
}
