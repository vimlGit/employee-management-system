package com.viml.service;

import com.viml.dto.ProductRequest;
import com.viml.entity.Product;
import com.viml.exception.ResourceNotFoundException;
import com.viml.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;

    @CacheEvict(value = "products", allEntries = true)
    public Product create(ProductRequest request) {
        log.info("Creating product: {}", request.getName());

        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        Product saved = productRepository.save(product);
        log.info("Product created with id: {}", saved.getId());
        return saved;
    }

    @Cacheable(value = "products")
    public List<Product> getAll() {
        log.debug("Fetching all products");
        return productRepository.findAll();
    }

    public Product getById(Long id) {
        log.info("Fetching product with id: {}", id);
        return productRepository.findById(id)
                .orElseThrow(
                        () -> {
                            log.error("Product not found with id: {}", id);
                           return new ResourceNotFoundException("Product not found");
                        });
    }

    @CacheEvict(value = "products", allEntries = true)
    public Product update(Long id, ProductRequest request) {
        Product product = getById(id);

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());

        return productRepository.save(product);
    }

    @CacheEvict(value = "products", allEntries = true)
    public void delete(Long id) {
        log.warn("Deleting product with id: {}", id);
        productRepository.deleteById(id);
    }
}
