package com.order.management.api.dto;

import jakarta.annotation.Nonnull;
import jakarta.validation.constraints.NotBlank;

import java.sql.Timestamp;
import java.util.List;

public record OrderRequestDto(
    @NotBlank
    String customerName,
    Timestamp orderDate,
    @Nonnull
    List<OrderLineRequestDto> orderLines
){}
