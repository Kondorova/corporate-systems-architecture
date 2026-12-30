package com.example.cosmetics.repository;

import com.example.cosmetics.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Integer> {
}
