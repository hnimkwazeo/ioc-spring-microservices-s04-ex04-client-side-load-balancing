package com.ioc.microservice.orderservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequestDTO {

    @NotNull(message = "customerId must not be null")
    private Long customerId;

    @NotNull(message = "productId must not be null")
    private Long productId;

    @Min(value = 1, message = "Quantity must be greater than 0")
    private int quantity;
}
