package com.example.fhonezy.Utils;

import com.example.fhonezy.Repository.CategoryRepository;
import com.example.fhonezy.Services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SiteOwnerShipSecurityForCategory {
    private final CategoryService categoryService;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;


}
