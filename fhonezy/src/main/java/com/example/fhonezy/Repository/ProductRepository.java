package com.example.fhonezy.Repository;

import com.example.fhonezy.Entities.Products;
import com.example.fhonezy.Entities.StoreDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Products, Long> {
    Optional<Products> findByIdAndStoreDetails(Long id, StoreDetails storeDetails);
    List<Products> findByStoreDetails(StoreDetails storeDetails);

    List<Products> findAllByStoreDetails(StoreDetails storeDetails);
}
