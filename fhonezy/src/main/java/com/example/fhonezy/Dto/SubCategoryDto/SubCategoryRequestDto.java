package com.example.fhonezy.Dto.SubCategoryDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubCategoryRequestDto {
    private String name;
    private Long categoryId;
    private Long storeId;
}
