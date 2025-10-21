package com.example.weepe_service.service.product;

import java.util.List;

import com.example.weepe_service.dto.product.ProductCategoryDto;

public interface CategoryService {
    ProductCategoryDto createCategory(ProductCategoryDto productCategoryDto);
    List<ProductCategoryDto> getAllCategories();
}
