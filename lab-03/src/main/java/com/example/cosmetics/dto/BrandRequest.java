package com.example.cosmetics.dto;

public record BrandRequest(
    String name,
    String country,
    String description
) {
}
