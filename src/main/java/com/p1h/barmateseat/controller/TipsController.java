package com.p1h.barmateseat.controller;

import com.p1h.barmate.Tip;
import com.p1h.barmateseat.dto.TipDto;
import com.p1h.barmateseat.event.OrderEventProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/seat/tips")
public class TipsController {
    private final OrderEventProducer eventProducer;

    @PostMapping("/add")
    public ResponseEntity<TipDto> addTip(@RequestBody TipDto tipDto) {
        var tipAvro = Tip.newBuilder()
                .setOrderId(tipDto.getOrderId())
                .setUsername(tipDto.getUsername())
                .setAmount(tipDto.getAmount())
                .build();

        eventProducer.sendTipEventAvro(tipAvro);

        return ResponseEntity.ok(tipDto);
    }

}