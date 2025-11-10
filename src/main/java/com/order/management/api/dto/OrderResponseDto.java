package com.order.management.api.dto;

import com.order.management.domain.OrderStatus;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

public record OrderResponseDto(
    Long id,
    String customerName,
    OrderStatus status,
    Timestamp orderDate,
    List<OrderLineResponseDto> orderLines,
    BigDecimal totalAmount
){}
