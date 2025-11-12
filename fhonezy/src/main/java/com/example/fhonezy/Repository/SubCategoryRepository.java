package com.example.fhonezy.Repository;

import com.example.fhonezy.Entities.StoreDetails;
import com.example.fhonezy.Entities.SubCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubCategoryRepository extends JpaRepository<SubCategories, Long> {
    List<SubCategories> findByStoreDetails(StoreDetails storeDetails);

    Optional<SubCategories> findByIdAndStoreDetails(Long subCategoryId, StoreDetails storeDetails);
}
