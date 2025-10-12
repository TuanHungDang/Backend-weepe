package com.example.weepe_service.entity.lookup;

import com.example.weepe_service.entity.common.BaseLookupEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "market_statuses")
public class MarketStatus extends BaseLookupEntity {}
