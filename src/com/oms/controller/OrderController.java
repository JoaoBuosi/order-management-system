package com.oms.controller;

import com.oms.dto.order.*;
import com.oms.model.*;
import com.oms.repository.ProductRepository;
import com.oms.repository.UserRepository;
import com.oms.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;
    private final UserRepository userRepo;
    private final ProductRepository productRepo;

    public OrderController(OrderService service,
                           UserRepository userRepo,
                           ProductRepository productRepo) {
        this.service = service;
        this.userRepo = userRepo;
        this.productRepo = productRepo;
    }

    @PostMapping
    public OrderResponseDTO create(@Valid @RequestBody OrderRequestDTO dto) {

        User user = userRepo.findById(dto.getUserId()).orElseThrow();

        List<OrderItem> items = dto.getItems().stream().map(i -> {
            Product product = productRepo.findById(i.getProductId()).orElseThrow();
            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(i.getQuantity());
            return item;
        }).collect(Collectors.toList());

        Order order = new Order();
        order.setUser(user);
        order.setItems(items);

        Order saved = service.create(order);

        List<OrderItemResponseDTO> responseItems = saved.getItems().stream()
                .map(i -> new OrderItemResponseDTO(
                        i.getProduct().getName(),
                        i.getQuantity()
                )).collect(Collectors.toList());

        return new OrderResponseDTO(
                saved.getId(),
                user.getName(),
                saved.getStatus(),
                responseItems
        );
    }
}
