package com.example.demo.controller;

import com.example.demo.model.MessageRequest;
import com.example.demo.service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ProducerController {

    private final KafkaProducerService producerService;

    @PostMapping("/send")
    public String send(@RequestBody MessageRequest request) {
        producerService.send(request.getContent());
        return "ok";
    }
}
