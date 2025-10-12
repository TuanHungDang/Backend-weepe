package com.example.weepe_service.entity.lookup;

import com.example.weepe_service.entity.common.BaseLookupEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "product_categories")
public class ProductCategory extends BaseLookupEntity {}
