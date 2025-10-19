package de.uniba.dsg.jaxrs.resources.employees;

// ## Handles order processing ##

import de.uniba.dsg.jaxrs.dto.OrderStatusDto;
import de.uniba.dsg.jaxrs.dto.customer.OrderDetailsDto;
import de.uniba.dsg.jaxrs.model.OrderStatus;
import de.uniba.dsg.jaxrs.service.EmployeeProcessOrderService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.logging.Logger;

@Path("/employee/order")

public class EmployeeProcessOrderResource {
    private static final Logger logger = Logger.getLogger("EmployeeProcessOrderResource");
    private final EmployeeProcessOrderService employeeProcessOrderService = EmployeeProcessOrderService.instance;

    @PUT
    @Path("/{orderId}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response processOrder(@PathParam("orderId") int orderId, OrderStatusDto orderStatusDto)
    {
        String newStatus = orderStatusDto.getStatus();
        logger.info("POST /employee/order/ "+ orderId + " to set status: "+ newStatus );
        if (newStatus == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("New status must be provided.")
                    .build();
        }
        OrderStatus status;
        try {
            status = OrderStatus.valueOf(newStatus.trim().toUpperCase());
            System.out.println("Order status: " + status);
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Invalid order status: " + newStatus)
                    .build();
        }
        OrderDetailsDto updatedOrder = employeeProcessOrderService.processOrder(orderId, status);
        return Response.ok(updatedOrder).build();
    }


}