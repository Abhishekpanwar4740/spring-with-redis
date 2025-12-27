package com.example.redis_spring.fib.service;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class FibService {
    @Cacheable(value="math:fib",  key= "#index")
    public Integer getfib(Integer index,String name){
        System.out.println("calculating fib for index: "+index+" , name: "+name);
        return this.fib(index);
    }

    //Add @CacheEvict for PUT/PATCH/DELETE methods to evict cache
    @CacheEvict(value="math:fib", key = "#index")
    public void evictCache(Integer index,String name){
        System.out.println("Evicting cache math:fib for index: "+index);
    }
//    @Scheduled(fixedDelay = 10_000)
    @CacheEvict(value="math:fib", allEntries = true)
    public void clearCache(){
        System.out.println("Clearing all cache math:fib");
    }
    public Integer fib(Integer number){
        if(number<2) return number;
        return fib(number-1)+fib(number-2);
    }
}
