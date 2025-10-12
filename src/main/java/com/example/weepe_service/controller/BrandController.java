package com.example.weepe_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.weepe_service.dto.product.BrandDto;
import com.example.weepe_service.service.product.BrandService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/brands")
public class BrandController {
    private final BrandService brandService;
     
    @PostMapping(value = "/createBrand", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Object> createBrand(
        @RequestParam("logoFile") MultipartFile logoFile,
        @RequestParam(value = "name", required = false) String name,
        @RequestParam(value = "country", required = false) String country,
        @RequestParam(value = "description") String description) throws Exception{
            
            BrandDto meta = BrandDto.builder()
            .name(name)
            .country(country)
            .description(description)
            .build();

        BrandDto createBrandDto = brandService.createBrand(logoFile, meta );
        return ResponseEntity.status(HttpStatus.CREATED).body(createBrandDto); 
        }
}
