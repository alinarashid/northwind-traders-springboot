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

    // Goes into the product's category, then matches its name, ignoring caps (uses the join)
    List<Product> findByCategoryCategoryNameIgnoreCase(String categoryName);

    // Goes into the product's supplier, then matches company names that contain the text, ignoring caps (uses the join)
    List<Product> findBySupplierCompanyNameContainingIgnoreCase(String companyName);
}
