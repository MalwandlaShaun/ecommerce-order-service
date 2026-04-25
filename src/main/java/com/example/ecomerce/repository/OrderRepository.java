package com.example.ecommerce.repository;

import com.example.ecommerce.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<PurchaseOrder, Long> {

    @EntityGraph(attributePaths = {"items", "items.product"})
    Optional<PurchaseOrder> findWithItemsById(Long id);
}