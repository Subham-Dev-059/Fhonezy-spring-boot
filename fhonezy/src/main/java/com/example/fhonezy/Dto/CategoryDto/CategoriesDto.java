package com.example.fhonezy.Dto.CategoryDto;

import com.example.fhonezy.Dto.StoreSummaryDto;
import com.example.fhonezy.Dto.SubCategoryDto.SubCategoriesDto;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Data
@RequiredArgsConstructor
public class CategoriesDto {

    private Long id;

    private String name;

    private String slug;

    @JsonIgnore
    private List<SubCategoriesDto> subcategories;

    private StoreSummaryDto storeDetails;
}
