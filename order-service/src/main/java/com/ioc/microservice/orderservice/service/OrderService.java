package com.ioc.microservice.orderservice.service;

import com.ioc.microservice.orderservice.dto.OrderRequestDTO;
import com.ioc.microservice.orderservice.dto.OrderResponseDTO;

public interface OrderService {

    OrderResponseDTO create(OrderRequestDTO request);

    OrderResponseDTO findById(Long id);

    String callProductService();

    String callProductServiceV2();
}
