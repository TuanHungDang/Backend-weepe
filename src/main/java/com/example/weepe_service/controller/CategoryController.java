package com.example.weepe_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.weepe_service.dto.product.ProductCategoryDto;
import com.example.weepe_service.service.product.CategoryService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/category")
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping(value = "/createCategory")
    public ResponseEntity<Object> createCategory(
        @RequestParam(value = "name", required = false) String name
    ) throws Exception{
        ProductCategoryDto meta = ProductCategoryDto.builder()
        .name(name)
        .build();

        ProductCategoryDto createCategoryDto = categoryService.createCategory(meta);
        return ResponseEntity.status(HttpStatus.CREATED).body(createCategoryDto);
    }

    @GetMapping
    public ResponseEntity<List<ProductCategoryDto>> getAllCategories() {
        List<ProductCategoryDto> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }
}
