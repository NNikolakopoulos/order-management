package com.order.management.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public record OrderLineRequestDto(
        @NotBlank
        String productId,
        @Min(1)
        Integer quantity,
        BigDecimal price
){}
