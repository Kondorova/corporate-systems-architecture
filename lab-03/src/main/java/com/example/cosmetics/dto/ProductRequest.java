package com.example.cosmetics.dto;

import java.math.BigDecimal;

public record ProductRequest(
    String name,
    String category,
    BigDecimal price,
    Integer quantity,
    Integer brandId
) {
}
