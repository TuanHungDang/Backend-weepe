package com.example.weepe_service.service.product;

import com.example.weepe_service.dto.product.ProductDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public interface ProductService {
    ProductDto createProduct(ProductDto productDto, MultipartFile thumbnail) throws Exception;

    ProductDto updateProduct(UUID productId, ProductDto productDto, MultipartFile thumbnail) throws Exception;

    ProductDto getProductById(UUID productId);

    Page<ProductDto> getAllProducts(Pageable pageable);

    void deleteProduct(UUID productId);
}