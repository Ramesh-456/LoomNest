package com.loom.nest.order.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.loom.nest.order.dto.order.order.OrderCreateRequestDTO;
import com.loom.nest.order.dto.order.order.OrderResponseDTO;
import com.loom.nest.order.dto.order.order.OrderUpdateRequestDTO;
import com.loom.nest.order.mapper.OrderMapper;
import com.loom.nest.order.service.OrderService;
import com.loom.nest.order.service.RazorPayService;
import com.razorpay.RazorpayException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private OrderService orderService;
    private OrderMapper orderMapper;

    public OrderController(OrderService orderService, OrderMapper orderMapper){
        this.orderService = orderService;
        this.orderMapper = orderMapper;
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<OrderResponseDTO>> getAllOrdersByUser(@PathVariable UUID userId){
        return ResponseEntity.status(HttpStatus.OK).body(orderService.findAllByUserId(userId)
            .stream()
            .map(orderMapper::toResponseDTO)
            .toList());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable UUID id){
        return ResponseEntity.status(HttpStatus.OK).body(orderMapper.toResponseDTO(orderService.findById(id).get()));
    }
    
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<OrderResponseDTO> createOrder(@Valid @RequestBody OrderCreateRequestDTO orderCreateRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(orderMapper.toResponseDTO(orderService.save(orderCreateRequestDTO)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<OrderResponseDTO> updateOrder(@PathVariable UUID id, @Valid @RequestBody OrderUpdateRequestDTO orderUpdateRequestDTO){
        return ResponseEntity.status(HttpStatus.OK).body(orderMapper.toResponseDTO(orderService.update(id, orderUpdateRequestDTO).get()));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<?> deleteOrder(@PathVariable UUID id){
        orderService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
    
    @Autowired
    private RazorPayService razorpayService;

    @PostMapping("/create-order")
    public String createOrder(@RequestParam int amount , @RequestParam String currency){

        try {
            return razorpayService.createOrder(amount, currency, "recepient_100");
        } catch (RazorpayException e) {
            throw new RuntimeException(e);
        }
    }

}
