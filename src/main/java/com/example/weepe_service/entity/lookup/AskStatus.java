package com.example.weepe_service.entity.lookup;

import com.example.weepe_service.entity.common.BaseLookupEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "ask_statuses")
public class AskStatus extends BaseLookupEntity{}
