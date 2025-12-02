package com.Ecom.ShoppingSite.controller;

import com.Ecom.ShoppingSite.dto.ApiResponse;
import com.Ecom.ShoppingSite.dto.productsdto.ProductsAddRequest;
import com.Ecom.ShoppingSite.dto.productsdto.ProductsListRequest;
import com.Ecom.ShoppingSite.model.ProductsModel;
import com.Ecom.ShoppingSite.model.SubSubCategoryModel;
import com.Ecom.ShoppingSite.repo.SubSubCategoryRepo;
import com.Ecom.ShoppingSite.service.FileUploadService;
import com.Ecom.ShoppingSite.service.IdEncryptService;
import com.Ecom.ShoppingSite.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private SubSubCategoryRepo subSubCategoryRepo;

    @Autowired
    private FileUploadService fileUploadService;

    @Autowired
    private IdEncryptService idEncryptService;

    @GetMapping("/list")
    public ResponseEntity<ApiResponse> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @Nullable String search,
            @Nullable Long category,
            @Nullable Long subCategory,
            @Nullable Long subSubCategory)
    {
        try {
            ProductsListRequest request = ProductsListRequest.builder()
                    .page(page)
                    .size(size)
                    .search(search)
                    .category(category)
                    .subCategory(subCategory)
                    .subSubCategory(subSubCategory)
                    .build();

            return ResponseEntity.ok(ApiResponse.builder()
                    .hasError(false)
                    .errorCode(-1)
                    .message("Products listed successfully")
                    .response(productService.getFilteredProducts(request))
                    .build());
        } catch (Exception e) {
            return ResponseEntity.ok(ApiResponse.builder()
                    .hasError(true)
                    .errorCode(1000)
                    .message("something went wrong")
                    .response(e)
                    .build());
        }
    }

    @PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse> addProduct(
            @RequestPart("data") String dataString,
            @RequestPart(value = "images", required = false) List<MultipartFile> images
    ) {
        try {
            System.out.println("Data string: " + dataString);
            System.out.println("Images: " + images);
            ProductsAddRequest request = new ObjectMapper().readValue(dataString, ProductsAddRequest.class);

            SubSubCategoryModel subSubCategory = subSubCategoryRepo.findById(request.getSubSubCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Invalid sub-sub-category ID"));

            ProductsModel product = new ProductsModel();
            product.setName(request.getName());
            product.setDescription(request.getDescription());
            product.setPrice(new BigDecimal(String.valueOf(request.getPrice())));
            product.setStatus(true);
            product.setSubSubCategory(subSubCategory);

            if (images != null && !images.isEmpty()) {
                List<String> imageUrls = fileUploadService.upload(images);
                product.setImages(imageUrls);
            }

            ProductsModel saved = productService.SaveProducts(product);

            return ResponseEntity.status(200).body(ApiResponse.builder()
                    .hasError(false)
                    .message("Product added successfully")
                    .response(saved)
                    .build());

        } catch (Exception e) {
            return ResponseEntity.status(200).body(ApiResponse.builder()
                    .hasError(true)
                    .message("Failed to add product: " + e.getMessage())
                    .build());
        }
    }


    @GetMapping("/{id}/{slug}")
    public ResponseEntity<ApiResponse> getProduct(
            @PathVariable String id,
            @PathVariable String slug) {
        try {
            Long realId = idEncryptService.decode(id);
            ProductsModel product = productService.getProductById(realId.intValue());
            if (product == null) {
                return ResponseEntity.status(404).body(
                        ApiResponse.builder()
                                .hasError(true)
                                .errorCode(1004)
                                .message("Product not found")
                                .build()
                );
            }

            Map<String, Object> seoMetadata = Map.of(
                    "title", product.getName() + " - Buy Online",
                    "description", product.getDescription(),
                    "keywords", product.getName() + ", buy, online, ecommerce"
            );

            Map<String, Object> responseData = Map.of(
                    "product", product,
                    "seo", seoMetadata
            );

            return ResponseEntity.ok()
                    .header("Cache-Control", "max-age=3600") // cache 1 hour
                    .body(
                            ApiResponse.builder()
                                    .hasError(false)
                                    .errorCode(-1)
                                    .message("Product retrieved")
                                    .response(responseData)
                                    .build()
                    );

        } catch (Exception e) {
            return ResponseEntity.status(500).body(
                    ApiResponse.builder()
                            .hasError(true)
                            .errorCode(1007)
                            .message("Internal server error: " + e.getMessage())
                            .build()
            );
        }
    }


}
