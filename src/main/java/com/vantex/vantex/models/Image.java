package com.vantex.vantex.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "product_images")
public class Image {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "image_key", nullable = false)
    private String imageKey;

    @Column(name = "file_name", nullable = false)
    private String fileName;

    @Column(name = "content_type", nullable = false, length = 100)
    private String contentType;

    @Column(name = "is_primary", nullable = false)
    private boolean isPrimary = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    public Image() {
    }

    public Image(String imageKey, String fileName, String contentType,
                 boolean isPrimary, Product product) {
        this.imageKey = imageKey;
        this.fileName = fileName;
        this.contentType = contentType;
        this.isPrimary = isPrimary;
        this.product = product;
    }
}