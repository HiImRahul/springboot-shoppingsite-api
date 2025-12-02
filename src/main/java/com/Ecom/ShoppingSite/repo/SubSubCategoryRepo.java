package com.Ecom.ShoppingSite.repo;

import com.Ecom.ShoppingSite.model.SubSubCategoryModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SubSubCategoryRepo extends JpaRepository<SubSubCategoryModel, Long> {
}
