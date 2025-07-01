package com.example.fhonezy.Dto.TagDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TagResponseDto {
    private Long id;
    private String name;
    private String slug;
}
