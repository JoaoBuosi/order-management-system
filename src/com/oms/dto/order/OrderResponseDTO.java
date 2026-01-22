package com.oms.dto.order;

import com.oms.model.OrderStatus;

import java.util.List;

public class OrderResponseDTO {

    private Long orderId;
    private String userName;
    private OrderStatus status;
    private List<OrderItemResponseDTO> items;

    public OrderResponseDTO(Long orderId,
                            String userName,
                            OrderStatus status,
                            List<OrderItemResponseDTO> items) {
        this.orderId = orderId;
        this.userName = userName;
        this.status = status;
        this.items = items;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getUserName() {
        return userName;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<OrderItemResponseDTO> getItems() {
        return items;
    }
}
