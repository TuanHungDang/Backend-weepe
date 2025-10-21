package com.example.weepe_service.dto.product;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import com.example.weepe_service.entity.product.Brand;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
    private UUID id;
    private Brand brand;
    private String name;
    private String slug;
    private ProductCategoryDto categoryDto;
    private String sku;
    private String styleCode;
    private String colorway;
    private LocalDate releaseDate;
    private String description;
    private String thumnail;
    private Boolean verified;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
}
