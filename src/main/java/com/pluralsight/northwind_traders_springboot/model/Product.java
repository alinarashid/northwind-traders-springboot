package com.pluralsight.northwind_traders_springboot.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

// Product = one row in the products table
@Entity
@Table(name = "products")
public class Product {

    // Primary key, the database picks the number
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProductID")
    private Long productId;

    // Map each field to the real Northwind column name
    @Column(name = "ProductName")
    private String name;

    // CategoryID in products links to CategoryID in categories (like ON in SQL)
    @ManyToOne
    @JoinColumn(name = "CategoryID")
    private Category category;

    @Column(name = "UnitPrice")
    private BigDecimal price;

    // Empty constructor, JPA needs this
    public Product() {
    }

    // Takes a Category object instead of a String
    public Product(String name, Category category, BigDecimal price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Returns the whole Category object
    public Category getCategory() {
        return category;
    }

    // Takes a Category object
    public void setCategory(Category category) {
        this.category = category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
