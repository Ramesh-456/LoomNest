package com.loom.nest.order.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.loom.nest.order.dto.order.orderItem.OrderItemCreateRequestDTO;
import com.loom.nest.order.dto.order.orderItem.OrderItemResponseDTO;
import com.loom.nest.order.dto.order.orderItem.OrderItemUpdateRequestDTO;
import com.loom.nest.order.entity.OrderItem;

public interface OrderItemService {

    OrderItem save(OrderItemCreateRequestDTO orderItemCreateRequestDTO);
    Optional<OrderItem> findById(UUID id);
    List<OrderItem> findAll();
    //List<OrderItem> findAllByOrderId(UUID orderId);
    List<OrderItemResponseDTO> findAllByOrderId(UUID orderId);
    Optional<OrderItem> update(UUID id, OrderItemUpdateRequestDTO orderItemUpdateRequestDTO);
    void delete(UUID id);

}
