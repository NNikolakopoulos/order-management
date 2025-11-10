package com.order.management.mapper;

import com.order.management.api.dto.OrderLineRequestDto;
import com.order.management.api.dto.OrderLineResponseDto;
import com.order.management.domain.OrderLine;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderLineMapper {
    OrderLine orderLineRequestDtoToOrderLine(OrderLineRequestDto orderLineRequestDto);
    OrderLineResponseDto orderLineToOrderLineResponseDto(OrderLine orderLine);
}
