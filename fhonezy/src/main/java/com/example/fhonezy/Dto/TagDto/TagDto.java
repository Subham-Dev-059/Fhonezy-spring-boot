package com.example.fhonezy.Dto.TagDto;

import com.example.fhonezy.Entities.Products;
import jakarta.persistence.ManyToMany;

import java.util.List;

public class TagDto {
    private Long id;
    private String name;
    private String slug;
    private List<Products> products;
}
