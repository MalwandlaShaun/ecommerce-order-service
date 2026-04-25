package com.example.ecommerce.service;

import com.example.ecommerce.dto.order.*;
import com.example.ecommerce.entity.*;
import com.example.ecommerce.exception.InsufficientStockException;
import com.example.ecommerce.exception.InvalidOrderStateException;
import com.example.ecommerce.exception.ResourceNotFoundException;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {
        Map<Long, Integer> requestedQuantities = new HashMap<>();

        for (OrderItemRequest item : request.getItems()) {
            requestedQuantities.merge(item.getProductId(), item.getQuantity(), Integer::sum);
        }

        List<Product> products = productRepository.findAllById(requestedQuantities.keySet());
        if (products.size() != requestedQuantities.size()) {
            Set<Long> foundIds = products.stream().map(Product::getId).collect(Collectors.toSet());
            List<Long> missingIds = requestedQuantities.keySet().stream()
                    .filter(id -> !foundIds.contains(id))
                    .toList();
            throw new ResourceNotFoundException("Products not found for ids: " + missingIds);
        }

        Map<Long, Product> productMap = products.stream()
                .collect(Collectors.toMap(Product::getId, p -> p));

        for (Map.Entry<Long, Integer> entry : requestedQuantities.entrySet()) {
            Product product = productMap.get(entry.getKey());
            Integer requestedQty = entry.getValue();

            if (product.getStockQuantity() < requestedQty) {
                throw new InsufficientStockException(
                        "Insufficient stock for product id " + product.getId() +
                                ". Available: " + product.getStockQuantity() +
                                ", Requested: " + requestedQty
                );
            }
        }

        PurchaseOrder order = new PurchaseOrder();
        order.setStatus(OrderStatus.PLACED);
        order.setCreatedAt(LocalDateTime.now());

        BigDecimal total = BigDecimal.ZERO;

        for (Map.Entry<Long, Integer> entry : requestedQuantities.entrySet()) {
            Product product = productMap.get(entry.getKey());
            Integer quantity = entry.getValue();

            BigDecimal unitPrice = product.getPrice();
            BigDecimal lineTotal = unitPrice.multiply(BigDecimal.valueOf(quantity));

            product.setStockQuantity(product.getStockQuantity() - quantity);

            OrderItem orderItem = new OrderItem(product, quantity, unitPrice, lineTotal);
            order.addItem(orderItem);

            total = total.add(lineTotal);
        }

        order.setTotalAmount(total);

        PurchaseOrder saved = orderRepository.save(order);
        return toResponse(saved);
    }

    @Transactional
    public CancelOrderResponse cancelOrder(Long orderId) {
        PurchaseOrder order = orderRepository.findWithItemsById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new InvalidOrderStateException("Order is already cancelled: " + orderId);
        }

        for (OrderItem item : order.getItems()) {
            Product product = item.getProduct();
            product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
        }

        order.setStatus(OrderStatus.CANCELLED);
        order.setCancelledAt(LocalDateTime.now());

        return new CancelOrderResponse(order.getId(), order.getStatus().name(), "Order cancelled successfully");
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrder(Long orderId) {
        PurchaseOrder order = orderRepository.findWithItemsById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

        return toResponse(order);
    }

    private OrderResponse toResponse(PurchaseOrder order) {
        List<OrderItemResponse> items = order.getItems().stream()
                .map(item -> new OrderItemResponse(
                        item.getProduct().getId(),
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getLineTotal()
                ))
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getCreatedAt(),
                order.getCancelledAt(),
                items
        );
    }
}