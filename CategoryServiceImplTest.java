package com.example.weepe_service.service.product.impl;

import com.example.weepe_service.dto.product.ProductCategoryDto;
import com.example.weepe_service.entity.lookup.ProductCategory;
import com.example.weepe_service.mapper.CategoryMapper;
import com.example.weepe_service.repository.CategoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceImplTest {

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private CategoryMapper categoryMapper;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    private ProductCategoryDto categoryDto;
    private ProductCategory category;

    @BeforeEach
    void setUp() {
        categoryDto = new ProductCategoryDto();
        categoryDto.setId(1L);
        categoryDto.setName("Electronics");

        category = new ProductCategory();
        category.setId(1L);
        category.setName("Electronics");
    }

    @Test
    @DisplayName("Test createCategory - Success")
    void createCategory_shouldReturnSavedCategoryDto() {
        // Arrange
        when(categoryMapper.toEntity(any(ProductCategoryDto.class))).thenReturn(category);
        when(categoryRepository.save(any(ProductCategory.class))).thenReturn(category);
        when(categoryMapper.toDto(any(ProductCategory.class))).thenReturn(categoryDto);

        // Act
        ProductCategoryDto result = categoryService.createCategory(categoryDto);

        // Assert
        assertNotNull(result);
        assertEquals(categoryDto.getName(), result.getName());
        verify(categoryRepository, times(1)).save(category);
    }

    @Test
    @DisplayName("Test getAllCategories - Success")
    void getAllCategories_shouldReturnListOfCategoryDtos() {
        // Arrange
        List<ProductCategory> categories = Collections.singletonList(category);
        List<ProductCategoryDto> categoryDtos = Collections.singletonList(categoryDto);

        when(categoryRepository.findAll()).thenReturn(categories);
        when(categoryMapper.toDtoList(categories)).thenReturn(categoryDtos);

        // Act
        List<ProductCategoryDto> result = categoryService.getAllCategories();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(categoryDto.getName(), result.get(0).getName());
        verify(categoryRepository, times(1)).findAll();
    }
}