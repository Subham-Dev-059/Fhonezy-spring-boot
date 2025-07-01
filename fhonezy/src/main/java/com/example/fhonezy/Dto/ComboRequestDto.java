package com.example.fhonezy.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComboRequestDto {
    private String name;
    private List<Long> productIds;
    private BigDecimal totalPrice;
    private BigDecimal discount;
}

