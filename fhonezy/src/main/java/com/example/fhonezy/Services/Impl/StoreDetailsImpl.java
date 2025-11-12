package com.example.fhonezy.Services.Impl;

import com.example.fhonezy.Context.StoreContextHolder;
import com.example.fhonezy.Dto.NewStoreRequestDto;
import com.example.fhonezy.Dto.StoreDetailsDto;
import com.example.fhonezy.Dto.UserDto;
import com.example.fhonezy.Entities.*;
import com.example.fhonezy.Entities.StoreDetails;
import com.example.fhonezy.Entities.enums.RoleEnum;
import com.example.fhonezy.Exception.ResourceNotFound;
import com.example.fhonezy.Repository.StoreDetailsRepository;
import com.example.fhonezy.Repository.UserRepository;
import com.example.fhonezy.Services.StoreDetailsService;
import com.example.fhonezy.Utils.SlugGenerator;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StoreDetailsImpl implements StoreDetailsService {

    private final StoreDetailsRepository storeDetailsRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Transactional
    @Override
    public StoreDetailsDto registerNewStore(NewStoreRequestDto newStoreDto) {
        User user = userRepository.findByEmail(newStoreDto.getEmail()).orElseThrow(()->
                new ResourceNotFound("Cannot Register New Store As User registration is Pending "+newStoreDto.getEmail()));
        boolean checkUserRole = user.getRoles().contains(RoleEnum.STORE_OWNER);
        if(!checkUserRole){
            user.getRoles().add(RoleEnum.STORE_OWNER);
        }
        StoreDetails registerNewStore = StoreDetails.builder()
                .storeId(UUID.randomUUID().toString())
                .storeName(newStoreDto.getStoreName())
                .storeSlug(SlugGenerator.generateSlug(newStoreDto.getStoreName()))
                .owner(user)
                .isActive(true)
                .build();
        user.getStores().add(registerNewStore);

        User savedUser = userRepository.save(user);
        StoreDetails savedStore = savedUser.getStores().stream()
                .filter(s -> s.getStoreId().equals(registerNewStore.getStoreId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Store not found after saving"));
        StoreDetailsDto storeDetailsDto = modelMapper.map(savedStore, StoreDetailsDto.class);
        return storeDetailsDto;
    }

    @Transactional
    @Override
    public StoreDetailsDto deactivateStore(String slug) {
        try {
//            StoreDetails storeDetails = storeDetailsRepository.findByStoreSlug(slug).get();
            StoreDetails storeDetails = findByStoreHeader();
//            if(storeDetails == null){
//                throw new RuntimeException("Store Not Found with Name "+slug);
//            }
            storeDetails.setActive(false);
            StoreDetails savedStoreDetails = storeDetailsRepository.save(storeDetails);
            System.out.println("savedStoreDetails ====>"+savedStoreDetails);
            StoreDetailsDto storeDetailsDto = modelMapper.map(savedStoreDetails, StoreDetailsDto.class);
//            storeDetailsDto.setOwnerId(savedStoreDetails.getOwner().getId());
            return storeDetailsDto;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Transactional
    @Override
    public StoreDetailsDto activateStore(String slug) {
            try{
//                StoreDetails getStoreFromDb = storeDetailsRepository.findById(storeId).orElseThrow(()->
//                        new ResourceNotFound("Store Not Found "+storeId));
//                StoreDetails storeDetails = storeDetailsRepository.findByStoreSlug(slug).get();
//                if(storeDetails == null){
//                    throw new RuntimeException("Store Not Found with Name "+slug);
//                }
                StoreDetails storeDetails = findByStoreHeader();
                storeDetails.setActive(true);
                StoreDetails savedStoreDetails = storeDetailsRepository.save(storeDetails);
                System.out.println("savedStoreDetails ====>"+savedStoreDetails);
                StoreDetailsDto storeDetailsDto = modelMapper.map(savedStoreDetails, StoreDetailsDto.class);
//                storeDetailsDto.setOwnerId(savedStoreDetails.getOwner().getId());
                return storeDetailsDto;
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
    }

    public StoreDetailsDto mapToDto(StoreDetails entity) {
        StoreDetailsDto dto = new StoreDetailsDto();
        dto.setId(entity.getId());
        dto.setStoreId(entity.getStoreId());
        dto.setStoreName(entity.getStoreName());
        dto.setStoreSlug(entity.getStoreSlug());
        dto.setActive(entity.isActive());
        return dto;
    }

    @Override
    public StoreDetailsDto findStoreById(Long storeId) {
        StoreDetails storeDetails = storeDetailsRepository.findById(storeId).orElseThrow(()->
                new ResourceNotFound("Store Not Found "+storeId));
        System.out.println("storeDetails====>>"+storeDetails);
        return mapToDto(storeDetails);
    }

    @Override
    public StoreDetails findByStoreHeader() {
        String storeSlug = StoreContextHolder.getSlug();
        System.out.println("Store Slug "+storeSlug);
        if(storeSlug == null || storeSlug.isBlank()){
            System.out.println("Inside Store If");
            throw new ResourceNotFound("Store Slug is Missing. Please set store first");
        }
        StoreDetails storeDetails = storeDetailsRepository.findByStoreSlug(storeSlug).orElseThrow(
                ()->new ResourceNotFound("You are not allowed to access this store.....!!")
        );
        System.out.println("findByStoreHeader========>"+storeDetails.getStoreSlug());
        return storeDetails;
    }

    @Override
    public StoreDetails findIfUserAndCurrentStoreMatches() {
//        String slug = findByStoreHeader().getStoreSlug();
        String slug = StoreContextHolder.getSlug();
        System.out.println("slug======>>>"+slug);
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        System.out.println("user =======> " + user);
        StoreDetails storeDetails = storeDetailsRepository.findByOwnerIdAndStoreSlug(user.getId(), slug).orElseThrow(
                ()->new ResourceNotFound("User and Store do not match. Please pass correct store header.")
        );
        return storeDetails;
    }

    @Override
    public Boolean checkIfStoreIsActive(String slug) {
        return storeDetailsRepository.findByStoreSlug(slug).get().isActive();
    }
}
