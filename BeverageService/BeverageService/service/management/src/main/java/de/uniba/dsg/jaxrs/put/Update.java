package de.uniba.dsg.jaxrs.put;

import de.uniba.dsg.jaxrs.model.dto.BeveragePostDTO;
import de.uniba.dsg.jaxrs.model.dto.BottlePostDTO;
import de.uniba.dsg.jaxrs.model.dto.CratePostDTO;

import jakarta.validation.Valid;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.util.logging.Logger;

@Path("beverages")
@Produces(MediaType.APPLICATION_JSON)
public class Update {

    private static final String BASE_URL = "http://db-handler-service:9999/v1/beverages/";
    private static final Logger logger = Logger.getLogger(Update.class.getName());

    private Response updateBeverage(String type, BeveragePostDTO updatedBeverage, int id) {
        try (Client client = ClientBuilder.newClient();
             Response response = client.target(BASE_URL + type + id)
                                       .request(MediaType.APPLICATION_JSON)
                                       .put(Entity.json(updatedBeverage))) {
            logger.info("PUT Management /beverages/" + type );
            System.out.println("Status code: " + response.getStatus());
            if (response.getStatus() >= 400) {
                return Response.status(Response.Status.BAD_REQUEST)
                               .entity("There was an error with your")
                               .build();
            }
String responseBody = response.readEntity(String.class);
            return Response.ok(responseBody).build();
        }
    }

    @PUT
    @Path("bottles/{bottleId}")
    public Response updateBottle(@Context final UriInfo uriInfo, @PathParam("bottleId") final int id, @Valid final BottlePostDTO updatedBottle) {
        return updateBeverage("bottles/", updatedBottle, id);
    }

    @PUT
    @Path("crates/{crateId}")
    public Response updateCrate(@Context final UriInfo uriInfo, @PathParam("crateId") final int id, @Valid final CratePostDTO updatedCrate) {
        return updateBeverage("crates/", updatedCrate, id);
    }
}