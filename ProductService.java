package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

  @Autowired
  private ProductRepo productRepo;

  public Product addProduct(Product product) {
    return productRepo.save(product);
  }

  public List<Product> getAllProducts() {
    return productRepo.findAll();
  }

  public Product getProductById(Long id) {
    return productRepo.findById(id).orElse(null);
  }

  public Product updateProduct(Long id, Product product) {
    Product existing = productRepo.findById(id).orElse(null);
    if (existing != null) {
      existing.setProductName(product.getProductName());
      existing.setDescription(product.getDescription());
      existing.setCategory(product.getCategory());
      return productRepo.save(existing);
    }
    return null;
  }

  public List<Product> getProductByName(String name) {
    return productRepo.findProductByName(name);
  }

  public List<Product> getProductsByCategoryName(String categoryName) {
    return productRepo.findProductsByCategoryName(categoryName);
  }
}

