package com.example.orderservice.vo;

import lombok.Data;

@Data
public class RequestOrder {

    private String productId;
    private Long qty;
    private Long unitPrice;
}
