package com.Ecom.ShoppingSite.service;

import com.Ecom.ShoppingSite.model.ProductsModel;
import com.Ecom.ShoppingSite.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public List<ProductsModel> getAllProducts() {
         return productRepo.findAll();
    }

    public ProductsModel getProductById(int id) {
        return productRepo.findById(id).orElse(null);
    }

    public ProductsModel SaveProducts(ProductsModel product) {
        productRepo.save(product);
        return product;
    }

    public ProductsModel UpdateProduct(ProductsModel product) {
        return productRepo.save(product);
    }
}
