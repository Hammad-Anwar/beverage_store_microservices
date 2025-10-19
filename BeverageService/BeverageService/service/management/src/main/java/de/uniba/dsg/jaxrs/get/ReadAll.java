package de.uniba.dsg.jaxrs.get;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.logging.Logger;

@Path("beverages")
@Produces(MediaType.APPLICATION_JSON)
public class ReadAll {

    private static final String BASE_URL = "http://db-handler-service:9999/v1/beverages/";
    private static final Logger logger = Logger.getLogger(ReadAll.class.getName());

    private Response fetchBeverages(String type) {
        try (Client client = ClientBuilder.newClient();
             Response response = client.target(BASE_URL + type)
                                       .request(MediaType.APPLICATION_JSON)
                                       .get()) {
            logger.info("GET Management /beverages/" + type );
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
    @Path("bottles")
    public Response getBottles() {
        return fetchBeverages("bottles");
    }

    @GET
    @Path("crates")
    public Response getCrates() {
        return fetchBeverages("crates");
    }
}