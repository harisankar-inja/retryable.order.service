package com.harts.retryable.order.service.service;

import com.harts.retryable.order.service.api.request.OrderReq;
import com.harts.retryable.order.service.api.response.OrderResponse;
import com.harts.retryable.order.service.model.InventoryDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@Service("retryableOrderService")
@RequiredArgsConstructor
public class OrderService {

    private final RestTemplate restTemplate;

    public OrderResponse placeOrder(OrderReq orderReq) {
        String baseUrl = "http://localhost:9090/inventory/getSku/{sku}";

        String url = UriComponentsBuilder.fromUriString(baseUrl)
                .queryParam("areaCode", orderReq.getAreaCode())
                .queryParam("requestedQty", orderReq.getRequestedQty())
                .buildAndExpand(orderReq.getSku())
                .toUriString();
        ResponseEntity<InventoryDto> response = restTemplate.getForEntity(url, InventoryDto.class);
        InventoryDto inventory = response.getBody();
        return getOrderResponse(orderReq, inventory);
    }

    private OrderResponse getOrderResponse(OrderReq orderReq, InventoryDto inventory) {
        OrderResponse orderResponse = new OrderResponse();
        orderResponse.setMessage("Order placed successfully!!!");
        orderResponse.setOrderId(UUID.randomUUID().toString());
        orderResponse.setStoreId(String.valueOf(inventory.getStore().getStoreId()));
        orderResponse.setSku(orderReq.getSku());
        orderResponse.setQuantity(orderReq.getRequestedQty());
        orderResponse.setDeliveryDate(LocalDateTime.now().plusDays(7));
        return orderResponse;
    }

}