package com.example.weepe_service.service.product.impl;

import com.example.weepe_service.dto.product.ProductDto;
import com.example.weepe_service.entity.product.Products;
import com.example.weepe_service.exception.UploadFailedException;
import com.example.weepe_service.mapper.ProductMapper;
import com.example.weepe_service.repository.ProductRepository;
import com.example.weepe_service.service.CloudinaryService;
import com.example.weepe_service.service.product.ProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CloudinaryService cloudinaryService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProductDto createProduct(ProductDto productDto, MultipartFile thumbnail) throws Exception {
        log.info("Creating new product with name: {}", productDto.getName());

        Products product = productMapper.toEntity(productDto);

        if (thumbnail != null && !thumbnail.isEmpty()) {
            try {
                // Giả sử bạn có một phương thức tương tự logoBrand cho thumbnail sản phẩm
                String thumbnailUrl = cloudinaryService.logoBrand(thumbnail); // Cần tạo phương thức riêng cho product thumbnail
                product.setThumnail(thumbnailUrl);
            } catch (Exception e) {
                log.error("Failed to upload product thumbnail to Cloudinary: {}", e.getMessage(), e);
                throw new UploadFailedException("Upload thumbnail thất bại.", e);
            }
        }

        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());

        Products savedProduct = productRepository.save(product);
        log.info("Successfully created product with ID: {}", savedProduct.getId());
        return productMapper.toDto(savedProduct);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProductDto updateProduct(UUID productId, ProductDto productDto, MultipartFile thumbnail) throws Exception {
        log.info("Updating product with ID: {}", productId);
        Products existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy sản phẩm với ID: " + productId));

        // Xử lý upload thumbnail mới nếu có
        if (thumbnail != null && !thumbnail.isEmpty()) {
            String oldThumbnailUrl = existingProduct.getThumnail();
            try {
                String newThumbnailUrl = cloudinaryService.logoBrand(thumbnail); // Tương tự, dùng phương thức phù hợp
                existingProduct.setThumnail(newThumbnailUrl);
                // Xóa ảnh cũ nếu có
                if (oldThumbnailUrl != null && !oldThumbnailUrl.isEmpty()) {
                    cloudinaryService.deleteImageByUrl(oldThumbnailUrl);
                }
            } catch (Exception e) {
                log.error("Failed to update product thumbnail on Cloudinary: {}", e.getMessage(), e);
                throw new UploadFailedException("Upload thumbnail mới thất bại.", e);
            }
        }

        // Cập nhật các trường khác từ DTO
        productMapper.updateEntityFromDto(productDto, existingProduct);
        existingProduct.setUpdatedAt(LocalDateTime.now());

        Products updatedProduct = productRepository.save(existingProduct);
        log.info("Successfully updated product with ID: {}", updatedProduct.getId());
        return productMapper.toDto(updatedProduct);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductDto getProductById(UUID productId) {
        return productRepository.findById(productId)
                .map(productMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("Không tìm thấy sản phẩm với ID: " + productId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductDto> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable).map(productMapper::toDto);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProduct(UUID productId) {
        // Cần xử lý xóa ảnh trên cloudinary và các quan hệ khác trước khi xóa product
        log.warn("Deleting product with ID: {}. This is a hard delete.", productId);
        productRepository.deleteById(productId);
    }
}