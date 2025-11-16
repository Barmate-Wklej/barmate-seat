package com.p1h.barmateseat.service;

import com.p1h.barmateseat.dto.OrderRequest;
import com.p1h.barmateseat.event.OrderEventProducer;
import com.p1h.barmateseat.model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderEventProducer eventProducer;

    public Order createOrder(OrderRequest request) {
        var order = Order.builder()
                .seatId(request.getSeatId())
                .userName(request.getUserName())
                .items(request.getItems())
                .build();

        eventProducer.sendOrderCreateEvent(order);

        return order;
    }

}
