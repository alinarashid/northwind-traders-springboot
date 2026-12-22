package com.pluralsight.northwind_traders_springboot.controller;

import com.pluralsight.northwind_traders_springboot.model.Product;
import com.pluralsight.northwind_traders_springboot.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Front door: handles HTTP requests for /api/products
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    // Spring hands us the service (dependency injection)
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET /api/products -> all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // GET /api/products/{id} -> one product, or 404 if it doesn't exist
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/products -> add a product, returns 201 Created
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        Product saved = productService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/products/{id} -> update, or 404 if it doesn't exist
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return productService.updateProduct(id, product)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/products/{id} -> 204 No Content, or 404 if it doesn't exist
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (productService.deleteProduct(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET /api/products/search/name/{name} -> products whose name contains the text
    @GetMapping("/search/name/{name}")
    public ResponseEntity<List<Product>> searchByName(@PathVariable String name) {
        return ResponseEntity.ok(productService.searchByName(name));
    }

    // GET /api/products/search/category/{categoryName} -> products in that category
    @GetMapping("/search/category/{categoryName}")
    public ResponseEntity<List<Product>> searchByCategory(@PathVariable String categoryName) {
        return ResponseEntity.ok(productService.searchByCategory(categoryName));
    }

    // GET /api/products/search/supplier/{companyName} -> products from suppliers whose name contains the text, e.g. exotic
    @GetMapping("/search/supplier/{companyName}")
    public ResponseEntity<List<Product>> searchBySupplier(@PathVariable String companyName) {
        return ResponseEntity.ok(productService.searchBySupplier(companyName));
    }
}
