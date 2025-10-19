package de.uniba.dsg.jaxrs.get;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.util.logging.Logger;

@Path("beverages")
@Produces(MediaType.APPLICATION_JSON)
public class ReadSingle {

    private static final String BASE_URL = "http://db-handler-service:9999/v1/beverages/";
    private static final Logger logger = Logger.getLogger(ReadSingle.class.getName());
    private Response fetchBeverages(String type, int id) {
        try (Client client = ClientBuilder.newClient();
             Response response = client.target(BASE_URL + type +id)
                                       .request(MediaType.APPLICATION_JSON)
                                       .get()) {
            logger.info("GET Management single /beverages/" + type );
            System.out.println("Status code: " + response.getStatus());
            if (response.getStatus() >= 400) {
                return Response.status(Response.Status.BAD_REQUEST)
                               .entity("Failed to call the API")
                               .build();
            }
            String responseBody = response.readEntity(String.class);
            return Response.ok(responseBody).build();
        }
    }

    @GET
    @Path("bottles/{bottleId}")
    public Response getBottle(@Context final UriInfo uriInfo, @PathParam("bottleId") final int id) {
        return fetchBeverages("bottles/", id);
    }

    @GET
    @Path("crates/{crateId}")
    public Response getCrate(@Context final UriInfo uriInfo, @PathParam("crateId") final int id) {
        return fetchBeverages("crates/", id);
    }
}