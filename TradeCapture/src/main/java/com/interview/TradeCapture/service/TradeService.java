package com.interview.TradeCapture.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.interview.TradeCapture.model.CanonicalTrade;
import com.interview.TradeCapture.model.PlatformTrade;
import com.interview.TradeCapture.util.TradeTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class TradeService {

    private final TradeTransformer tradeTransformer;
    private final KafkaPublisher kafkaPublisher;

    private final Map<String, CanonicalTrade> store = new ConcurrentHashMap<>();

    @Autowired
    public TradeService(TradeTransformer tradeTransformer, KafkaPublisher kafkaPublisher) {
        this.tradeTransformer = tradeTransformer;
        this.kafkaPublisher = kafkaPublisher;
    }

    public void processFile(MultipartFile file) {

    }

    public void processJson(String json) throws Exception{
        ObjectMapper mapper = new ObjectMapper();
        CanonicalTrade trade = mapper.readValue(json, CanonicalTrade.class);

    }

    private void process(CanonicalTrade trade) {
        CanonicalTrade transformed = this.tradeTransformer.transform(trade);

        String id = UUID.randomUUID().toString();
        store.put(id, transformed);

        PlatformTrade platformTrade = this.tradeTransformer.toPlatform(transformed);

        this.kafkaPublisher.publish(id, platformTrade);
    }
}
