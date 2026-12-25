package com.example.cosmetics.controller;

import com.example.cosmetics.entity.Brand;
import com.example.cosmetics.entity.Product;
import com.example.cosmetics.service.BrandService;
import com.example.cosmetics.service.ProductService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
public class ProductController {

    private final ProductService productService;
    private final BrandService brandService;

    public ProductController(
            ProductService productService,
            BrandService brandService) {
        this.productService = productService;
        this.brandService = brandService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/products";
    }

    @GetMapping("/products")
    public String list(Model model) {
        model.addAttribute("products", productService.findAll());
        model.addAttribute("brands", brandService.findAll());
        return "products";
    }

    @GetMapping("/products/new")
    public String newProduct(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("brands", brandService.findAll());
        return "product-form";
    }

    @GetMapping("/products/edit/{id}")
    public String editProduct(@PathVariable Integer id, Model model) {
        Product product = productService.findById(id);

        if (product == null) {
            return "redirect:/products";
        }

        model.addAttribute("product", product);
        model.addAttribute("brands", brandService.findAll());
        return "product-form";
    }

    @PostMapping("/products/save")
    public String saveProduct(
            @RequestParam(required = false) Integer id,
            @RequestParam String name,
            @RequestParam String category,
            @RequestParam BigDecimal price,
            @RequestParam Integer quantity,
            @RequestParam Integer brandId) {

        if (name.isBlank() || category.isBlank()
                || price.signum() < 0 || quantity < 0) {
            return "redirect:/products";
        }

        Brand brand = brandService.findById(brandId);

        if (brand == null) {
            return "redirect:/products";
        }

        Product product;

        if (id == null) {
            product = new Product();
        } else {
            product = productService.findById(id);

            if (product == null) {
                return "redirect:/products";
            }
        }

        product.setName(name);
        product.setCategory(category);
        product.setPrice(price);
        product.setQuantity(quantity);
        product.setBrand(brand);

        productService.save(product);

        return "redirect:/products";
    }

    @PostMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Integer id) {
        if (productService.findById(id) != null) {
            productService.delete(id);
        }

        return "redirect:/products";
    }
}
