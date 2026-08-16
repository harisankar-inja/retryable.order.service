package com.harts.retryable.order.service.model;

import lombok.Data;

@Data
public class InventoryDto {

    private String sku;
    private StoreModel store;
    private QuantityModel qty;
    private String lastModifiedBy;
}
