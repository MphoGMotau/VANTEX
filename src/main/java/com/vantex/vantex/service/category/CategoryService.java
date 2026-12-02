package com.vantex.vantex.service.category;

import com.vantex.vantex.exceptions.ConflictException;
import com.vantex.vantex.exceptions.ResourceNotFoundException;
import com.vantex.vantex.models.Category;
import com.vantex.vantex.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService{

    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category addCategory(Category category) {
        if  (categoryRepository.findByName(category.getName()).isPresent()) {
            throw new ConflictException("Category already exists");
        }
        return categoryRepository.save(category);
    }

    @Override
    public void updateCategory(Category category, long id) {
        if  (categoryRepository.findById(id).isPresent()) {
            Category existingCategory = categoryRepository.findById(id).get();
            existingCategory.setName(category.getName());
            existingCategory.setDescription(category.getDescription());
            categoryRepository.save(existingCategory);
        }else{
            throw new ResourceNotFoundException("Category not found");
        }
    }

    @Override
    public void deleteCategory(long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        categoryRepository.delete(category);
    }

    @Override
    public Category getCategoryById(long id) {
        return categoryRepository.findById(id).
                orElseThrow(()-> new ResourceNotFoundException("Category not found"));
    }

    @Override
    public Category getCategoryByName(String name) {
        return categoryRepository.findByName(name).
                orElseThrow(()-> new ResourceNotFoundException("Category not found"));
    }
}
