package com.pluralsight.northwind_traders_springboot.repository;

import com.pluralsight.northwind_traders_springboot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


// Talks to the database for Product, Spring writes the code for us
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Spring writes the SQL from this name: name contains the text, ignoring caps
    List<Product> findByNameContainingIgnoreCase(String name);

    // Exact match on category (Northwind stores a number like "1")
    List<Product> findByCategory(String category);
}
