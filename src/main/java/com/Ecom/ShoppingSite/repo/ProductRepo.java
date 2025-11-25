package com.Ecom.ShoppingSite.repo;

import com.Ecom.ShoppingSite.model.ProductsModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<ProductsModel, Integer> {
}
