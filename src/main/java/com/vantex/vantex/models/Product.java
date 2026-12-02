package com.vantex.vantex.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Getter
@Setter
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "description",columnDefinition = "TEXT")
    private String description;

    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;


    @Column(name = "active", nullable = false)
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY,  cascade = CascadeType.ALL)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;


    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    protected Product() {
    }

    public Product(String name, String description, String code, BigDecimal price, Category category) {
        this.name = name;
        this.description = description;
        this.code = code;
        this.price = price;
        this.category = category;
    }


}
