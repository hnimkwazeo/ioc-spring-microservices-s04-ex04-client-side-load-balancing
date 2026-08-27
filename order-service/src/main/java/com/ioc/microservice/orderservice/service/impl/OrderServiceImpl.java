package com.ioc.microservice.orderservice.service.impl;

import com.ioc.microservice.orderservice.dto.OrderRequestDTO;
import com.ioc.microservice.orderservice.dto.OrderResponseDTO;
import com.ioc.microservice.orderservice.entity.Order;
import com.ioc.microservice.orderservice.exception.OrderNotFoundException;
import com.ioc.microservice.orderservice.repository.OrderRepository;
import com.ioc.microservice.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final DiscoveryClient discoveryClient;

    private final RestTemplate restTemplate;

    private static final BigDecimal SIMULATED_UNIT_PRICE = BigDecimal.valueOf(100.0);

    private final OrderRepository orderRepository;

    @Override
    public OrderResponseDTO create(OrderRequestDTO request) {
        BigDecimal totalAmount = SIMULATED_UNIT_PRICE.multiply(BigDecimal.valueOf(request.getQuantity()));

        Order order = Order.builder()
                .customerId(request.getCustomerId())
                .productId(request.getProductId())
                .orderDate(LocalDateTime.now())
                .totalAmount(totalAmount)
                .build();

        Order saved = orderRepository.save(order);
        return toResponse(saved);
    }

    @Override
    public OrderResponseDTO findById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
        return toResponse(order);
    }

    @Override
    public String callProductService() {
        List<ServiceInstance> instances = discoveryClient.getInstances("product-service");

        if (instances == null || instances.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "503 Service Unavailable: Không tìm thấy instance nào của product-service!"
            );
        }

        ServiceInstance instance = instances.get(0);

        String url = instance.getUri().toString() + "/api/v1/products";

        return restTemplate.getForObject(url, String.class);
    }

    @Override
    public String callProductServiceV2() {
        String targetUrl = "http://product-service/api/v1/products";
        return restTemplate.getForObject(targetUrl, String.class);
    }
    private OrderResponseDTO toResponse(Order order) {
        return OrderResponseDTO.builder()
                .id(order.getId())
                .customerId(order.getCustomerId())
                .productId(order.getProductId())
                .orderDate(order.getOrderDate())
                .totalAmount(order.getTotalAmount())
                .build();
    }
}
