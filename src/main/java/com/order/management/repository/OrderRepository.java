package com.order.management.repository;

import com.order.management.domain.Order;
import com.order.management.domain.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long>{
    List<Order> findByStatus(OrderStatus status);
}
