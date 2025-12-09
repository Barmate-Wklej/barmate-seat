package com.p1h.barmateseat.event;

import com.p1h.barmate.Order;
import com.p1h.barmate.OrderCancel;
import com.p1h.barmate.Tip;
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
    private final KafkaTemplate<String, OrderCancel> kafkaTemplateAvroCancel;
    private final KafkaTemplate<String, Tip> kafkaTemplateAvroTip;
    @Value("${spring.kafka.producer.topic}")
    private String TOPIC;
    @Value("${spring.kafka.producer.topic-cancel}")
    private String TOPIC_CANCEL;
    @Value("${spring.kafka.producer.topic-tip}")
    private String TOPIC_TIP;

    public void sendOrderCreateEventAvro(Order order) {
        try {
            var record = new ProducerRecord<>(TOPIC, order.getOrderId(), order);
            kafkaTemplateAvro.send(record);
            log.info("Sent order to Kafka: " + order);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send Kafka message", e);
        }
    }

    public void sendOrderCancelEventAvro(OrderCancel orderCancel) {
        try {
            var record = new ProducerRecord<>(TOPIC_CANCEL, orderCancel.getOrderId(), orderCancel);
            kafkaTemplateAvroCancel.send(record);
            log.info("Sent order to Kafka: " + orderCancel);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send Kafka message", e);
        }
    }

    public void sendTipEventAvro(Tip tip) {
        try {
            var record = new ProducerRecord<>(TOPIC_TIP, tip.getOrderId(), tip);
            kafkaTemplateAvroTip.send(record);
            log.info("Sent order to Kafka: " + tip);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send Kafka message", e);
        }
    }
}
