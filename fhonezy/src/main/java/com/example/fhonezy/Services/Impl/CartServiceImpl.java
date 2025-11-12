package com.example.fhonezy.Services.Impl;

import com.example.fhonezy.Dto.*;
import com.example.fhonezy.Dto.CartDto.CartRequestDto;
import com.example.fhonezy.Dto.CartDto.CartResponseDto;
import com.example.fhonezy.Dto.CartItemDto.CartItemResponseDto;
import com.example.fhonezy.Entities.*;
import com.example.fhonezy.Exception.ResourceNotFound;
import com.example.fhonezy.Repository.*;
import com.example.fhonezy.Services.CartService;
import com.example.fhonezy.Services.StoreDetailsService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productsRepository;
    private final StoreDetailsService storeDetailsService;
    private final ModelMapper modelMapper;

    @Override
    public CartResponseDto createOrUpdateCart(CartRequestDto dto) {
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        Cart cart = cartRepository.findByUserIdAndStore(dto.getUserId(), storeDetails)
                .orElse(Cart.builder()
                        .userId(dto.getUserId())
                        .store(storeDetails)
                        .build());

        // Clear existing items safely
        if (cart.getItems() != null) {
            cart.getItems().forEach(item -> item.setCart(null)); // Break reference for orphanRemoval
            cart.getItems().clear();
        } else {
            cart.setItems(new ArrayList<>()); // Initialize list if null
        }

        dto.getItems().forEach(itemDto -> {
//            Step 1: Check if product exist
            Products product = productsRepository.findByIdAndStoreDetails(itemDto.getProductId(), storeDetails)
                    .orElseThrow(() -> new ResourceNotFound("Product not found"));
//            Step 2: Add Items to Existing Cart or Create a new Cart List
            CartItem newItems = CartItem.builder()
                    .product(product)
                    .quantity(itemDto.getQuantity())
                    .price(product.getPrice())
                    .cart(cart)
                    .build();
            cart.getItems().add(newItems);
        });

        BigDecimal total = cart.getItems().stream()
                .map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        cart.setTotalAmount(total);

        Cart saved = cartRepository.save(cart);

        return toCartResponse(saved);
    }

    @Override
    public CartResponseDto getCartByUserId(Long userId) {
        List<? extends GrantedAuthority> roles = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().toList();
        boolean isAdminOrModerator = roles.stream()
//                .map(GrantedAuthority::getAuthority)
                .map(authority -> authority.getAuthority())
                .anyMatch(role -> role.equals("ROLE_ADMIN") || role.equals("ROLE_MODERATOR"));

        if (isAdminOrModerator) {
            Cart cart = cartRepository.findByUserId(userId)
                    .orElseThrow(() -> new ResourceNotFound("Cart not found"));
            return toCartResponse(cart);
        }
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        Cart cart = cartRepository.findByUserIdAndStore(userId, storeDetails)
                .orElseThrow(() -> new ResourceNotFound("Cart not found"));
        return toCartResponse(cart);
    }

    @Override
    public void clearCart(Long userId) {
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        Cart cart = cartRepository.findByUserIdAndStore(userId, storeDetails)
                .orElseThrow(() -> new ResourceNotFound("Cart not found"));
        cartRepository.delete(cart);
    }

    private CartResponseDto toCartResponse(Cart cart) {
        return CartResponseDto.builder()
                .id(cart.getId())
                .userId(cart.getUserId())
                .store(modelMapper.map(cart.getStore(), StoreSummaryDto.class))
                .totalAmount(cart.getTotalAmount())
                .items(cart.getItems().stream().map(item -> CartItemResponseDto.builder()
                        .productId(item.getProduct().getId())
                        .productTitle(item.getProduct().getTitle())
                        .quantity(item.getQuantity())
                        .price(item.getPrice())
                        .build()).collect(Collectors.toList()))
                .build();
    }
}
