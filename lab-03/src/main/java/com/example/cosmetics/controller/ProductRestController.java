package com.example.cosmetics.controller;

import com.example.cosmetics.dto.ProductRequest;
import com.example.cosmetics.dto.ProductResponse;
import com.example.cosmetics.entity.Brand;
import com.example.cosmetics.entity.Product;
import com.example.cosmetics.service.BrandService;
import com.example.cosmetics.service.ProductService;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductRestController {

    private final ProductService productService;
    private final BrandService brandService;

    public ProductRestController(
            ProductService productService,
            BrandService brandService) {
        this.productService = productService;
        this.brandService = brandService;
    }

    private ProductResponse toResponse(Product p) {
        return new ProductResponse(
            p.getId(),
            p.getName(),
            p.getCategory(),
            p.getPrice(),
            p.getQuantity(),
            p.getBrand().getId(),
            p.getBrand().getName()
        );
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ProductResponse> getAll() {
        return productService.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping(
        value = "/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ProductResponse getById(@PathVariable Integer id) {
        return toResponse(findProduct(id));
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
    public ResponseEntity<ProductResponse> create(
            @RequestBody ProductRequest request) {

        Product product = new Product();
        fillProduct(product, request);

        Product saved = productService.save(product);

        return ResponseEntity
                .created(URI.create("/api/products/" + saved.getId()))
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
    public ProductResponse update(
            @PathVariable Integer id,
            @RequestBody ProductRequest request) {

        Product product = findProduct(id);

        fillProduct(product, request);

        return toResponse(productService.save(product));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        Product product = findProduct(id);
        productService.delete(product.getId());
    }

    private Product findProduct(Integer id) {
        Product product = productService.findById(id);

        if (product == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Товар не найден"
            );
        }

        return product;
    }

    private void fillProduct(
            Product product,
            ProductRequest request) {

        if (request.name() == null
                || request.name().isBlank()
                || request.category() == null
                || request.category().isBlank()
                || request.price() == null
                || request.price().signum() < 0
                || request.quantity() == null
                || request.quantity() < 0
                || request.brandId() == null) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Некорректные данные товара"
            );
        }

        Brand brand = brandService.findById(request.brandId());

        if (brand == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Указанный бренд не найден"
            );
        }

        product.setName(request.name());
        product.setCategory(request.category());
        product.setPrice(request.price());
        product.setQuantity(request.quantity());
        product.setBrand(brand);
    }
}
