package com.example.fhonezy.Dto.SubCategoryDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubCategoryResponseDto {
    private Long id;
    private String name;
    private String slug;
    private Long categoryId;
    private String categoryName;
    private String storeSlug;
    private String storeName;
}
