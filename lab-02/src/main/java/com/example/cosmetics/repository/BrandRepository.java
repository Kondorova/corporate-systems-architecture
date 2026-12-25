package com.example.cosmetics.repository;

import com.example.cosmetics.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BrandRepository
        extends JpaRepository<Brand, Integer> {
}
