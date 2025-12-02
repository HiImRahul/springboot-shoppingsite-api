package com.Ecom.ShoppingSite.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products",
        indexes = {
                @Index(name = "idx_slug", columnList = "slug"),
                @Index(name = "idx_category", columnList = "category_id"),
                @Index(name = "idx_status", columnList = "status")
        })
public class ProductsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(nullable = false, length = 255)
    private String description;

    @ElementCollection
    @CollectionTable(name = "product_images", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "image_url")
    private java.util.List<String> images;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sub_sub_category_id", nullable = false)
    @JsonIgnore
    private SubSubCategoryModel subSubCategory;

    @Column(nullable = false)
    private boolean status = true;

    @Column(nullable = false, unique = true, length = 150)
    private String slug;

    private Instant createdAt;
    private Instant updatedAt;
    private Instant deletedAt;

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
        this.slug = generateSlug(this.name);
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Instant.now();
        this.slug = generateSlug(this.name);
    }

    private String generateSlug(String name) {
        return name.toLowerCase()
                .replaceAll("[^a-z0-9\\s]", "") // remove special characters
                .replaceAll("\\s+", "-")        // replace spaces with hyphens
                .trim();
    }
}
