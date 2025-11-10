package com.order.management.common;


import com.order.management.domain.Order;
import com.order.management.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Component
@EnableScheduling
@RequiredArgsConstructor
public class OrderStatusScheduler {
    private static final Logger log = LoggerFactory.getLogger(OrderStatusScheduler.class);

    private final OrderService orderService;

    @Scheduled(cron = "0 * * * * *")
    @Transactional
    public void markUnprocessedAsProcessed(){
        List<Order> updated = orderService.bulkMarkProcessed();
        updated.forEach(order -> log.info("Scheduler marked order id: {} as PROCESSED", order.getId()));
    }
}