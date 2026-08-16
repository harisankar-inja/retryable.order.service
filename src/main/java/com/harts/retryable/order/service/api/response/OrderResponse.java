package com.harts.retryable.order.service.api.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderResponse {

    private String message;
    private String sku;
    private String orderId;
    private String storeId;
    private Integer quantity;
    private LocalDateTime deliveryDate;
}
