package com.loom.nest.order.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loom.nest.order.entity.Order;
import java.util.List;


public interface OrderRepository extends JpaRepository<Order, UUID>{
    List<Order> findAllByUserId(UUID userId);
}
