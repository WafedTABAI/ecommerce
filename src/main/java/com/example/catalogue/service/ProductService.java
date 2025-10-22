package com.example.catalogue.service;

import com.example.catalogue.model.Product;
import com.example.catalogue.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired private ProductRepository productRepo;

    public Product addProduct(Product product) {
        return productRepo.save(product);
    }

    public Product updateProduct(Long id, Product updated) {
        Product product = productRepo.findById(id).orElseThrow();
        product.setName(updated.getName());
        product.setUnit(updated.getUnit());
        product.setStockQuantity(updated.getStockQuantity());
        return productRepo.save(product);
    }

    public void deleteProduct(Long id) {
        productRepo.deleteById(id);
    }

    public List<Product> getAll() {
        return productRepo.findAll();
    }
}
