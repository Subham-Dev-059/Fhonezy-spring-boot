package com.example.fhonezy.Repository;

import com.example.fhonezy.Entities.Order;
import com.example.fhonezy.Entities.StoreDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);

    Optional<Order> findByUserIdAndStore(Long userId, StoreDetails storeDetails);
}