package com.example.redis_spring.fib.controller;

import com.example.redis_spring.fib.service.FibService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fib")
public class FibController {
    @Autowired
    private FibService fibService;

    @GetMapping("/{index}/{name}")
    public Integer getFibonacci(@PathVariable("index") Integer index,@PathVariable("name") String name) {
        return fibService.getfib(index,name);
    }
    @GetMapping("/clear/ {index}/{name}")
    public void clearCache(@PathVariable("index") Integer index,@PathVariable("name") String name) {
         fibService.evictCache(index,name);
    }
}
