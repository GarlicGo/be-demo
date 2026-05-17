package com.example.demo.controller;

import com.example.demo.model.RedisRequest;
import com.example.demo.service.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RedisController {

    private final RedisService redisService;

    @PostMapping("/redis/set")
    public String set(@RequestBody RedisRequest request) {
        redisService.set(request.getKey(), request.getValue());
        return "ok";
    }

    @GetMapping("/redis/get")
    public String get(@RequestParam String key) {
        return redisService.get(key);
    }
}
