package com.example.demo.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class KafkaConsumerService {

    @KafkaListener(topics = "my-topic", groupId = "demo-group")
    public void consume(String message) {
        log.info("Consumed message from my-topic: {}", message);
    }

    @KafkaListener(topics = "my-topic", groupId = "demo-group-2")
    public void consume2(String message) {
        log.info("Consumed message from my-topic （v2）: {}", message);
    }
}
