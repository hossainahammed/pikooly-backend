package com.pikooly.backend.controller;

import com.pikooly.backend.model.Product;
import com.pikooly.backend.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ProductController:
 * REST API Controller layer.
 * 
 * @RestController: Combines @Controller and @ResponseBody.
 * Every method returns data directly serialized as JSON over HTTP.
 * 
 * @RequestMapping("/api/products"): Base path for all endpoints in this class.
 * @CrossOrigin(origins = "*"): Enables Cross-Origin Resource Sharing so Flutter
 * (Web, Android emulator, iOS simulator, or physical phone) can talk to this API.
 */
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * GET http://localhost:8080/api/products
     * Fetches all products.
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    /**
     * GET http://localhost:8080/api/products/{id}
     * Fetches product details by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable String id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET http://localhost:8080/api/products/category/{category}
     * Filters products by category (e.g. Flowers, Cake, Chocolate, Combos).
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(productService.getProductsByCategory(category));
    }

    /**
     * GET http://localhost:8080/api/products/relation/{relation}
     * Filters products by relationship (e.g. Her, Him, Friends).
     */
    @GetMapping("/relation/{relation}")
    public ResponseEntity<List<Product>> getProductsByRelation(@PathVariable String relation) {
        return ResponseEntity.ok(productService.getProductsByRelation(relation));
    }

    /**
     * GET http://localhost:8080/api/products/search?q=roses
     * Keyword search.
     */
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam("q") String query) {
        return ResponseEntity.ok(productService.searchProducts(query));
    }

    /**
     * POST http://localhost:8080/api/products
     * Adds a new product. Spring automatically deserializes the incoming JSON body.
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product saved = productService.saveProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /**
     * PUT http://localhost:8080/api/products/{id}
     * Updates an existing product's details.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable String id, @RequestBody Product product) {
        return productService.updateProduct(id, product)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * DELETE http://localhost:8080/api/products/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
