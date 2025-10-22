package com.example.catalogue.service;

import com.example.catalogue.model.Category;
import com.example.catalogue.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired private CategoryRepository categoryRepo;

    public Category addCategory(Category category) {
        return categoryRepo.save(category);
    }

    public Category updateCategory(Long id, Category updated) {
        Category category = categoryRepo.findById(id).orElseThrow();
        category.setName(updated.getName());
        return categoryRepo.save(category);
    }

    public void deleteCategory(Long id) {
        categoryRepo.deleteById(id);
    }

    public List<Category> getAll() {
        return categoryRepo.findAll();
    }
}
