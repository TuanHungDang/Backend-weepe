package com.example.weepe_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.weepe_service.dto.product.BrandDto;
import com.example.weepe_service.entity.product.Brand;

@Mapper(componentModel = "spring")
public interface BrandMapper {
    BrandDto toDto(Brand brand);

    @Mapping(target = "name")
    @Mapping(target = "logoUrl")
    @Mapping(target = "country")
    @Mapping(target = "description")
    @Mapping(target = "createdAt")
    @Mapping(target = "updatedAt")
    Brand toEntity(BrandDto brandDto);
}
