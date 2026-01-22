package com.oms.service;

import com.oms.model.*;
import com.oms.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public Order create(Order order) {
        order.setStatus(OrderStatus.CREATED);
        return repo.save(order);
    }
}
