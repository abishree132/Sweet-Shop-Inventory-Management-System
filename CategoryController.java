package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import com.example.demo.model.Category;
import com.example.demo.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

  @Autowired
  private CategoryService categoryService;

  @PostMapping
  public ResponseEntity<Category> createCategory(@RequestBody Category category) {
    if (category.getCategoryName() == null || category.getCategoryName().isEmpty()) {
      return ResponseEntity.badRequest().build();
    }
    Category savedCategory = categoryService.addCategory(category);
    return ResponseEntity.status(201).body(savedCategory);
  }

  @GetMapping
  public ResponseEntity<List<Category>> getAllCategories() {
    List<Category> categories = categoryService.getAllCategories();
    if (categories.isEmpty()) {
      return ResponseEntity.noContent().build();
    }
    return ResponseEntity.ok(categories);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Category> getCategoryById(@PathVariable Integer id) {
    return categoryService.getCategoryById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PutMapping("/{id}")
  public ResponseEntity<Category> updateCategory(@PathVariable Integer id, @RequestBody Category category) {
    Category updatedCategory = categoryService.updateCategory(id, category);
    return ResponseEntity.ok(updatedCategory);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteCategory(@PathVariable Integer id) {
    categoryService.deleteCategory(id);
    return ResponseEntity.noContent().build();
  }
  @GetMapping("/page/{page}/{size}")
public ResponseEntity<Page<Category>> getCategoriesWithPagination(
    @PathVariable int page,
    @PathVariable int size) {

  Page<Category> categoryPage = categoryService.getCategoriesWithPagination(page, size);
  return ResponseEntity.ok(categoryPage); 
}



}

