package org.example.controller.dto;

import jakarta.validation.constraints.NotNull;
import org.example.model.OrderStatus;

public class UpdateStatusRequest {

    @NotNull
    private OrderStatus status;

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
