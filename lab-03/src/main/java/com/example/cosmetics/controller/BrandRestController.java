package com.example.cosmetics.controller;

import com.example.cosmetics.dto.BrandRequest;
import com.example.cosmetics.dto.BrandResponse;
import com.example.cosmetics.entity.Brand;
import com.example.cosmetics.service.BrandService;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/brands")
public class BrandRestController {

    private final BrandService brandService;

    public BrandRestController(BrandService brandService) {
        this.brandService = brandService;
    }

    private BrandResponse toResponse(Brand brand) {
        return new BrandResponse(
            brand.getId(),
            brand.getName(),
            brand.getCountry(),
            brand.getDescription()
        );
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<BrandResponse> getAll() {
        return brandService.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping(
        value = "/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public BrandResponse getById(@PathVariable Integer id) {
        return toResponse(findBrand(id));
    }

    @PostMapping(
        consumes = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
        },
        produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
        }
    )
    public ResponseEntity<BrandResponse> create(
            @RequestBody BrandRequest request) {

        Brand brand = new Brand();
        fillBrand(brand, request);

        Brand saved = brandService.save(brand);

        return ResponseEntity
                .created(URI.create("/api/brands/" + saved.getId()))
                .body(toResponse(saved));
    }

    @PutMapping(
        value = "/{id}",
        consumes = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
        },
        produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
        }
    )
    public BrandResponse update(
            @PathVariable Integer id,
            @RequestBody BrandRequest request) {

        Brand brand = findBrand(id);
        fillBrand(brand, request);

        return toResponse(brandService.save(brand));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {

        Brand brand = findBrand(id);

        brandService.delete(brand.getId());
    }

    private Brand findBrand(Integer id) {
        Brand brand = brandService.findById(id);

        if (brand == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Бренд не найден"
            );
        }

        return brand;
    }

    private void fillBrand(
            Brand brand,
            BrandRequest request) {

        if (request.name() == null
                || request.name().isBlank()
                || request.name().length() > 100) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Некорректное название бренда"
            );
        }

        brand.setName(request.name());
        brand.setCountry(request.country());
        brand.setDescription(request.description());
    }
}
