package com.p1h.barmateseat.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.p1h.barmateseat.model.Order;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();
    @Value("${spring.kafka.producer.topic}")
    private String TOPIC;

    public void sendOrderCreateEvent(Order order) {
        try {
            var payload = objectMapper.writeValueAsString(order);
            var record = new ProducerRecord<>(TOPIC, order.getOrderId(), payload);
            kafkaTemplate.send(record);
            log.info("Sent order to Kafka: " + payload);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send Kafka message", e);
        }
    }
}
