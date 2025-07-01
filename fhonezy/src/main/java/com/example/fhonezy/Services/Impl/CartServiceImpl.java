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
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productsRepository;
    private final StoreDetailsService storeDetailsService;

    @Override
    public CartResponseDto createOrUpdateCart(CartRequestDto dto) {
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        Cart cart = cartRepository.findByUserId(dto.getUserId())
                .orElse(Cart.builder()
                        .userId(dto.getUserId())
                        .build());

        // Clear existing items
        if (cart.getItems() != null) {
            cart.getItems().clear();
        }

        List<CartItem> items = dto.getItems().stream().map(itemDto -> {
            Products product = productsRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new ResourceNotFound("Product not found"));
            return CartItem.builder()
                    .product(product)
                    .quantity(itemDto.getQuantity())
                    .price(product.getPrice())
                    .cart(cart)
                    .build();
        }).collect(Collectors.toList());

        BigDecimal total = items.stream()
                .map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        cart.setItems(items);
        cart.setTotalAmount(total);
        cart.setStore(storeDetails);

        Cart saved = cartRepository.save(cart);

        return toCartResponse(saved);
    }

    @Override
    public CartResponseDto getCartByUserId(Long userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFound("Cart not found"));
        return toCartResponse(cart);
    }

    @Override
    public void clearCart(Long userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFound("Cart not found"));
        cartRepository.delete(cart);
    }

    private CartResponseDto toCartResponse(Cart cart) {
        return CartResponseDto.builder()
                .id(cart.getId())
                .userId(cart.getUserId())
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
