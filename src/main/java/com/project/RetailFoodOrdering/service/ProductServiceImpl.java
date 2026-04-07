package com.project.RetailFoodOrdering.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.project.RetailFoodOrdering.entity.Product;
import com.project.RetailFoodOrdering.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    public Product addProduct(Product product) {
        return repo.save(product);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public Product updateProduct(Long id, Product product) {
        Product p = repo.findById(id).orElseThrow();
        p.setName(product.getName());
        p.setCategory(product.getCategory());
        p.setPrice(product.getPrice());
        p.setQuantity(product.getQuantity());
        p.setImageUrl(product.getImageUrl());
        return repo.save(p);
    }

    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }
}
