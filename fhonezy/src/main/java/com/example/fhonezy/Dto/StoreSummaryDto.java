package com.example.fhonezy.Dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StoreSummaryDto {
    private Long id;
    private String storeName;
    private String storeSlug;
    private boolean isActive;
}
