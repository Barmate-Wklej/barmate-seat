package com.p1h.barmateseat.service;

import com.p1h.barmateseat.dto.OrderCancelDto;
import com.p1h.barmateseat.dto.OrderRequest;
import com.p1h.barmateseat.event.OrderEventProducer;
import com.p1h.barmateseat.mappers.OrderMapper;
import com.p1h.barmateseat.dto.OrderDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderEventProducer eventProducer;

    public OrderDto createOrderAvro(OrderRequest request) {
        var order = OrderMapper.orderRequestToAvroOrder(request);

        eventProducer.sendOrderCreateEventAvro(order);

        return OrderMapper.avroOrderToOrderDto(order);
    }

    public OrderCancelDto cancelOrderAvro(OrderCancelDto orderCancelDto) {
        var orderCancel = OrderMapper.orderCancelDtoToOrderCancel(orderCancelDto);

        eventProducer.sendOrderCancelEventAvro(orderCancel);

        return orderCancelDto;
    }
}
