package com.p1h.barmateseat.controller;

import com.p1h.barmateseat.dto.OrderRequest;
import com.p1h.barmateseat.model.OrderDto;
import com.p1h.barmateseat.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/seat/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDto> createOrderAvro(@RequestBody OrderRequest orderRequest) {
        var order = orderService.createOrderAvro(orderRequest);
        return ResponseEntity.ok(order);
    }
}
