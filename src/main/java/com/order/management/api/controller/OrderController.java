package com.order.management.api.controller;

import com.order.management.api.dto.OrderRequestDto;
import com.order.management.api.dto.OrderResponseDto;
import com.order.management.domain.Order;
import com.order.management.mapper.OrderMapper;
import com.order.management.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    private final OrderMapper orderMapper;

    public OrderController(OrderService orderService, OrderMapper orderMapper){
        this.orderService = orderService;
        this.orderMapper = orderMapper;
    }

    @PostMapping
    public OrderResponseDto createOrder(@RequestBody OrderRequestDto orderRequestDto) {
        Order order = orderService.createOrder(orderMapper.orderRequestDtoToOrder(orderRequestDto));
        return orderMapper.orderToOrderResponseDto(order);
    }

    @GetMapping("/{id}")
    public OrderResponseDto getOrder(@PathVariable Long id) {
        Order order = orderService.getOrder(id);
        return orderMapper.orderToOrderResponseDto(order);
    }

    @PutMapping("/{id}")
    public OrderResponseDto updateOrder(@RequestBody OrderRequestDto orderRequestDto, @PathVariable Long id) {
        Order order = orderService.updateOrder(id, orderMapper.orderRequestDtoToOrder(orderRequestDto));
        return orderMapper.orderToOrderResponseDto(order);
    }

    @DeleteMapping("/{id}")
    public OrderResponseDto deleteOrder(@PathVariable Long id) {
        Order order = orderService.deleteOrder(id);
        return orderMapper.orderToOrderResponseDto(order);
    }

}
