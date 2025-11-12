package com.example.fhonezy.Services.Impl;

import com.example.fhonezy.Dto.OrderDto.OrderRequestDto;
import com.example.fhonezy.Dto.OrderDto.OrderResponseDto;
import com.example.fhonezy.Dto.OrderItemDto.OrderItemResponseDto;
import com.example.fhonezy.Entities.Order;
import com.example.fhonezy.Entities.OrderItem;
import com.example.fhonezy.Entities.Products;
import com.example.fhonezy.Entities.StoreDetails;
import com.example.fhonezy.Exception.ResourceNotFound;
import com.example.fhonezy.Repository.OrderItemRepository;
import com.example.fhonezy.Repository.OrderRepository;
import com.example.fhonezy.Repository.ProductRepository;
import com.example.fhonezy.Services.OrderService;
import com.example.fhonezy.Services.StoreDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productsRepository;
    private final StoreDetailsService storeDetailsService;

    @Override
    public OrderResponseDto placeOrder(OrderRequestDto dto) {
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        List<OrderItem> items = dto.getOrderItems().stream().map(item -> {
            Products product = productsRepository.findById(item.getProductId())
                    .orElseThrow(() -> new ResourceNotFound("Product not found"));
            return OrderItem.builder()
                    .product(product)
                    .quantity(item.getQuantity())
                    .price(product.getPrice())
                    .build();
        }).collect(Collectors.toList());

        BigDecimal total = items.stream()
                .map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
                .userId(dto.getUserId())
                .store(storeDetails)
                .status("PENDING")
                .paymentMethod(dto.getPaymentMethod())
                .shippingAddress(dto.getShippingAddress())
                .createdAt(LocalDateTime.now())
                .totalAmount(total)
                .orderItems(items)
                .build();

        items.forEach(i -> i.setOrder(order));
        Order saved = orderRepository.save(order);

        return toOrderResponse(saved);
    }

    @Override
    public List<OrderResponseDto> getOrdersByUserId(Long userId) {
        List<? extends GrantedAuthority> roles = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().toList();
        boolean isAdminOrModerator = roles.stream()
//                .map(GrantedAuthority::getAuthority)
                .map(authority -> authority.getAuthority())
                .anyMatch(role -> role.equals("ROLE_ADMIN") || role.equals("ROLE_MODERATOR"));

        if (isAdminOrModerator) {
            return orderRepository.findByUserId(userId).stream()
                    .map(this::toOrderResponse)
                    .collect(Collectors.toList());
        }
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        return orderRepository.findByUserIdAndStore(userId, storeDetails).stream()
                .map(this::toOrderResponse)
                .collect(Collectors.toList());
    }

    private OrderResponseDto toOrderResponse(Order order) {
        return OrderResponseDto.builder()
                .id(order.getId())
                .userId(order.getUserId())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .shippingAddress(order.getShippingAddress())
                .paymentMethod(order.getPaymentMethod())
                .createdAt(order.getCreatedAt())
                .orderItems(order.getOrderItems().stream().map(i -> OrderItemResponseDto.builder()
                        .productId(i.getProduct().getId())
                        .productTitle(i.getProduct().getTitle())
                        .price(i.getPrice())
                        .quantity(i.getQuantity())
                        .build()).collect(Collectors.toList()))
                .build();
    }
}
