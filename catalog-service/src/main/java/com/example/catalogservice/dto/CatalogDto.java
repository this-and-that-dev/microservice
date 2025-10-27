package com.example.catalogservice.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class CatalogDto implements Serializable {

    private String productId;
    private Long qty;
    private Long unitPrice;
    private Long totalPrice ;

    private String orderId;
    private String userId;

}
