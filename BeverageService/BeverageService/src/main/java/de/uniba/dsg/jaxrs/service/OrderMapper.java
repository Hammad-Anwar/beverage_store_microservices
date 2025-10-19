package de.uniba.dsg.jaxrs.service;

import de.uniba.dsg.jaxrs.model.*;
import de.uniba.dsg.jaxrs.dto.customer.*;
import java.util.List;
import java.util.stream.Collectors;

public class OrderMapper {
    public static OrderDetailsDto toOrderDetailsDto(Order order) {
        List<OrderItemDetailsDto> items = order.getPositions().stream()
                .map(OrderMapper::toOrderItemDetailsDto)
                .collect(Collectors.toList());


        return new OrderDetailsDto(
                order.getOrderId(),
                items,
                order.getPrice(),
                order.getStatus().name()
        );
    }

    private static OrderItemDetailsDto toOrderItemDetailsDto(OrderItem item) {
        OrderItemDetailsDto dto = new OrderItemDetailsDto();
        Beverage bev = item.getBeverage();

        dto.setBeverageId(bev.getId());
        dto.setQuantity(item.getQuantity());

        if (bev instanceof Bottle) {
            Bottle b = (Bottle) bev;
            dto.setType("bottle");
            dto.setName(b.getName());
            dto.setSupplier(b.getSupplier());
            dto.setAlcoholPercentage(b.getVolumePercent());
        } else if (bev instanceof Crate) {
            Crate c = (Crate) bev;
            dto.setType("crate");
            dto.setName(c.getBottle().getName()+ " (crate)");
            dto.setSupplier(c.getBottle().getSupplier());
            dto.setNoOfBottlesPerCrate(c.getNoOfBottles());
            dto.setAlcoholPercentage(c.getBottle().getVolumePercent());
        }
        return dto;
    }
}
