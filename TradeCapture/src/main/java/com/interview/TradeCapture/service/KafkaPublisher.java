package com.interview.TradeCapture.service;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.interview.TradeCapture.model.PlatformTrade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaPublisher {

    private static final String OUTBOUND_TOPIC = "instructions.outbound";
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    public KafkaPublisher(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(String id, PlatformTrade platformTrade) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            String json = mapper.writeValueAsString(platformTrade);
            kafkaTemplate.send(OUTBOUND_TOPIC, id, json);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to publish to kafka", e);
        }
    }
}
