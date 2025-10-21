package com.example.weepe_service.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.weepe_service.entity.lookup.ProductCategory;

@Repository
public interface CategoryRepository extends JpaRepository<ProductCategory, UUID> {
    Optional<ProductCategory> findByid(UUID id);
    void deleteByid(UUID id);
}
