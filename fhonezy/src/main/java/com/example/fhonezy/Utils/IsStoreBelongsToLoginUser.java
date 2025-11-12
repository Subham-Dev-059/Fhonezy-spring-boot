package com.example.fhonezy.Utils;

import com.example.fhonezy.Context.StoreContextHolder;
import com.example.fhonezy.Entities.StoreDetails;
import com.example.fhonezy.Entities.User;
import com.example.fhonezy.Exception.ResourceNotFound;
import com.example.fhonezy.Exception.StoreAccessDeniedError;
import com.example.fhonezy.Repository.StoreDetailsRepository;
import com.example.fhonezy.Services.StoreDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.nio.file.AccessDeniedException;
import java.util.Arrays;

@Component("isStoreBelongsToLoginUser")
@RequiredArgsConstructor
public class IsStoreBelongsToLoginUser {

    private final StoreDetailsRepository storeDetailsRepository;
    private final StoreDetailsService storeDetailsService;

    public boolean matchStoreAndUser() {
        String storeSlug = StoreContextHolder.getSlug();
//        Checking If Store Is Active then only allow to perform operation
        boolean isActive = storeDetailsService.checkIfStoreIsActive(storeSlug);
        if(!isActive){
            throw new ResourceNotFound("Store is not active. Please contact Admin");
        }
        User loggedInUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//        System.out.println(Arrays.toString(loggedInUser.getRoles().toArray()));
        System.out.println("Authorities: " + loggedInUser.getAuthorities());
        StoreDetails getStores = storeDetailsRepository.findByStoreSlugAndOwnerId(storeSlug, loggedInUser.getId());
        System.out.println(getStores);
        return getStores != null;
    }

}
