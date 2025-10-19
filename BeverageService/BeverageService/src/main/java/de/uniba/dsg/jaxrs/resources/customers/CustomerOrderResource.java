package de.uniba.dsg.jaxrs.resources.customers;

import de.uniba.dsg.jaxrs.dto.ApiErrorResponse;
import de.uniba.dsg.jaxrs.dto.customer.OrderDto;
import de.uniba.dsg.jaxrs.dto.customer.OrderDetailsDto;
import de.uniba.dsg.jaxrs.service.BeverageService;
import de.uniba.dsg.jaxrs.service.CustomerOrderService;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.util.List;
import java.util.logging.Logger;

@Path("/customer/order")
@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
@Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
public class CustomerOrderResource {
    private static final Logger logger = Logger.getLogger("CustomerOrderResource");
    private static final CustomerOrderService service = new CustomerOrderService();
    private static final BeverageService beverageService = new BeverageService();

    // ******************************* CREATE ORDER RESTAPI ********************************
    @POST
    public Response createOrder(@Valid OrderDto orderDto, @Context UriInfo uriInfo) {
            logger.info("POST /customer/order called with new order.");
            OrderDetailsDto created = service.createOrder(orderDto);

            // Build Location: /customer/order/{id}
            UriBuilder builder = uriInfo.getAbsolutePathBuilder()
                    .path(String.valueOf(created.getId()));
            return Response.created(builder.build())
                    .entity(created)
                    .build();
    }

    // ******************************* UPDATE ORDER RESTAPI ********************************
    @PUT
    @Path("/{id}")
    public Response updateOrder(@PathParam("id") int id,
                                @Valid OrderDto orderDto) {
            logger.info("PUT /customer/order/"+ id +" called to update the order.");
            OrderDetailsDto updated = service.updateOrder(id, orderDto);
            if (updated == null) {
                logger.warning("Order with id " + id + " does not exist");
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(new ApiErrorResponse("Order with ID=" + id + " not found"))
                        .build();
            }
            return Response.ok(updated).build();
    }

    // ******************************* CANCEL ORDER RESTAPI ********************************
    @PATCH
    @Path("/cancel/{id}")
    public Response cancelOrder(@PathParam("id") int id) {
        logger.info("PATCH /customer/order/cancel/ " + id + " called to cancel the order." );
        OrderDetailsDto existing = beverageService.getOrder(id);

        if (existing == null) {
            logger.warning("Order with id " + id + " does not exist");
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ApiErrorResponse("Order with ID=" + id + " not found"))
                    .build();
        }
        if (!"SUBMITTED".equals(existing.getStatus())) {
            logger.warning("Order cannot be cancelled because its status is: " + existing.getStatus());
            return Response.status(Response.Status.CONFLICT)
                    .entity(new ApiErrorResponse("Order cannot be cancelled because its status is "
                            + existing.getStatus()))
                    .build();
        }

        boolean cancelled = service.cancelOrder(id);
        if (!cancelled) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ApiErrorResponse("Failed to cancel order ID=" + id))
                    .build();
        }
        return Response.noContent().build();
    }
}
