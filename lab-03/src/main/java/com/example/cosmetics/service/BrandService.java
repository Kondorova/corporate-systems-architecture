package com.example.cosmetics.service;

import com.example.cosmetics.entity.Brand;
import com.example.cosmetics.repository.BrandRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BrandService {

    private final BrandRepository brandRepository;

    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    @Transactional(readOnly = true)
    public List<Brand> findAll() {
        return brandRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Brand findById(Integer id) {
        return brandRepository.findById(id).orElse(null);
    }

    @Transactional
    public Brand save(Brand brand) {
        return brandRepository.save(brand);
    }

    @Transactional
    public void delete(Integer id) {
        brandRepository.deleteById(id);
    }
}
