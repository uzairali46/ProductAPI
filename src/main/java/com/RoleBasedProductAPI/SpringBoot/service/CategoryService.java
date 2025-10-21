package com.RoleBasedProductAPI.SpringBoot.service;


import com.RoleBasedProductAPI.SpringBoot.entity.Category;
import com.RoleBasedProductAPI.SpringBoot.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }


    public String createCategory(Category categoryRequest) {

        Category category = new Category();
        category.setName(categoryRequest.getName());

        categoryRepository.save(category);

        return "Category created successfully";

    }

    public List<Category> getAllCategory() {
      return  categoryRepository.findAll();
    }

    public Category updateCategory(Long id, Category categoryRequest) {

        Category category = categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("id not found"));
        category.setName(categoryRequest.getName());

        return categoryRepository.save(category);
    }

    public String deleteCategory(Long id) {

            categoryRepository.deleteById(id);
        return "deleted Successfully";
    }
}
