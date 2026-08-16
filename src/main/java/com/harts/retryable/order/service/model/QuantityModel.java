package com.harts.retryable.order.service.model;

import lombok.Data;

@Data
public class QuantityModel {

    private int availableQuantity;
    private int supplyQuantity;
    private int demandQuantity;
}
