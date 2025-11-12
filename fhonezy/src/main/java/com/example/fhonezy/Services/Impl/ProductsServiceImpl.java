package com.example.fhonezy.Services.Impl;

import com.example.fhonezy.Dto.ProductsDto.ProductRequestDto;
import com.example.fhonezy.Dto.ProductsDto.ProductResponseDto;
import com.example.fhonezy.Dto.ProductsDto.ProductsDto;
import com.example.fhonezy.Entities.Products;
import com.example.fhonezy.Entities.StoreDetails;
import com.example.fhonezy.Entities.SubCategories;
import com.example.fhonezy.Exception.ResourceNotFound;
import com.example.fhonezy.Repository.ProductRepository;
import com.example.fhonezy.Repository.SubCategoryRepository;
import com.example.fhonezy.Services.ProductService;
import com.example.fhonezy.Services.StoreDetailsService;
import com.example.fhonezy.Utils.SlugGenerator;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductsServiceImpl implements ProductService {
    private final StoreDetailsService storeDetailsService;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final SubCategoryRepository subCategoryRepository;
    @Override
    public List<ProductResponseDto> getAllProductsByStoreSlug() {
        List<? extends GrantedAuthority> roles = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().toList();
        boolean isAdminOrModerator = roles.stream()
//                .map(GrantedAuthority::getAuthority)
                .map(authority -> authority.getAuthority())
                .anyMatch(role -> role.equals("ROLE_ADMIN") || role.equals("ROLE_MODERATOR"));

        if (isAdminOrModerator) {
            List<Products> products = productRepository.findAll();
            return products.stream().map(products1 -> modelMapper.map(products1, ProductResponseDto.class)).collect(Collectors.toList());
        }
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        List<Products> products = productRepository.findByStoreDetails(storeDetails);
        return products.stream().map(products1 -> modelMapper.map(products1, ProductResponseDto.class)).collect(Collectors.toList());
    }

    @Override
    public ProductResponseDto getProductsByIdAndSlug(Long id) {
        List<? extends GrantedAuthority> roles = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().toList();
        boolean isAdminOrModerator = roles.stream()
//                .map(GrantedAuthority::getAuthority)
                .map(authority -> authority.getAuthority())
                .anyMatch(role -> role.equals("ROLE_ADMIN") || role.equals("ROLE_MODERATOR"));

        if (isAdminOrModerator) {
            Products products = productRepository.findById(id).orElseThrow(
                    ()->new ResourceNotFound("Product Not Found With Id :" + id)
            );
            return modelMapper.map(products, ProductResponseDto.class);
        }
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        Products products = productRepository.findByIdAndStoreDetails(id, storeDetails).orElseThrow(
                ()->new ResourceNotFound("Product Not Found With Id :" + id)
        );
        return modelMapper.map(products, ProductResponseDto.class);
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        List<? extends GrantedAuthority> roles = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().toList();
        boolean isAdminOrModerator = roles.stream()
//                .map(GrantedAuthority::getAuthority)
                .map(authority -> authority.getAuthority())
                .anyMatch(role -> role.equals("ROLE_ADMIN") || role.equals("ROLE_MODERATOR"));

        if (isAdminOrModerator) {
            List<Products> products = productRepository.findAll();
            return products.stream().map(products1 -> modelMapper.map(products1, ProductResponseDto.class)).collect(Collectors.toList());
        }
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        List<Products> products = productRepository.findAllByStoreDetails(storeDetails);
        return products.stream().map(products1 -> modelMapper.map(products1, ProductResponseDto.class)).collect(Collectors.toList());
    }

    @Override
    public ProductResponseDto createProducts(ProductRequestDto productRequestDto) {
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        SubCategories subCategories = subCategoryRepository.findByIdAndStoreDetails(productRequestDto.getSubcategoryId(), storeDetails).orElseThrow(
                ()->new ResourceNotFound("Subcategory Not Found")
        );
        Products products = Products.builder()
                .title(productRequestDto.getTitle())
                .slug(SlugGenerator.generateSlug(productRequestDto.getTitle()))
                .description(productRequestDto.getDescription())
                .subcategory(subCategories)
                .price(productRequestDto.getPrice())
                .stock(productRequestDto.getStock())
                .storeDetails(storeDetails)
                .build();
        Products savedProducts = productRepository.save(products);
        ProductResponseDto productsResponseDto = ProductResponseDto.builder()
                .id(savedProducts.getId())
                .title(savedProducts.getTitle())
                .slug(savedProducts.getSlug())
                .description(savedProducts.getDescription())
                .price(savedProducts.getPrice())
                .stock(savedProducts.getStock())
                .subcategoryId(subCategories.getId())
                .subcategoryName(subCategories.getName())
                .categoryId(subCategories.getCategory().getId())
                .categoryName(subCategories.getCategory().getName())
                .storeName(storeDetails.getStoreName())
                .storeSlug(storeDetails.getStoreSlug())
                .build();
        return productsResponseDto;
    }

    @Override
    public ProductResponseDto partialUpdateProductsById(Map<String, Object> productsDto, Long productId) {
        return null;
    }

    @Override
    public ProductResponseDto updateProductById(ProductRequestDto productRequestDto, Long productId) {
        StoreDetails storeDetails = storeDetailsService.findByStoreHeader();
        Products products = productRepository.findByIdAndStoreDetails(productId,storeDetails).orElseThrow(
                ()-> new ResourceNotFound("Product Not Found With Id: "+productId)
        );
        SubCategories subCategories = subCategoryRepository.findById(productRequestDto.getSubcategoryId()).orElseThrow(
                ()->new ResourceNotFound("SubCategory Not Found With Id :"+productRequestDto.getSubcategoryId())
        );
        Products updatedProduct = Products.builder()
                .id(productId)
                .title(productRequestDto.getTitle())
                .slug(SlugGenerator.generateSlug(productRequestDto.getTitle()))
                .description(productRequestDto.getDescription())
                .stock(productRequestDto.getStock())
                .price(productRequestDto.getPrice())
                .subcategory(subCategories)
                .storeDetails(storeDetails)
                .build();
        Products savedProducts = productRepository.save(updatedProduct);

        return ProductResponseDto.builder()
                .id(savedProducts.getId())
                .title(savedProducts.getTitle())
                .slug(savedProducts.getSlug())
                .description(savedProducts.getDescription())
                .stock(savedProducts.getStock())
                .price(savedProducts.getPrice())
                .subcategoryId(savedProducts.getSubcategory().getId())
                .subcategoryName(savedProducts.getSubcategory().getName())
                .categoryId(subCategories.getCategory().getId())
                .categoryName(subCategories.getCategory().getName())
                .storeName(savedProducts.getStoreDetails().getStoreName())
                .storeSlug(savedProducts.getStoreDetails().getStoreSlug())
                .build();
        }

    @Override
    public boolean deleteProductById(Long productId) {
        return false;
    }
}
