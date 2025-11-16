package com.p1h.barmateseat.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    private Integer seatId;
    private String userName;
    private List<String> items;
}
