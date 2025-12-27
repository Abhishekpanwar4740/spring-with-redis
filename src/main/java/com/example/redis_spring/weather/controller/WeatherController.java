package com.example.redis_spring.weather.controller;

import com.example.redis_spring.weather.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/weather")
public class WeatherController {
    @Autowired
    private WeatherService weatherService;

    @GetMapping("/{zipCode}")
    public Integer getTemperature(@PathVariable("zipCode") Integer zipCode) {
        return weatherService.getTemperature(zipCode);
    }
}
