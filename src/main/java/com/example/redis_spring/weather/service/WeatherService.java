package com.example.redis_spring.weather.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.stream.IntStream;

@Service
public class WeatherService {
    @Autowired
    private ExternalWeatherClient externalWeatherClient;

    @Cacheable(value = "weather", key = "#zipCode")
    public Integer getTemperature(Integer zipCode) {
        return externalWeatherClient.getTemperature(zipCode);
    }

//    @Scheduled(fixedDelay = 10_000)
    public void updateWeatherCache() {
        // This method can be used to periodically update the weather cache if needed
        System.out.println("Updating weather cache...");
        IntStream.range(1, 5).forEach(t -> externalWeatherClient.getTemperature(t));
    }
}
