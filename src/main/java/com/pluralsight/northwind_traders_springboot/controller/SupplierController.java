package com.pluralsight.northwind_traders_springboot.controller;

import com.pluralsight.northwind_traders_springboot.model.Supplier;
import com.pluralsight.northwind_traders_springboot.service.SupplierService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Front door: handles HTTP requests for /api/suppliers
@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    // Spring hands us the service (dependency injection)
    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    // GET /api/suppliers -> all suppliers (200)
    @GetMapping
    public ResponseEntity<List<Supplier>> getAllSuppliers() {
        return ResponseEntity.ok(supplierService.getAllSuppliers());
    }

    // GET /api/suppliers/{id} -> one supplier (200), or 404 if it doesn't exist
    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable Long id) {
        return supplierService.getSupplierById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/suppliers -> add a supplier, returns 201 Created
    @PostMapping
    public ResponseEntity<Supplier> addSupplier(@RequestBody Supplier supplier) {
        Supplier saved = supplierService.addSupplier(supplier);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/suppliers/{id} -> update (200), or 404 if it doesn't exist
    @PutMapping("/{id}")
    public ResponseEntity<Supplier> updateSupplier(@PathVariable Long id, @RequestBody Supplier supplier) {
        return supplierService.updateSupplier(id, supplier)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/suppliers/{id} -> 204 No Content, or 404 if it doesn't exist
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSupplier(@PathVariable Long id) {
        if (supplierService.deleteSupplier(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET /api/suppliers/search/name/{companyName} -> suppliers whose company name contains the text
    @GetMapping("/search/name/{companyName}")
    public ResponseEntity<List<Supplier>> searchByCompanyName(@PathVariable String companyName) {
        return ResponseEntity.ok(supplierService.searchByCompanyName(companyName));
    }

    // GET /api/suppliers/search/country/{country} -> suppliers in that country, e.g. usa
    @GetMapping("/search/country/{country}")
    public ResponseEntity<List<Supplier>> searchByCountry(@PathVariable String country) {
        return ResponseEntity.ok(supplierService.searchByCountry(country));
    }
}
