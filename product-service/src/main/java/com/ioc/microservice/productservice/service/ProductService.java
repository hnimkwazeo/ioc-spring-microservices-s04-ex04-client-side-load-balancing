package com.ioc.microservice.productservice.service;

import com.ioc.microservice.productservice.dto.ProductRequestDTO;
import com.ioc.microservice.productservice.dto.ProductResponseDTO;

import java.util.List;

public interface ProductService {

    ProductResponseDTO create(ProductRequestDTO request);

    ProductResponseDTO findById(Long id);

    List<ProductResponseDTO> findAll();
}
