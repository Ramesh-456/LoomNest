package com.loom.nest.order.mapper;

import org.mapstruct.Mapper;

import com.loom.nest.order.dto.order.orderItem.OrderItemCreateRequestDTO;
import com.loom.nest.order.dto.order.orderItem.OrderItemResponseDTO;
import com.loom.nest.order.dto.order.orderItem.OrderItemUpdateRequestDTO;
import com.loom.nest.order.entity.OrderItem;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    OrderItem toEntity(OrderItemCreateRequestDTO orderCreateRequestDTO);
    OrderItem toEntity(OrderItemUpdateRequestDTO orderUpdateRequestDTO);
    OrderItemResponseDTO toResponseDTO(OrderItem orderItem);


}
