package com.example.cosmetics.dto;

public record BrandResponse(
    Integer id,
    String name,
    String country,
    String description
) {
}
