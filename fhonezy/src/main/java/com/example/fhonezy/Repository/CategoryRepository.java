package com.example.fhonezy.Repository;

import com.example.fhonezy.Entities.Categories;
import com.example.fhonezy.Entities.StoreDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Categories, Long> {
    List<Categories> findByStoreDetails(StoreDetails storeDetails);

//    Categories findByIdAndStoreDetails(Long categoryId, StoreDetails storeDetails);
}
