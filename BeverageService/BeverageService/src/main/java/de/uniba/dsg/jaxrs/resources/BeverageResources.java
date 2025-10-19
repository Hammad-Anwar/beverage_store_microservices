package de.uniba.dsg.jaxrs.resources;
import de.uniba.dsg.jaxrs.dto.ApiErrorResponse;
import de.uniba.dsg.jaxrs.dto.BottleListXml;
import de.uniba.dsg.jaxrs.dto.CrateListXml;
import de.uniba.dsg.jaxrs.dto.customer.OrderDetailsDto;
import de.uniba.dsg.jaxrs.dto.customer.OrdersXmlWrapper;
import de.uniba.dsg.jaxrs.model.Bottle;
import de.uniba.dsg.jaxrs.model.Crate;
import de.uniba.dsg.jaxrs.service.BeverageService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.logging.Logger;

@Path("/beverages")
@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
public class BeverageResources
{
    private final BeverageService service = new BeverageService();
    private static final Logger logger = Logger.getLogger("BeverageResources");

    // ******************************* GET BOTTLES & CRATES RESTAPI ********************************
    @GET
    @Path("/bottles")
    public Response getBottles(
            @QueryParam("query") String query,
            @QueryParam("minPrice") Double minPrice,
            @QueryParam("maxPrice") Double maxPrice,
            @QueryParam("page") Integer page,
            @QueryParam("perPage") Integer perPage)
    {
        logger.info("GET /beverages/bottles called with query: " + query + ", minPrice: " + minPrice + ", maxPrice: " + maxPrice + ", page: " + page + ", perPage: " + perPage);

        List<Bottle> bottles = service.getBottles(query, minPrice, maxPrice);
        Response.ResponseBuilder responseBuilder;

        // If page and perPage are provided, paginate the results
        if (page != null && perPage != null && page > 0 && perPage > 0) {
            bottles = BeverageService.findPaginated(bottles, perPage, page);
            BottleListXml wrapperBottles = new BottleListXml(bottles);
            responseBuilder = Response.ok(wrapperBottles);
            responseBuilder.links(getPaginationLinks(page,perPage, service::getBottleSize));    //method reference to get the total number of bottles
        }
        // If no pagination parameters are provided, return all results
        else {
            BottleListXml wrapperBottles = new BottleListXml(bottles);
            responseBuilder = Response.ok(wrapperBottles);
        }
        return responseBuilder.build();
    }

    @GET
    @Path("/crates")
    public Response getCrates(
            @QueryParam("query") String query,
            @QueryParam("minPrice") Double minPrice,
            @QueryParam("maxPrice") Double maxPrice,
            @QueryParam("page") Integer page,
            @QueryParam("perPage") Integer perPage)
    {
        logger.info("GET /beverages/crates called with query: " + query + ", minPrice: " + minPrice + ", maxPrice: " + maxPrice);

        List<Crate> crates = service.getCrates(query, minPrice, maxPrice);
        Response.ResponseBuilder responseBuilder;
        // If page and perPage are provided, paginate the results
        if (page != null && perPage != null && page > 0 && perPage > 0) {
            crates = BeverageService.findPaginated(crates, perPage, page);
            CrateListXml wrapperCrates = new CrateListXml(crates);
            responseBuilder = Response.ok(wrapperCrates);
            responseBuilder.links(getPaginationLinks(page,perPage, service::getCrateSize)); // method reference to get the total number of crates
        }
        // If no pagination parameters are provided, return all results
        else {
            CrateListXml wrapperCrates = new CrateListXml(crates);
            responseBuilder = Response.ok(wrapperCrates);
        }
        return responseBuilder.build();
    }

    // ******************************* GET ORDERS RESTAPI ********************************
    @GET
    @Path("/orders")
    public Response getAllOrders(
            @QueryParam("page")    Integer page,
            @QueryParam("perPage") Integer perPage) {
        logger.info("GET /beverages/orders called with page=" + page + ", perPage=" + perPage);

        List<OrderDetailsDto> allOrders = service.getAllOrders();
        Response.ResponseBuilder rb;

        if (page != null && perPage != null && page > 0 && perPage > 0) {
            List<OrderDetailsDto> paged =
                    BeverageService.findPaginated(allOrders, perPage, page);

            OrdersXmlWrapper wrapperOrders = new OrdersXmlWrapper(paged);
            rb = Response.ok(wrapperOrders);

            Supplier<Integer> totalCountSupplier = service::getOrderCount;
            rb.links(getPaginationLinks(page, perPage, totalCountSupplier));
        }
        else {
            OrdersXmlWrapper wrapperOrders = new OrdersXmlWrapper(allOrders);
            rb = Response.ok(wrapperOrders);
        }
        return rb.build();
    }

    @GET
    @Path("/order/{id}")
    public Response getOrder(@PathParam("id") int id) {
        logger.info("GET /beverages/order/" + id + "called the single order by id");
        OrderDetailsDto dto = service.getOrder(id);

        if (dto == null) {
            logger.info("Order with id " + id + " does not exist");
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ApiErrorResponse("Order with id " + id + " not found"))
                    .build();
        }
        return Response.ok(dto).build();
    }

    // ******************************* PRIVATE METHOD FOR PAGINATION ********************************
    @Context
    private UriInfo uriInfo;
    public Link[] getPaginationLinks(
            int currentPage,
            int perPage,
            Supplier<Integer> getTotalItems)
    {
        List<Link> links = new ArrayList<>();

        int totalItems = getTotalItems.get();
        int lastPage = (int) Math.ceil((double) totalItems / perPage);

        // Ensure currentPage is within valid range
        if (currentPage > 0 && currentPage <= lastPage)
        {
            links.add(Link.fromUri(
                            uriInfo.getBaseUriBuilder()
                                    .path(BeverageResources.class)
                                    .queryParam("page", currentPage)
                                    .queryParam("perPage", perPage)
                                    .build())
                    .rel("current").build());
        }

        // Only add "previous" link if currentPage > 1
        if (currentPage > 1)
        {
            links.add(Link.fromUri(
                            uriInfo.getBaseUriBuilder()
                                    .path(BeverageResources.class)
                                    .queryParam("page", currentPage - 1)
                                    .queryParam("perPage", perPage)
                                    .build())
                    .rel("previous").build());
        }

        // Only add "next" link if currentPage < lastPage
        if (currentPage < lastPage)
        {
            links.add(Link.fromUri(
                            uriInfo.getBaseUriBuilder()
                                    .path(BeverageResources.class)
                                    .queryParam("page", currentPage + 1)
                                    .queryParam("perPage", perPage)
                                    .build())
                    .rel("next").build());
        }
        return links.toArray(new Link[0]);
    }



}
