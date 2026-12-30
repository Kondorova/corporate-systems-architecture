package com.example.cosmetics.controller;

import com.example.cosmetics.entity.Brand;
import com.example.cosmetics.entity.Product;
import com.example.cosmetics.service.BrandService;
import com.example.cosmetics.service.ProductService;
import com.example.cosmetics.xml.XmlView;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class XmlCatalogController {

    private final ProductService productService;
    private final BrandService brandService;

    public XmlCatalogController(
            ProductService productService,
            BrandService brandService) {
        this.productService = productService;
        this.brandService = brandService;
    }

    private ResponseEntity<String> xml(String body) {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_XML)
                .body(body);
    }

    @GetMapping(
        value = "/api/products",
        produces = MediaType.APPLICATION_XML_VALUE
    )
    public ResponseEntity<String> products() {
        return xml(XmlView.products(
                productService.findAll(), true
        ));
    }

    @GetMapping(
        value = "/api/products/{id}",
        produces = MediaType.APPLICATION_XML_VALUE
    )
    public ResponseEntity<String> product(
            @PathVariable Integer id) {

        Product p = productService.findById(id);

        if (p == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Товар не найден"
            );
        }

        return xml(XmlView.products(List.of(p), false));
    }

    @GetMapping(
        value = "/api/brands",
        produces = MediaType.APPLICATION_XML_VALUE
    )
    public ResponseEntity<String> brands() {
        return xml(XmlView.brands(
                brandService.findAll(), true
        ));
    }

    @GetMapping(
        value = "/api/brands/{id}",
        produces = MediaType.APPLICATION_XML_VALUE
    )
    public ResponseEntity<String> brand(
            @PathVariable Integer id) {

        Brand b = brandService.findById(id);

        if (b == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Бренд не найден"
            );
        }

        return xml(XmlView.brands(List.of(b), false));
    }
}
