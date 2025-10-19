package de.uniba.dsg.jaxrs.service;

import de.uniba.dsg.jaxrs.db.DB;
import de.uniba.dsg.jaxrs.dto.customer.*;
import de.uniba.dsg.jaxrs.model.*;
import jakarta.ws.rs.NotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerOrderService {
    private static final DB db = DB.getInstance();

    /**
     * Create a new order:
     */
    public OrderDetailsDto createOrder(OrderDto orderDto) {
        validateOrderDto(orderDto);

        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0.0;

        // Reserve stock for each line item
        for (OrderItemDto dto : orderDto.getItems()) {
            Beverage beverage = findAndReserveBeverage(dto);
            orderItems.add(new OrderItem(dto.getBeverageId(), beverage, dto.getQuantity()));
            total += getBeveragePrice(beverage) * dto.getQuantity();
        }

        // Create the Order model (use db.getNextOrderId() for a new integer ID).
        Order order = new Order(
                db.getNextOrderId(),
                orderItems,
                total,
                OrderStatus.SUBMITTED
        );
        db.getOrders().add(order);

        return OrderMapper.toOrderDetailsDto(order);
    }


    /**
     * Update an existing order (only if status == SUBMITTED).
     */
    public OrderDetailsDto updateOrder(int id, OrderDto orderDto) {
        Optional<Order> orderOpt = db.getOrders().stream()
                .filter(o -> o.getOrderId() == id)
                .findFirst();
        if (orderOpt.isEmpty()) {
            return null;
        }
        Order order = orderOpt.get();

        if (order.getStatus() != OrderStatus.SUBMITTED) {
            throw new IllegalStateException(String.format(
                    "Order Id: %d, is in status '%s' and cannot be modified. Only orders with status 'SUBMITTED' are updatable.",
                    order.getOrderId(),
                    order.getStatus()
            ));
        }

        // Restore stock from the old items
        restoreStock(order);

        // Clear old line-items
        order.getPositions().clear();
        double total = 0.0;

        // Reserve stock for the new items
        for (OrderItemDto dto : orderDto.getItems()) {
            Beverage beverage = findAndReserveBeverage(dto);
            order.getPositions().add(new OrderItem(dto.getBeverageId(), beverage, dto.getQuantity()));
            total += getBeveragePrice(beverage) * dto.getQuantity();
        }
        order.setPrice(total);

        return OrderMapper.toOrderDetailsDto(order);
    }

    /**
     * Cancel an order if and only if its status == SUBMITTED.
     */
    public boolean cancelOrder(int id) {
        Optional<Order> orderOpt = db.getOrders().stream()
                .filter(o -> o.getOrderId() == id)
                .findFirst();
        if (orderOpt.isEmpty()) {
            return false;
        }
        Order order = orderOpt.get();

        if (order.getStatus() != OrderStatus.SUBMITTED) {
            return false;
        }

        // Restore stock
        restoreStock(order);
        order.setStatus(OrderStatus.CANCELLED);
        return true;
    }

    // --- Helper Methods ---

    /**
     * Basic sanity check: ensure orderDto is not null, and has at least one line item.
     */
    private void validateOrderDto(OrderDto orderDto) {
        if (orderDto == null
                || orderDto.getItems() == null
                || orderDto.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item.");
        }
    }

    /**
     * Given a single OrderItemDto, look up the appropriate Bottle or Crate:
     */
    private Beverage findAndReserveBeverage(OrderItemDto dto) {
        String type = dto.getType();
        int beverageId = dto.getBeverageId();
        int quantity = dto.getQuantity();

        if ("bottle".equalsIgnoreCase(type)) {
            Bottle bottle = db.getBottles().stream()
                    .filter(b -> b.getId() == beverageId)
                    .findFirst()
                    .orElseThrow(() ->
                            new NotFoundException("Bottle not found: ID=" + beverageId));
            if (bottle.getInStock() < quantity) {
                throw new IllegalArgumentException(String.format(
                        "Cannot reserve %d bottles of ID=%d: only %d left in stock",
                        quantity, beverageId, bottle.getInStock()
                ));
            }
            //  Subtract from the *same* Bottle instance
            int before = bottle.getInStock();
            bottle.setInStock(before - quantity);
            System.out.printf(
                    "[DEBUG] Reserved %d units of Bottle(ID=%d). Stock: %d → %d%n",
                    quantity, beverageId, before, bottle.getInStock()
            );

            return bottle;

        } else if ("crate".equalsIgnoreCase(type)) {
            Crate crate = db.getCrates().stream()
                    .filter(c -> c.getId() == beverageId)
                    .findFirst()
                    .orElseThrow(() ->
                            new NotFoundException("Crate not found: ID=" + beverageId));
            if (crate.getInStock() < quantity) {
                throw new IllegalArgumentException(String.format(
                        "Cannot reserve %d crate of ID=%d: only %d left in stock",
                        quantity, beverageId, crate.getInStock()
                ));
            }

            // Subtract from the *same* Crate instance
            int before = crate.getInStock();
            crate.setInStock(before - quantity);
            System.out.printf(
                    "[DEBUG] Reserved %d units of Crate(ID=%d). Stock: %d → %d%n",
                    quantity, beverageId, before, crate.getInStock()
            );
            return crate;

        } else {
            throw new IllegalArgumentException("Invalid beverage type: " + type +
                    " (must be \"bottle\" or \"crate\")");
        }
    }

    /**
     * Return the unit‐price of the given beverage.
     */
    private double getBeveragePrice(Beverage beverage) {
        if (beverage instanceof Bottle) {
            return ((Bottle) beverage).getPrice();
        } else if (beverage instanceof Crate) {
            return ((Crate) beverage).getPrice();
        } else {
            return 0.0;
        }
    }

    /**
     * “Put back” stock for all line items on the given order.
     */
    private void restoreStock(Order order) {
        for (OrderItem item : order.getPositions()) {
            Beverage bev = item.getBeverage();
            int qty = item.getQuantity();

            if (bev instanceof Bottle) {
                Bottle b = (Bottle) bev;
                int before = b.getInStock();
                b.setInStock(before + qty);
                System.out.printf(
                        "[DEBUG] Restored %d units to Bottle(ID=%d). Stock: %d → %d%n",
                        qty, b.getId(), before, b.getInStock()
                );
            } else if (bev instanceof Crate) {
                Crate c = (Crate) bev;
                int before = c.getInStock();
                c.setInStock(before + qty);
                System.out.printf(
                        "[DEBUG] Restored %d units to Crate(ID=%d). Stock: %d → %d%n",
                        qty, c.getId(), before, c.getInStock()
                );
            }
        }
    }

}
