package com.example.weepe_service.service.product.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.weepe_service.dto.product.ProductCategoryDto;
import com.example.weepe_service.entity.lookup.ProductCategory;
import com.example.weepe_service.mapper.CategoryMapper;
import com.example.weepe_service.repository.CategoryRepository;
import com.example.weepe_service.service.product.CategoryService;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements CategoryService {

    private final CategoryMapper categoryMapper;
    private final CategoryRepository categoryRepository;

    @Transactional(rollbackFor = Exception.class)
    public ProductCategoryDto createCategory(ProductCategoryDto productCategoryDto) {

        ProductCategory entity = categoryMapper.toEntity(productCategoryDto);
        ProductCategory savedEntity = categoryRepository.save(entity);
        return categoryMapper.toDto(savedEntity);
    }

    @Override
    public List<ProductCategoryDto> getAllCategories() {
        List<ProductCategory> productCategories = categoryRepository.findAll();
        return categoryMapper.toDtoList(productCategories);
    }
}

