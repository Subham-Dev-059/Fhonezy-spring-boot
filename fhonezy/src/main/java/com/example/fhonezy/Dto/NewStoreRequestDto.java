package com.example.fhonezy.Dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class NewStoreRequestDto {
    private String email;
    private String storeName;
    private boolean isActive;
}
