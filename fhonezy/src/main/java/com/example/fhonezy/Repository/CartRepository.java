package com.example.fhonezy.Repository;

import com.example.fhonezy.Entities.Cart;
import com.example.fhonezy.Entities.StoreDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUserId(Long userId);

    Optional<Cart> findByUserIdAndStore(Long userId, StoreDetails storeDetails);
}