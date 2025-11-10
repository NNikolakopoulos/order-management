package com.order.management.service;


import com.order.management.domain.Order;
import com.order.management.domain.OrderStatus;
import com.order.management.exception.NotFoundException;
import com.order.management.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;


    public OrderService(OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }

    public Order createOrder(Order order){
        order.setStatus(OrderStatus.UNPROCESSED);
        return orderRepository.save(order);
    }

    public Order getOrder(Long id){
        return orderRepository.findById(id).orElseThrow(() -> new NotFoundException("Order not found: " + id));
    }

    public Order updateOrder(Long id, Order newOrder){
        Order existingOrder = orderRepository.findById(id).orElseThrow(() -> new NotFoundException("Order not found: " + id));
        existingOrder.getOrderLines().forEach(ol -> ol.setOrder(null));
        newOrder.setId(existingOrder.getId());
        newOrder.setStatus(OrderStatus.UNPROCESSED);
        newOrder.setOrderDate(existingOrder.getOrderDate());
        return orderRepository.save(newOrder);
    }

    public Order deleteOrder(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new NotFoundException("Order not found: " + id));
        orderRepository.delete(order);
        return order;
    }

    public List<Order> bulkMarkProcessed() {
        List<Order> orders = orderRepository.findByStatus(OrderStatus.UNPROCESSED);
        orders.forEach(order -> order.setStatus(OrderStatus.PROCESSED));
        return orderRepository.saveAll(orders);
    }
}
