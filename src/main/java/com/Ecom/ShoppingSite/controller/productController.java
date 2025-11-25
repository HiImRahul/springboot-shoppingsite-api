package com.Ecom.ShoppingSite.controller;

import com.Ecom.ShoppingSite.dto.ApiResponse;
import com.Ecom.ShoppingSite.model.ProductsModel;
import com.Ecom.ShoppingSite.service.ProductService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class productController {

    @Autowired
    private ProductService productService;


    @GetMapping("/products")
    public ResponseEntity<ApiResponse>  getAllProducts(){
        ApiResponse response = new ApiResponse(false, -1, "Products Found", null,
                productService.getAllProducts());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductsModel> getProductById(@PathVariable int id){
        return new ResponseEntity<>(productService.getProductById(id),HttpStatus.OK);
    }

    @PostMapping("/products/add")
    public ResponseEntity<?> addProduct(@RequestBody ProductsModel product){
        try{
            ProductsModel data = productService.SaveProducts(product);
            return new ResponseEntity<>(data, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("products/update")
    public ResponseEntity<?> updateProduct(@RequestBody ProductsModel product){
        try{
            ProductsModel data = productService.UpdateProduct(product);
            return new ResponseEntity<>(data, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }


}
