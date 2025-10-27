package com.example.orderservice.dto;

import lombok.Data;

@Data
public class OrderDto {
    private String productId;
    private Long qty;
    private Long unitPrice;
    private Long totalPrice ;

    private String orderId;
    private String userId;
}
