package com.oms.dto.order;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class OrderRequestDTO {

    @NotNull(message = "User ID is required")
    private Long userId;

    @Size(min = 1, message = "Order must have at least one item")
    private List<OrderItemRequestDTO> items;

    public Long getUserId() {
        return userId;
    }

    public List<OrderItemRequestDTO> getItems() {
        return items;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setItems(List<OrderItemRequestDTO> items) {
        this.items = items;
    }
}
