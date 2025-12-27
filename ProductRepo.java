package com.example.demo.repository;

import com.example.demo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {

  @Query("SELECT p FROM Product p WHERE p.productName = ?1")
  List<Product> findProductByName(String name);

  @Query("SELECT p FROM Product p WHERE p.category.categoryName = ?1")
  List<Product> findProductsByCategoryName(String categoryName);
}

