package com.example.weepe_service.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.weepe_service.entity.product.Brand;

public interface BrandRepository extends JpaRepository<Brand, UUID> {
    Optional<Brand> findByid(UUID id);
    

}
