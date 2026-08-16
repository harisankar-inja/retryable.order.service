package com.harts.retryable.order.service.api.controller;

import com.harts.retryable.order.service.api.request.OrderReq;
import com.harts.retryable.order.service.api.response.OrderResponse;
import com.harts.retryable.order.service.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController("retryableOrderController")
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private static int count = 0;

    /***
     * retry pattern is implemented in this method, if the inventory service is down or not reachable then it will retry 3 times with 2 seconds delay.
     * @return orderResponse payload with orderId, storeId, sku and delivery date.
     */
    @GetMapping("/checkout")
    @Retryable(retryFor = RuntimeException.class,
            maxAttempts = 3,
            backoff = @Backoff(delay = 2000))
    public ResponseEntity<OrderResponse> checkoutOrder(@ModelAttribute OrderReq orderReq) {
        log.info("retry count: {}", ++count);
        OrderResponse orderResponse = orderService.placeOrder(orderReq);
        return new ResponseEntity<>(orderResponse, HttpStatus.OK);
    }
}
