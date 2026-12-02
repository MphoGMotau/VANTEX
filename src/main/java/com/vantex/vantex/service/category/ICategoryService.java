package com.vantex.vantex.service.category;

import com.vantex.vantex.models.Category;

import java.util.List;

public interface ICategoryService {

    List<Category> getAllCategories();

    Category  addCategory(Category category);
    void updateCategory(Category category, long id);
    void deleteCategory(long id);

    Category getCategoryById(long id);
    Category getCategoryByName(String name);

}
