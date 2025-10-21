package com.example.weepe_service.service.product.impl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.weepe_service.dto.product.BrandDto;
import com.example.weepe_service.entity.product.Brand;
import com.example.weepe_service.exception.UploadFailedException;
import com.example.weepe_service.mapper.BrandMapper;
import com.example.weepe_service.repository.BrandRepository;
import com.example.weepe_service.service.CloudinaryService;
import com.example.weepe_service.service.product.BrandService;

import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException; // Dùng exception chuẩn hoặc custom
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {
    
    private final CloudinaryService cloudinaryService;
    private final BrandMapper brandMapper;
    private final BrandRepository brandRepository;

    @Transactional(rollbackFor = Exception.class)
    public BrandDto createBrand(MultipartFile logoFile, BrandDto brandDto) throws Exception {
        
        if (logoFile == null || logoFile.isEmpty()) {
            throw new IllegalArgumentException("logoFile là bắt buộc"); 
        }

        String logoUrl;
        try {
            logoUrl = cloudinaryService.logoBrand(logoFile);
        } catch (Exception e) {
            log.error("Upload logo lên Cloudinary thất bại: {}", e.getMessage(), e);
            throw new UploadFailedException("Upload logo thất bại, vui lòng thử lại sau.", e);
        }

        Brand entity = brandMapper.toEntity(brandDto);
        entity.setLogoUrl(logoUrl);

        LocalDateTime now = LocalDateTime.now();
        if (entity.getCreatedAt() == null) {
            entity.setCreatedAt(now);
        }
        entity.setUpdatedAt(now);
        
        Brand savedEntity = brandRepository.save(entity); 
        
        return brandMapper.toDto(savedEntity); 
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public BrandDto updateBrand(UUID BrandId ,MultipartFile logoFile, BrandDto brandDto) throws Exception {
        Brand existingBrand = brandRepository.findById(BrandId)
                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy thương hiệu với ID: " + BrandId));

        if (logoFile != null && !logoFile.isEmpty()) {
            String oldLogoUrl = existingBrand.getLogoUrl();

            String newLogoUrl;
            try {
                newLogoUrl = cloudinaryService.logoBrand(logoFile);
            } catch (Exception e) {
                log.error("Upload logo mới lên Cloudinary thất bại: {}", e.getMessage(), e);
                throw new UploadFailedException("Upload logo mới thất bại, vui lòng thử lại sau.", e);
            }
            
            existingBrand.setLogoUrl(newLogoUrl);

            if (oldLogoUrl != null && !oldLogoUrl.isEmpty()) {
                try {
                    cloudinaryService.deleteImageByUrl(oldLogoUrl); 
                } catch (Exception e) {
                    log.warn("Không thể xóa logo cũ trên Cloudinary. URL: {}. Lỗi: {}", oldLogoUrl, e.getMessage());
                }
            }
        }
        // Sử dụng mapper để cập nhật các trường từ DTO
        brandMapper.updateEntityFromDto(brandDto, existingBrand);
        Brand updatedBrand = brandRepository.save(existingBrand);
        return brandMapper.toDto(updatedBrand);
    }
}