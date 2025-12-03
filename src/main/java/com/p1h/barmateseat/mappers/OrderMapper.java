package com.p1h.barmateseat.mappers;

import com.p1h.barmate.Order;
import com.p1h.barmate.OrderCancel;
import com.p1h.barmateseat.dto.OrderCancelDto;
import com.p1h.barmateseat.dto.OrderRequest;
import com.p1h.barmateseat.dto.OrderDto;
import com.p1h.barmateseat.model.OrderStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public class OrderMapper {

    public static Order orderRequestToAvroOrder(OrderRequest request) {
        return Order.newBuilder()
                .setOrderId(UUID.randomUUID().toString())
                .setSeatId(request.getSeatId())
                .setUsername(request.getUserName())
                .setItems(request.getItems())
                .setOrderStatus(OrderStatus.CREATED.toString())
                .setTipped(false)
                .setCreatedAt(LocalDateTime.now().toString())
                .build();
    }

    public static OrderDto avroOrderToOrderDto(Order avroOrder) {
        return OrderDto.builder()
                .orderId(avroOrder.getOrderId())
                .seatId(avroOrder.getSeatId())
                .userName(avroOrder.getUsername())
                .items(avroOrder.getItems())
                .orderStatus(OrderStatus.valueOf(avroOrder.getOrderStatus()))
                .tipped(avroOrder.getTipped())
                .createdAt(avroOrder.getCreatedAt())
                .build();
    }

    public static OrderCancel orderCancelDtoToOrderCancel(OrderCancelDto orderCancelDto) {
        return OrderCancel.newBuilder()
                .setOrderId(orderCancelDto.getOrderId())
                .setSeatId(orderCancelDto.getSeatId())
                .build();
    }
}
