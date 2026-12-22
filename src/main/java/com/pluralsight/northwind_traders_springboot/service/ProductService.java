package com.pluralsight.northwind_traders_springboot.service;

import com.pluralsight.northwind_traders_springboot.model.Product;
import com.pluralsight.northwind_traders_springboot.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// The brain: business logic for products
@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Spring hands us the repository (dependency injection)
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Get one product, Optional means it might not exist
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Add a new product
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Update a product if it exists
    public Optional<Product> updateProduct(Long id, Product updatedProduct) {
        return productRepository.findById(id).map(existing -> {
            existing.setName(updatedProduct.getName());
            existing.setCategory(updatedProduct.getCategory());
            existing.setSupplier(updatedProduct.getSupplier());
            existing.setPrice(updatedProduct.getPrice());
            return productRepository.save(existing);
        });
    }

    // Delete a product, returns false if it didn't exist
    public boolean deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            return false;
        }
        productRepository.deleteById(id);
        return true;
    }

    // Search products by name, asks the repository to do the work
    public List<Product> searchByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    // Search products by categoryName, asks the repository to do the work
    public List<Product> searchByCategory(String categoryName) {
        return productRepository.findByCategoryCategoryNameIgnoreCase(categoryName);
    }

    // Search products by supplier company name, asks the repository to do the work
    public List<Product> searchBySupplier(String companyName) {
        return productRepository.findBySupplierCompanyNameContainingIgnoreCase(companyName);
    }
}
