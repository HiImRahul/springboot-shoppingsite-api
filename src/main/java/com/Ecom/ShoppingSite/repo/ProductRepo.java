package com.Ecom.ShoppingSite.repo;

import com.Ecom.ShoppingSite.model.ProductsModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<ProductsModel, Integer> {

    @Query("SELECT p FROM ProductsModel p WHERE " +
            "(LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%')) OR :search IS NULL) " +
            "AND (" +
            "  (:category IS NULL OR p.subSubCategory.subCategory.category.id = :category) " +
            "  OR (:subCategory IS NULL OR p.subSubCategory.subCategory.id = :subCategory) " +
            "  OR (:subSubCategory IS NULL OR p.subSubCategory.id = :subSubCategory)" +
            ")")

    Page<ProductsModel> findByFilters(String search,
                                      Long category,
                                      Long subCategory,
                                      Long subSubCategory,
                                      Pageable pageable);

}