package com.vantex.vantex.repository;

import com.vantex.vantex.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
