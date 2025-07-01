package com.example.fhonezy.Repository;

import com.example.fhonezy.Entities.StoreDetails;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Repository
public interface StoreDetailsRepository extends JpaRepository<StoreDetails, Long> {

    @EntityGraph(attributePaths = {
//            "categories", "subCategories", "products",
            "owner"
    })
    Optional<StoreDetails> findByStoreSlug(String slug);
    @EntityGraph(attributePaths = {
//            "categories", "subCategories", "products",
            "owner"
    })
    List<StoreDetails> findByOwnerId(Long ownerId);

    Optional<StoreDetails> findByOwnerIdAndStoreSlug(Long id, String slug);

    StoreDetails findByStoreSlugAndOwnerId(String storeSlug, Long id);
}
