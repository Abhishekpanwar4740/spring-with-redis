package com.example.redis_spring.cityInfo.service;

import com.example.redis_spring.cityInfo.client.CityClient;
import com.example.redis_spring.cityInfo.dto.City;
import org.redisson.api.RMapCache;
import org.redisson.api.RMapCacheReactive;
import org.redisson.api.RMapReactive;
import org.redisson.api.RedissonReactiveClient;
import org.redisson.codec.TypedJsonJacksonCodec;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class CityService {
    @Autowired
    private CityClient cityClient;

    private RMapCacheReactive<String, City> cityMap;

    public CityService(RedissonReactiveClient client) {
        this.cityMap = client.getMapCache("city", new TypedJsonJacksonCodec(String.class, City.class));
    }

    /*
        `check from cache
        if empty - get from db/source
        put it in cache
        return`
     */
    public Mono<City> getCity(final String zipCode) {
        return this.cityMap.get(zipCode)
                .onErrorResume(ex -> this.cityClient.getCityInfo(zipCode));
//                .log("cache-hit")
//                .switchIfEmpty(
//                        this.cityClient.getCityInfo(zipCode)
//                                .flatMap(c -> this.cityMap.fastPut(zipCode, c, 10, TimeUnit.SECONDS).thenReturn(c))
//                );
    }

    @Scheduled(fixedRate = 10_000)
    public void updateCachePeriodically() {
        System.out.println("Updating city cache...");

        cityClient.getAllCityInfo()
                .collectList()
                .map(list -> list.stream().collect(Collectors.toMap(City::getZip, Function.identity())))
                .flatMap(map -> this.cityMap.putAll(map)) // Non-blocking write to Redis
                .doOnSuccess(v -> System.out.println("Cache update successful"))
                .doOnError(e -> System.err.println("Cache update failed: " + e.getMessage()))
                .subscribe();
    }
}
