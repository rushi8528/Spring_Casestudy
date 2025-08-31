package com.ofss.demo.controller;

import com.ofss.demo.beans.Product;
import com.ofss.demo.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    @GetMapping("/{code}")
    public Product getById(@PathVariable String code) {
        return service.getProductById(code);
    }

    @PostMapping
    public Product add(@RequestBody Product product) {
        return service.addProduct(product);
    }

    @PutMapping("/{code}")
    public Product update(@PathVariable String code, @RequestBody Product product) {
        return service.updateProduct(code, product);
    }

    @DeleteMapping("/{code}")
    public void delete(@PathVariable String code) {
        service.deleteProduct(code);
    }
}
