package com.project.RetailFoodOrdering.service;

import java.util.List;

import com.project.RetailFoodOrdering.entity.Product;

public interface ProductService {
    Product addProduct(Product product);
    List<Product> getAllProducts();
    List<Product> getByCategory(String category);
    Product updateProduct(Long id, Product product);
    void deleteProduct(Long id);
}
