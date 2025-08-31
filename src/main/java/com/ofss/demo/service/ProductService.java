package com.ofss.demo.service;

import com.ofss.demo.beans.Product;
import com.ofss.demo.dao.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProductById(String code) {
        return repo.findById(code).orElse(null);
    }

    public Product addProduct(Product product) {
        return repo.save(product);
    }

    public Product updateProduct(String code, Product product) {
        if (repo.existsById(code)) {
            product.setProductCode(code);
            return repo.save(product);
        }
        return null;
    }

    public void deleteProduct(String code) {
        repo.deleteById(code);
    }
}
