package com.vantex.vantex.repository;

import com.vantex.vantex.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByName(String name);
    Optional<Product> findByCode(String code);
    List<Product> findByCategoryName(String categoryName);
}
