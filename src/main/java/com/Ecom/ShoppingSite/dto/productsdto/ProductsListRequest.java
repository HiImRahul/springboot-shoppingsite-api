package com.Ecom.ShoppingSite.dto.productsdto;

import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductsListRequest {

    private int page = 0;
    private int size = 10;
    @Nullable
    private String search;
    @Nullable
    private Long category;
    @Nullable
    private Long subCategory;
    @Nullable
    private Long subSubCategory;

}

