package com.project.RetailFoodOrdering.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.RetailFoodOrdering.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrderId(Long orderId);
}
