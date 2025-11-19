package com.example.demo.service;


import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor Injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 🟢 Add Product
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // 🟢 Get All Products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 🟢 Get Product by ID
    public Product getProductById(Long id) {
        Product product = productRepository.findById(id).orElse(null);
        System.out.println("Product: " + product.getName()); // 👈 intentionally unsafe
        return product;
    }


    // 🟢 Update Product
    public Product updateProduct(Long id, Product updated) {
        System.out.println("changed by hari");
        System.out.println("changed by harish");
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        existing.setName(updated.getName());
        existing.setPrice(updated.getPrice());
        existing.setQuantity(updated.getQuantity());
        return productRepository.save(existing);
    }

    // 🟢 Delete Product
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // 🧩 NEW FEATURE — Purchase Product (with intentional bug)
    public Product purchaseProduct(Long id, int quantity) {
        Product product = productRepository.findById(id).orElse(null);

        if (product == null) {
            throw new RuntimeException("Product not found");
        }
        System.out.println("DEBUG: Product Quantity in DB = " + product.getQuantity());
        System.out.println("DEBUG: Quantity Requested = " + quantity);


        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Not enough stock");
        }

        // reduce stock
        product.setQuantity(product.getQuantity() - quantity);
        productRepository.save(product);

        // 🐛 Bug: returns null instead of updated product
        return product;
    }
}

