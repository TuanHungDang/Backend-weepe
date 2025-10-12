package com.example.weepe_service.dto.lookup;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LookupResponseDto {
    private UUID id;
    private String name;
}
