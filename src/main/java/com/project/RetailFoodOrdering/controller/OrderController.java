package com.project.RetailFoodOrdering.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.RetailFoodOrdering.dto.OrderRequest;
import com.project.RetailFoodOrdering.dto.OrderResponse;
import com.project.RetailFoodOrdering.entity.Orders;
import com.project.RetailFoodOrdering.repository.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private  OrderService orderService;

    @PostMapping
    public OrderResponse placeOrder(@RequestBody OrderRequest request) {
        Long userId = 1L; // replace with JWT user later
        return orderService.placeOrder(request, userId);
    }

    @GetMapping("/my")
    public List<Orders> getMyOrders() {
        Long userId = 1L;
        return orderService.getMyOrders(userId);
    }
}
