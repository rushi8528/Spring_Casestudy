package com.ofss.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ofss.demo.beans.Product;

public interface ProductRepository extends JpaRepository<Product, String> {
}
