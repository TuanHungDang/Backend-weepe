package com.example.weepe_service.dto.product;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BrandDto {
    private UUID id;
    private String name;
    private String logoUrl;
    private String country;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
}
