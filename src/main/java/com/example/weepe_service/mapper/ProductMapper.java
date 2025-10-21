package com.example.weepe_service.mapper;

import com.example.weepe_service.dto.product.ProductDto;
import com.example.weepe_service.entity.product.Products;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class})
public interface ProductMapper {

    @Mapping(source = "category", target = "categoryDto")
    
    ProductDto toDto(Products products);

    @Mapping(source = "categoryDto", target = "category")
    
    Products toEntity(ProductDto productDto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDto(ProductDto dto, @MappingTarget Products entity);
}
