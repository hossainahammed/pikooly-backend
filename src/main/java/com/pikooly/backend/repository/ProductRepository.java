package com.pikooly.backend.repository;

import com.pikooly.backend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * ProductRepository:
 * By extending JpaRepository<Product, String>, Spring Data JPA automatically
 * generates database CRUD operations (save, findById, findAll, deleteById, count, etc.)
 * at runtime without us writing a single SQL query!
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, String> {

    // Derived Query: Spring inspects the method name and generates:
    // SELECT * FROM products WHERE LOWER(category) = LOWER(?1)
    List<Product> findByCategoryIgnoreCase(String category);

    // Filter by relationship (e.g. 'Her', 'Him', 'Friends', 'Parents')
    List<Product> findByRelationIgnoreCase(String relation);

    // Search by keyword in product name
    List<Product> findByNameContainingIgnoreCase(String keyword);
}
