package com.example.fhonezy.Dto.BrandDto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BrandResponseDto {
    private Long id;
    private String name;
    private String slug;
    private String description;
}
