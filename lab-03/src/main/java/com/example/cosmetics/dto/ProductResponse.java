package com.example.cosmetics.dto;

import java.math.BigDecimal;

public record ProductResponse(
    Integer id,
    String name,
    String category,
    BigDecimal price,
    Integer quantity,
    Integer brandId,
    String brandName
) {
}
