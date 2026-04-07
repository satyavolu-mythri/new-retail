package com.project.RetailFoodOrdering.repository;

import java.util.List;

import com.project.RetailFoodOrdering.dto.OrderRequest;
import com.project.RetailFoodOrdering.dto.OrderResponse;
import com.project.RetailFoodOrdering.entity.Orders;

public interface OrderService {
    OrderResponse placeOrder(OrderRequest request, Long userId);
    List<Orders> getMyOrders(Long userId);
}