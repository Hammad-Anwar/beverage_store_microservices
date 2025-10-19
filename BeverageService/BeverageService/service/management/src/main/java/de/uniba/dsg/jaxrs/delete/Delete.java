package de.uniba.dsg.jaxrs.delete;

import jakarta.ws.rs.DELETE;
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
public class Delete {

    private static final String BASE_URL = "http://db-handler-service:9999/v1/beverages/";
    private static final Logger logger = Logger.getLogger(Delete.class.getName());
    private Response deleteBeverage(String type, final int id) {
        try (Client client = ClientBuilder.newClient();
             Response response = client.target(BASE_URL + type + id)
                                       .request(MediaType.APPLICATION_JSON)
                                       .delete()) {
            logger.info("Delete Management /beverages/" + type );
            System.out.println("Status code: " + response.getStatus());
            if (response.getStatus() == 500) {
                return Response.status(Response.Status.BAD_REQUEST)
                               .entity("Failed to call the API")
                               .build();
            }
            return Response.status(response.getStatus()).build();
        }
    }

    @DELETE
    @Path("bottles/{bottleId}")
    public Response deleteBottles(@Context final UriInfo uriInfo, @PathParam("bottleId") final int id) {
        return deleteBeverage("bottles/", id);
    }

    @DELETE
    @Path("crates/{crateId}")
    public Response deleteCrates(@Context final UriInfo uriInfo, @PathParam("crateId") final int id) {
        return deleteBeverage("crates/", id);
    }
}