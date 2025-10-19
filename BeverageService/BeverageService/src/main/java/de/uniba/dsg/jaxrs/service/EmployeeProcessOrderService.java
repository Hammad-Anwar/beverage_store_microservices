package de.uniba.dsg.jaxrs.service;

import de.uniba.dsg.jaxrs.db.DB;
import de.uniba.dsg.jaxrs.dto.customer.OrderDetailsDto;
import de.uniba.dsg.jaxrs.model.Order;
import de.uniba.dsg.jaxrs.model.OrderStatus;
import jakarta.ws.rs.NotFoundException;

import java.util.Optional;

public class EmployeeProcessOrderService {
    private static final DB db = DB.getInstance();
    public static final EmployeeProcessOrderService instance = new EmployeeProcessOrderService();

    private EmployeeProcessOrderService() {
        // Private constructor to enforce singleton pattern
    }

    public OrderDetailsDto processOrder(int orderId, OrderStatus newStatus) {
        Order order = db.getOrders().stream()
                .filter(o -> o.getOrderId() == orderId)
                .findFirst()
                .orElseThrow(() ->
                        new NotFoundException("Order not found: ID=" + orderId)
                );

        if (order.getStatus() != OrderStatus.SUBMITTED) {
            throw new IllegalStateException(
                    "Cannot process order " + orderId +
                            " because its status is " + order.getStatus()
            );
        }

        if (newStatus != OrderStatus.PROCESSED && newStatus != OrderStatus.CANCELLED) {
            throw new IllegalArgumentException("Invalid status update: only PROCESSED or CANCELLED allowed.");
        }

        order.setStatus(newStatus);
        return OrderMapper.toOrderDetailsDto(order);
    }
}
