package com.example.weepe_service.service.product;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.weepe_service.dto.product.BrandDto;

@Service
public interface BrandService {
    BrandDto createBrand(MultipartFile logoFile, BrandDto brandDto) throws Exception; 
    BrandDto updateBrand(UUID brandId,MultipartFile logoFile, BrandDto brandDto) throws Exception; 
}
