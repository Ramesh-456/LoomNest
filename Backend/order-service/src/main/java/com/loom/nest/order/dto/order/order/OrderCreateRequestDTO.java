package com.loom.nest.order.dto.order.order;

import java.util.List;
import java.util.UUID;

import com.loom.nest.order.dto.order.orderItem.OrderItemCreateRequestDTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class OrderCreateRequestDTO {

    // @NotNull
    // private UUID userId;

    @NotEmpty(message ="Order must have at least one item")
    private List<OrderItemCreateRequestDTO> items;

    // public UUID getUserId() {
    //     return userId;
    // }

    // public void setUserId(UUID userId) {
    //     this.userId = userId;
    // }

    public List<OrderItemCreateRequestDTO> getItems() {
        return items;
    }

    public void setItems(List<OrderItemCreateRequestDTO> items) {
        this.items = items;
    }
    
}
