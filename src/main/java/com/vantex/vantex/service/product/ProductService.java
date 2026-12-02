package com.vantex.vantex.service.product;

import com.vantex.vantex.exceptions.ConflictException;
import com.vantex.vantex.exceptions.ResourceNotFoundException;
import com.vantex.vantex.models.Category;
import com.vantex.vantex.models.Product;
import com.vantex.vantex.repository.CategoryRepository;
import com.vantex.vantex.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService implements IProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;   // added – needed for proper category handling

    // ========== CREATE ==========
    @Override
    public Product addProduct(Product product) {
        if (productRepository.findByCode(product.getCode()).isPresent()) {
            throw new ConflictException("Product already exists");
        }

        // Validate and attach a real managed Category
        if (product.getCategory() == null || product.getCategory().getId() == null) {
            throw new IllegalArgumentException("Category is required");
        }

        Category category = categoryRepository.findById(product.getCategory().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        product.setCategory(category);

        return productRepository.save(product);
    }

    // ========== READ ==========
    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found!!"));
    }

    @Override
    public Product getProductByName(String name) {
        return productRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found!!"));
    }

    @Override
    public Product getProductByCode(String code) {
        return productRepository.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found!!"));
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {
        return productRepository.findByCategoryName(categoryName);
    }

    // ========== UPDATE ==========
    @Override
    public Product updateProduct(Product product, Long id) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found!!!"));

        if (product == null) {
            throw new IllegalArgumentException("Product data cannot be null");
        }

        // Update basic fields
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setCode(product.getCode());
        existing.setPrice(product.getPrice());

        // Update category if provided
        if (product.getCategory() != null && product.getCategory().getId() != null) {
            Category category = categoryRepository.findById(product.getCategory().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
            existing.setCategory(category);
        }

        // Optional: allow updating active flag if you send it
        // existing.setActive(product.isActive());

        return productRepository.save(existing);
    }

    // ========== DELETE ==========
    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found!!"));

        productRepository.delete(product);
    }
}