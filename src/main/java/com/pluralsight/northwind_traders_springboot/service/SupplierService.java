package com.pluralsight.northwind_traders_springboot.service;

import com.pluralsight.northwind_traders_springboot.model.Supplier;
import com.pluralsight.northwind_traders_springboot.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// The brain: business logic for suppliers
@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;

    // Spring hands us the repository (dependency injection)
    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    // Get all suppliers
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    // Get one supplier, Optional means it might not exist
    public Optional<Supplier> getSupplierById(Long id) {
        return supplierRepository.findById(id);
    }

    // Add a new supplier
    public Supplier addSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    // Update a supplier if it exists, copies every field except the id
    public Optional<Supplier> updateSupplier(Long id, Supplier updatedSupplier) {
        return supplierRepository.findById(id).map(existing -> {
            existing.setCompanyName(updatedSupplier.getCompanyName());
            existing.setContactName(updatedSupplier.getContactName());
            existing.setCity(updatedSupplier.getCity());
            existing.setCountry(updatedSupplier.getCountry());
            existing.setPhone(updatedSupplier.getPhone());
            return supplierRepository.save(existing);
        });
    }

    // Delete a supplier, returns false if it didn't exist
    public boolean deleteSupplier(Long id) {
        if (!supplierRepository.existsById(id)) {
            return false;
        }
        supplierRepository.deleteById(id);
        return true;
    }

    // Search suppliers by company name, asks the repository to do the work
    public List<Supplier> searchByCompanyName(String companyName) {
        return supplierRepository.findByCompanyNameContainingIgnoreCase(companyName);
    }

    // Search suppliers by country, asks the repository to do the work
    public List<Supplier> searchByCountry(String country) {
        return supplierRepository.findByCountryIgnoreCase(country);
    }
}
