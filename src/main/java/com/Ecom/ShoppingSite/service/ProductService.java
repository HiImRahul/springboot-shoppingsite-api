package com.Ecom.ShoppingSite.service;

import com.Ecom.ShoppingSite.dto.productsdto.ProductResponse;
import com.Ecom.ShoppingSite.dto.productsdto.ProductsListRequest;
import com.Ecom.ShoppingSite.model.ProductsModel;
import com.Ecom.ShoppingSite.repo.ProductRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private IdEncryptService idEncryptService;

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

    public Page<ProductResponse> getFilteredProducts(ProductsListRequest request) {
        Pageable pageable = PageRequest.of(request.getPage(), request.getSize());

        Page<ProductsModel> productsPage = productRepo.findByFilters(
                request.getSearch(),
                request.getCategory(),
                request.getSubCategory(),
                request.getSubSubCategory(),
                pageable
        );

        return productsPage.map(product -> {
            ProductResponse dto = new ProductResponse();
            dto.setId(idEncryptService.encode(product.getId())); // encrypted ID
            dto.setName(product.getName());
            dto.setSlug(product.getSlug());
            dto.setDescription(product.getDescription());
            dto.setPrice(product.getPrice());
            dto.setImages(product.getImages());
            return dto;
        });
    }

}
