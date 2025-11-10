package com.order.management.api.dto;

import java.math.BigDecimal;

public record OrderLineResponseDto(
        Long id,
        String productId,
        Integer quantity,
        BigDecimal price
){}
