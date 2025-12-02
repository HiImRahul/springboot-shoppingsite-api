package com.Ecom.ShoppingSite.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "sub_categories")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor

public class SubCategoryModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    // Many SubCategories -> One Category
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private CategoryModel category;

    // One SubCategory -> Many SubSubCategories
    @OneToMany(mappedBy = "subCategory", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SubSubCategoryModel> subSubCategories;
}
