package com.Ecom.ShoppingSite.dto.productsdto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductsAddRequest {
    private String name;
    private String description;
    private BigDecimal price;
    private List<String> images;
    private Long subSubCategoryId;
    private Boolean status = true;
}
