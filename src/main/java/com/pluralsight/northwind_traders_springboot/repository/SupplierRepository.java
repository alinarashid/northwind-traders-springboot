package com.pluralsight.northwind_traders_springboot.repository;

import com.pluralsight.northwind_traders_springboot.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Talks to the database for Supplier, Spring writes the code for us
@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    // Spring writes the SQL from this name: company name contains the text, ignoring caps
    List<Supplier> findByCompanyNameContainingIgnoreCase(String companyName);

    // Exact match on country, ignoring caps (e.g. USA, Japan)
    List<Supplier> findByCountryIgnoreCase(String country);
}
