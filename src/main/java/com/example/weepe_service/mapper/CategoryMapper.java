package com.example.weepe_service.mapper;



import java.util.Collections;
import java.util.List;

import org.mapstruct.Mapper;

import com.example.weepe_service.dto.product.ProductCategoryDto;
import com.example.weepe_service.entity.lookup.ProductCategory;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    ProductCategory toEntity(ProductCategoryDto dto);
    ProductCategoryDto toDto(ProductCategory entity);

        default List<ProductCategoryDto> toDtoList(List<ProductCategory> entities) {
        if (entities == null || entities.isEmpty())
            return Collections.emptyList();
        return entities.stream().map(this::toDto).toList();
    }
}
