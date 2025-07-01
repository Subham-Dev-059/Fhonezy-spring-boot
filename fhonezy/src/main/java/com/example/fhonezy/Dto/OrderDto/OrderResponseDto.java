package com.example.fhonezy.Dto.OrderDto;

import com.example.fhonezy.Dto.OrderItemDto.OrderItemResponseDto;
import com.example.fhonezy.Dto.StoreSummaryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponseDto {
    private Long id;
    private Long userId;
    private StoreSummaryDto store;
    private BigDecimal totalAmount;
    private String status;
    private String shippingAddress;
    private String paymentMethod;
    private LocalDateTime createdAt;
    private List<OrderItemResponseDto> orderItems;
}