package com.project.RetailFoodOrdering.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.project.RetailFoodOrdering.dto.OrderItemRequest;
import com.project.RetailFoodOrdering.dto.OrderRequest;
import com.project.RetailFoodOrdering.dto.OrderResponse;
import com.project.RetailFoodOrdering.entity.OrderItem;
import com.project.RetailFoodOrdering.entity.Orders;
import com.project.RetailFoodOrdering.entity.Product;
import com.project.RetailFoodOrdering.repository.OrderItemRepository;
import com.project.RetailFoodOrdering.repository.OrderRepository;
import com.project.RetailFoodOrdering.repository.OrderService;
import com.project.RetailFoodOrdering.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private  OrderRepository orderRepository;
    private  OrderItemRepository orderItemRepository;
    private  ProductRepository productRepository;

    @Override
    public OrderResponse placeOrder(OrderRequest request, Long userId) {

        double total = 0;

        Orders order = new Orders();
        order.setUserId(userId);
        order.setStatus("PLACED");
        order.setPaymentStatus("SUCCESS");
        order = orderRepository.save(order);

        for (OrderItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            if (product.getQuantity() < itemRequest.getQuantity()) {
                throw new RuntimeException("Out of stock");
            }

            product.setQuantity(product.getQuantity() - itemRequest.getQuantity());
            productRepository.save(product);

            OrderItem item = new OrderItem();
            item.setOrderId(order.getId());
            item.setProductId(product.getId());
            item.setQuantity(itemRequest.getQuantity());
            item.setPrice(product.getPrice());
            orderItemRepository.save(item);

            total += product.getPrice() * itemRequest.getQuantity();
        }

        order.setTotalAmount(total);
        orderRepository.save(order);

        return new OrderResponse(
                order.getId(),
                total,
                order.getStatus(),
                order.getPaymentStatus()
        );
    }

    @Override
    public List<Orders> getMyOrders(Long userId) {
        return orderRepository.findByUserId(userId);
    }
}
