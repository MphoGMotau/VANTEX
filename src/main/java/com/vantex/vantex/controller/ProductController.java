package com.vantex.vantex.controller;

import com.vantex.vantex.dto.ProductResponseDTO;
import com.vantex.vantex.mapper.ProductMapper;
import com.vantex.vantex.models.Product;
import com.vantex.vantex.service.product.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    @GetMapping
    public List<ProductResponseDTO> getAllProducts() {
        return productService.getAllProducts()
                .stream()
                .map(productMapper::toResponseDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public ProductResponseDTO getProductById(@PathVariable Long id) {

        Product product = productService.getProductById(id);
        return productMapper.toResponseDTO(product);
    }

    @PostMapping
    public ProductResponseDTO addProduct(@RequestBody Product product) {

        Product saved = productService.addProduct(product);
        return productMapper.toResponseDTO(saved);
    }

    @PutMapping("/{id}")
    public ProductResponseDTO updateProduct(@PathVariable Long id, @RequestBody Product product) {

        Product updated = productService.updateProduct(product, id);
        return productMapper.toResponseDTO(updated);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);
    }
}