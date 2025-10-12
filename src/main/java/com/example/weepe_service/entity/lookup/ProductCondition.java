package com.example.weepe_service.entity.lookup;

import com.example.weepe_service.entity.common.BaseLookupEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;


@Entity
@Table(name = "product_conditions")
public class ProductCondition extends BaseLookupEntity {}
