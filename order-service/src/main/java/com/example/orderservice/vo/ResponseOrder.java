package com.example.orderservice.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseOrder {
    private String productId;
    private Long qty;
    private Long unitPrice;
    private Long totalPrice;
    private LocalDateTime createdAt;

    private String orderId;
}
