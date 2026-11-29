package com.pikooly.backend.service;

import com.pikooly.backend.model.Product;
import com.pikooly.backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * ProductService:
 * Business Logic Layer.
 * Marked with @Service so Spring registers it as a managed Bean (component)
 * in the ApplicationContext.
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor Injection (Recommended over @Autowired on fields)
    // Spring automatically provides the ProductRepository instance.
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(String id) {
        return productRepository.findById(id);
    }

    public List<Product> getProductsByCategory(String category) {
        if ("all".equalsIgnoreCase(category)) {
            return productRepository.findAll();
        }
        return productRepository.findByCategoryIgnoreCase(category);
    }

    public List<Product> getProductsByRelation(String relation) {
        return productRepository.findByRelationIgnoreCase(relation);
    }

    public List<Product> searchProducts(String query) {
        return productRepository.findByNameContainingIgnoreCase(query);
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public Optional<Product> updateProduct(String id, Product updatedProduct) {
        return productRepository.findById(id).map(existing -> {
            existing.setName(updatedProduct.getName());
            existing.setCategory(updatedProduct.getCategory());
            existing.setPrice(updatedProduct.getPrice());
            existing.setOriginalPrice(updatedProduct.getOriginalPrice());
            existing.setRating(updatedProduct.getRating());
            existing.setReviews(updatedProduct.getReviews());
            existing.setTag(updatedProduct.getTag());
            existing.setImg(updatedProduct.getImg());
            existing.setDesc(updatedProduct.getDesc());
            existing.setIsSameDay(updatedProduct.getIsSameDay());
            existing.setRelation(updatedProduct.getRelation());
            return productRepository.save(existing);
        });
    }

    public void deleteProduct(String id) {
        productRepository.deleteById(id);
    }
}
