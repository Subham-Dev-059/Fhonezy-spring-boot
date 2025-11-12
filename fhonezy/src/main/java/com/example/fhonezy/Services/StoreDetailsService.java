package com.example.fhonezy.Services;

import com.example.fhonezy.Dto.NewStoreRequestDto;
import com.example.fhonezy.Dto.StoreDetailsDto;
import com.example.fhonezy.Entities.StoreDetails;

public interface StoreDetailsService {
    StoreDetailsDto registerNewStore(NewStoreRequestDto storeDto);
    StoreDetailsDto deactivateStore(String slug);
    StoreDetailsDto activateStore(String slug);
    StoreDetailsDto findStoreById(Long storeId);
    StoreDetails findByStoreHeader();
    StoreDetails findIfUserAndCurrentStoreMatches();
    Boolean checkIfStoreIsActive(String slug);
}
