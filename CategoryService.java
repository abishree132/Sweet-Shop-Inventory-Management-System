package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepo;

@Service
public class CategoryService {

  @Autowired
  private CategoryRepo categoryRepo;

  
  public Category addCategory(Category category) {
    return categoryRepo.save(category);
  }

 
  public List<Category> getAllCategories() {
    return categoryRepo.findAll();
  }

  
  public Optional<Category> getCategoryById(Integer id) {
    return categoryRepo.findById(id);
  }

  
  public Category updateCategory(Integer id, Category categoryDetails) {
    Category existingCategory = categoryRepo.findById(id)
        .orElseThrow(() -> new RuntimeException("Category not found with id " + id));
    existingCategory.setCategoryName(categoryDetails.getCategoryName());
    return categoryRepo.save(existingCategory);
  }

  
  public void deleteCategory(Integer id) {
    categoryRepo.deleteById(id);
  }
  public Page<Category> getCategoriesWithPagination(int page,int size)
  {
    PageRequest pagable=PageRequest.of(page, size);
    return categoryRepo.findAll(pagable);
  }
}

