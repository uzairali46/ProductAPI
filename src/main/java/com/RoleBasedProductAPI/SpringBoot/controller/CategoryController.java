package com.RoleBasedProductAPI.SpringBoot.controller;


import com.RoleBasedProductAPI.SpringBoot.entity.Category;
import com.RoleBasedProductAPI.SpringBoot.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/create")
    public String createCategory(@RequestBody Category categoryRequest){

        return categoryService.createCategory(categoryRequest);

    }



    @GetMapping("/get/All")
    public List<Category> getAllCategory(){

        return categoryService.getAllCategory();
    }

    @PutMapping("/update/{id}")

    public Category updateCategory(@PathVariable Long id , @RequestBody Category categoryRequest){

        return categoryService.updateCategory(id,categoryRequest);
    }

    @DeleteMapping("/delete/{id}")

    public String deleteCategory(@PathVariable Long id){

       return  categoryService.deleteCategory(id);

    }

}
