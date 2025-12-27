package com.example.redis_spring;

import com.example.redis_spring.config.RedissonConfig;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.TestInstance;
import org.redisson.api.RAtomicLongReactive;
import org.redisson.api.RedissonReactiveClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.data.redis.core.ReactiveValueOperations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class RedisSpringApplicationTests {
    @Autowired
    private ReactiveStringRedisTemplate template;
    private final RedissonConfig redissonConfig = new RedissonConfig();
    private RedissonReactiveClient client;

    @BeforeAll
    public void setClient() {
        this.client = redissonConfig.getReactiveClient();
    }

    @AfterAll
    public void shutdownClient() {
        this.client.shutdown();
    }

    @RepeatedTest(3)
    void springDataRedisTest() {
        ReactiveValueOperations<String, String> valueOps = template.opsForValue();
        long before = System.currentTimeMillis();
        Mono<Void> mono = Flux.range(1, 50000)
                .flatMap(i -> valueOps.increment("user:1:visits"))
                .then();
        StepVerifier.create(mono)
                .verifyComplete();
        ;
        long after = System.currentTimeMillis();
        System.out.println("Time taken: " + (after - before) + " ms");
    }

    @RepeatedTest(3)
    void redissonTest() {
        RAtomicLongReactive atomicLong = this.client.getAtomicLong("user:2:visits");
        long before = System.currentTimeMillis();
        Mono<Void> mono = Flux.range(1, 50000)
                .flatMap(i -> atomicLong.incrementAndGet())
                .then();
        StepVerifier.create(mono)
                .verifyComplete();
        ;
        long after = System.currentTimeMillis();
        System.out.println("Time taken: " + (after - before) + " ms");
    }

}
