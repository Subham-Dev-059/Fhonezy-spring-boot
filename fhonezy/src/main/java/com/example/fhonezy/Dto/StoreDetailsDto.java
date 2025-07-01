package com.example.fhonezy.Dto;

import com.example.fhonezy.Entities.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StoreDetailsDto {
    private Long id;

    private String storeId;

//    private Long ownerId;
    private UserDto owner;

    private String storeName;

    private String storeSlug;

    private boolean isActive;
}
