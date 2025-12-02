package com.Ecom.ShoppingSite.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "sub_sub_categories")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class SubSubCategoryModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    // Many SubSubCategories -> One SubCategory
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sub_category_id", nullable = false)
    @JsonIgnore
    private SubCategoryModel subCategory;

    // One SubSubCategory -> Many Products
    @OneToMany(mappedBy = "subSubCategory", fetch = FetchType.LAZY)
    private List<ProductsModel> products;
}
