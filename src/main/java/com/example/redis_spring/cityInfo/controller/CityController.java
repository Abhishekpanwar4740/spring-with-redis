package com.example.redis_spring.cityInfo.controller;

import com.example.redis_spring.cityInfo.dto.City;
import com.example.redis_spring.cityInfo.service.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("city")
public class CityController {
    @Autowired
    private CityService cityService;

    @GetMapping("{zipCode}")
    public Mono<City> getCityInfo(@PathVariable("zipCode") String zipCode) {
        return cityService.getCity(zipCode);
    }

}
