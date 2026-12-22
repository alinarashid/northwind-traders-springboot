package com.pluralsight.northwind_traders_springboot.repository;

import com.pluralsight.northwind_traders_springboot.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Talks to the database for Category, Spring writes the code for us
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    // Spring writes the SQL from this name: category name contains the text, ignoring caps
    List<Category> findByCategoryNameContainingIgnoreCase(String name);

}
