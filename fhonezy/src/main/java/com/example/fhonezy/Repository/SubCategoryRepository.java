package com.example.fhonezy.Repository;

import com.example.fhonezy.Entities.SubCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubCategoryRepository extends JpaRepository<SubCategories, Long> {
}
