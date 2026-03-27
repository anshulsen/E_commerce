package com.ecommerce.orderservice.service;

import com.ecommerce.orderservice.dto.OrderCreateRequest;
import com.ecommerce.orderservice.dto.OrderResponse;

public interface OrderService {

    OrderResponse createOrder(OrderCreateRequest request);

    OrderResponse getOrderById(Long orderId);
}
