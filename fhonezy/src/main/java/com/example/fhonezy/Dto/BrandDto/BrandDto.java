package com.example.fhonezy.Dto.BrandDto;

import com.example.fhonezy.Entities.Products;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BrandDto {
    private Long id;
    private String name;
    private String slug;
    private String description;
    private List<Products> products;
}
