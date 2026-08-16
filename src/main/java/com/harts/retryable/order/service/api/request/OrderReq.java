package com.harts.retryable.order.service.api.request;

import lombok.Data;

@Data
public class OrderReq {

    private String sku;
    private int requestedQty;
    private double unitPrice;
    private String areaCode;
}
