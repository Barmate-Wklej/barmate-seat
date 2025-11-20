package com.p1h.barmateseat.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderDto {
    private String orderId;
    private Integer seatId;
    private String userName;
    private List<String> items;
    private OrderStatus orderStatus;
    private boolean tipped;
    private String createdAt;
}
