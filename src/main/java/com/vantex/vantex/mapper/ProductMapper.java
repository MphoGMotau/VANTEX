package com.vantex.vantex.mapper;

import com.vantex.vantex.dto.ProductRequestDTO;
import com.vantex.vantex.dto.ProductResponseDTO;
import com.vantex.vantex.models.Category;
import com.vantex.vantex.models.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    // Entity → Response DTO
    public ProductResponseDTO toResponseDTO(Product product) {
        if (product == null) {
            return null;
        }

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getCode(),
                product.getPrice(),
                product.isActive(),
                product.getCategory() != null ? product.getCategory().getId() : null,
                product.getCategory() != null ? product.getCategory().getName() : null,
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }

    // Request DTO → Entity (CREATE)
    public Product toEntity(ProductRequestDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setCode(dto.getCode());
        product.setPrice(dto.getPrice());

        // Only set the ID reference – the real Category should be loaded in the service
        Category categoryRef = new Category();
        categoryRef.setId(dto.getCategoryId());
        product.setCategory(categoryRef);

        return product;
    }

    // Update existing entity from DTO
    public void updateEntityFromDTO(Product existing, ProductRequestDTO dto) {
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setCode(dto.getCode());
        existing.setPrice(dto.getPrice());

        if (dto.getActive() != null) {
            existing.setActive(dto.getActive());
        }

        if (dto.getCategoryId() != null) {
            Category categoryRef = new Category();
            categoryRef.setId(dto.getCategoryId());
            existing.setCategory(categoryRef);
        }
    }
}