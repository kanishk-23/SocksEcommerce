package com.example.ecommerce.service;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepo;

    // Add new product
    public String addProduct(Product product) {
        productRepo.save(product);
        return "Product added successfully!";
    }

    // Get all products
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    // Get product by ID
    public Optional<Product> getProductById(Long id) {
        return productRepo.findById(id);
    }

    // Delete product by ID
    public String deleteProduct(Long id) {
        if (productRepo.findById(id)!= null) {
            productRepo.deleteById(id);
            return "Product deleted successfully!";
        }
        return "Product not found!";
    }
}
