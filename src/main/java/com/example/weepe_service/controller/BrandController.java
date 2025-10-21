package com.example.weepe_service.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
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
            @RequestPart("logoFile") MultipartFile logoFile,
            @RequestPart("brandData") BrandDto brandDto) throws Exception {

        BrandDto createBrandDto = brandService.createBrand(logoFile, brandDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createBrandDto);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<BrandDto> updateBrand(
            @PathVariable UUID id,
            @RequestPart(value = "logoFile", required = false) MultipartFile logoFile,
            @RequestPart("brandData") BrandDto brandDto) throws Exception {

        BrandDto updatedBrand = brandService.updateBrand(id, logoFile, brandDto);
        return ResponseEntity.ok(updatedBrand);
    }

    
}
