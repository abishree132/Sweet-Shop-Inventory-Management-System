package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

  @Autowired
  private ProductService productService;

  @PostMapping
  public ResponseEntity<Product> addProduct(@RequestBody Product p) {
    return new ResponseEntity<>(productService.addProduct(p), HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Product>> getAllProducts() {
    return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Product> getProductById(@PathVariable Long id) {
    Product p = productService.getProductById(id);
    if (p == null) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    return new ResponseEntity<>(p, HttpStatus.OK);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
    Product updated = productService.updateProduct(id, product);
    if (updated == null) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    return new ResponseEntity<>(updated, HttpStatus.OK);
  }

 
  @GetMapping("/name/{productName}")
  public ResponseEntity<?> getProductByName(@PathVariable String productName) {
    List<Product> products = productService.getProductByName(productName);
    if (products.isEmpty()) {
      return new ResponseEntity<>("No products found with name: " + productName, HttpStatus.NOT_FOUND);
    }
    return new ResponseEntity<>(products, HttpStatus.OK);
  }

  
  @GetMapping("/category/{categoryName}")
  public ResponseEntity<?> getProductsByCategoryName(@PathVariable String categoryName) {
    List<Product> products = productService.getProductsByCategoryName(categoryName);
    if (products.isEmpty()) {
      return new ResponseEntity<>("No products found in category: " + categoryName, HttpStatus.NOT_FOUND);
    }
    return new ResponseEntity<>(products, HttpStatus.OK);
  }
}

