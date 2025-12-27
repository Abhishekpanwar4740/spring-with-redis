package com.example.redis_spring.cityInfo.client;

import com.example.redis_spring.cityInfo.dto.City;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CityClient {
    private final WebClient webClient;

    public CityClient(@Value("${city-api.base.url}") String baseUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public Mono<City> getCityInfo(String zipCode) {
        return webClient.get()
                .uri("{zipcode}", zipCode)
                .retrieve()
                .bodyToMono(City.class)
                .doOnError(e -> System.err.println("Mapping Error: " + e.getMessage()));
    }
    public Flux<City> getAllCityInfo() {
        return webClient.get()
                .retrieve()
                .bodyToFlux(City.class)
                .doOnError(e -> System.err.println("Mapping Error: " + e.getMessage()));
    }

}
