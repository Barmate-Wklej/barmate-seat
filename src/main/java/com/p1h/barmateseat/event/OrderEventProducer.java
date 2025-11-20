package com.p1h.barmateseat.event;

import com.p1h.barmate.Order;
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
    private final KafkaTemplate<String, Order> kafkaTemplateAvro;
    @Value("${spring.kafka.producer.topic}")
    private String TOPIC;

    public void sendOrderCreateEventAvro(Order order) {
        try {
            var record = new ProducerRecord<>(TOPIC, order.getOrderId(), order);
            kafkaTemplateAvro.send(record);
            log.info("Sent order to Kafka: " + order);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send Kafka message", e);
        }
    }
}
