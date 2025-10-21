package com.example.weepe_service.mapper;

import java.util.Collections;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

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

    default List<BrandDto> toDtoList(List<Brand> entities) {
        if (entities == null || entities.isEmpty())
            return Collections.emptyList();
        return entities.stream().map(this::toDto).toList();
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "logoUrl", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromDto(BrandDto dto, @MappingTarget Brand entity);
}
