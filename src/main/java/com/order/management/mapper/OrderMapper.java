package com.order.management.mapper;

import com.order.management.api.dto.OrderRequestDto;
import com.order.management.api.dto.OrderResponseDto;
import com.order.management.domain.Order;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.math.BigDecimal;

@Mapper(componentModel = "spring", uses = {OrderLineMapper.class})
public interface OrderMapper {
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "orderLines", source = "orderLines")
    Order orderRequestDtoToOrder(OrderRequestDto orderRequestDto);
    @Mapping(target = "orderLines", source = "orderLines")
    @Mapping(target = "totalAmount", expression = "java(calculateTotalAmount(order))")
    OrderResponseDto orderToOrderResponseDto(Order order);

    default BigDecimal calculateTotalAmount(Order order) {
        if (order.getOrderLines().isEmpty()) {
            return BigDecimal.ZERO;
        }
        return order.getOrderLines().stream()
                .map(line -> line.getPrice().multiply(new BigDecimal(line.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @AfterMapping
    default void setBackrefs(@MappingTarget Order order) {
        if (order.getOrderLines() != null) {
            order.getOrderLines().forEach(ol -> ol.setOrder(order));
        }
    }
}
