package com.vantex.vantex.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequestDTO {

    @NotBlank(message = "Product name is required")
    private String name;

    private String description;

    @NotBlank(message = "Product code is required")
    private String code;

    @NotNull(message = "Product price is required")
    @DecimalMin(value = "0.01", message = "Product price must be greater than zero")
    private BigDecimal price;

    @NotNull(message = "Category ID is required")
    private Long categoryId;

    // Optional – useful for partial updates
    private Boolean active;

    public ProductRequestDTO() {
    }

    public ProductRequestDTO(String name, String description, String code,
                             BigDecimal price, Long categoryId) {
        this.name = name;
        this.description = description;
        this.code = code;
        this.price = price;
        this.categoryId = categoryId;
    }
}