package com.pikooly.backend.controller;

import com.pikooly.backend.model.Product;
import com.pikooly.backend.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ProductController:
 * REST API Controller layer.
 */
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
@Tag(name = "Products", description = "Product catalog and CRUD management endpoints")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * GET /api/products
     * Fetches all products.
     */
    @GetMapping
    @Operation(summary = "Get all products", description = "Retrieves the complete list of products from the database.")
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    /**
     * GET /api/products/{id}
     * Fetches product details by ID.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID", description = "Returns details of a single product specified by its string ID.")
    public ResponseEntity<Product> getProductById(@PathVariable String id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/products/category/{category}
     * Filters products by category.
     */
    @GetMapping("/category/{category}")
    @Operation(summary = "Get products by category", description = "Filters products by category (e.g. Flowers, Cake, Chocolate, Combos).")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(productService.getProductsByCategory(category));
    }

    /**
     * GET /api/products/relation/{relation}
     * Filters products by relationship.
     */
    @GetMapping("/relation/{relation}")
    @Operation(summary = "Get products by relation", description = "Filters products by recipient relation (e.g. Her, Him, Friends).")
    public ResponseEntity<List<Product>> getProductsByRelation(@PathVariable String relation) {
        return ResponseEntity.ok(productService.getProductsByRelation(relation));
    }

    /**
     * GET /api/products/search?q=roses
     * Keyword search.
     */
    @GetMapping("/search")
    @Operation(summary = "Search products", description = "Searches for products matching a query in their name or description.")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam("q") String query) {
        return ResponseEntity.ok(productService.searchProducts(query));
    }

    /**
     * POST /api/products
     * Adds a new product.
     */
    @PostMapping
    @Operation(summary = "Create a product", description = "Creates and persists a new product to the database.")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product saved = productService.saveProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * PUT /api/products/{id}
     * Updates an existing product.
     */
    @PutMapping("/{id}")
    @Operation(summary = "Update a product", description = "Updates details of an existing product by ID.")
    public ResponseEntity<Product> updateProduct(@PathVariable String id, @RequestBody Product product) {
        return productService.updateProduct(id, product)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * DELETE /api/products/{id}
     * Deletes a product.
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a product", description = "Removes a product from the database by ID.")
    public ResponseEntity<Void> deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
