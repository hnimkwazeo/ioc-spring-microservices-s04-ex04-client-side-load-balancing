package com.ioc.microservice.orderservice.controller;

import com.ioc.microservice.orderservice.dto.OrderRequestDTO;
import com.ioc.microservice.orderservice.dto.OrderResponseDTO;
import com.ioc.microservice.orderservice.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponseDTO> create(@Valid @RequestBody OrderRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findById(id));
    }

    @GetMapping("/call-products")
    public ResponseEntity<String> callProductServiceFromOrder() {
        String response = orderService.callProductServiceV2();
        return ResponseEntity.ok(response);
    }
}