package de.uniba.dsg.jaxrs.post;

import java.net.URI;
import java.util.logging.Logger;

import de.uniba.dsg.jaxrs.model.BottleDTO;
import de.uniba.dsg.jaxrs.model.dto.BeveragePostDTO;
import de.uniba.dsg.jaxrs.model.dto.BottlePostDTO;
import de.uniba.dsg.jaxrs.model.dto.CratePostDTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;
import jakarta.ws.rs.core.UriInfo;

@Path("beverages")
@Produces(MediaType.APPLICATION_JSON)
public class Create {

    private static final String BASE_URL = "http://db-handler-service:9999/v1/beverages/";
    private static final Logger logger = Logger.getLogger(Create.class.getName());
    @Produces({MediaType.APPLICATION_JSON})
    @Consumes({MediaType.APPLICATION_JSON})
    private Response createBeverage(String type, BeveragePostDTO newBeverage, @Context final UriInfo uriInfo) {
        try (Client client = ClientBuilder.newClient();
             Response response = client.target(BASE_URL + type)
                                       .request(MediaType.APPLICATION_JSON)
                                       .post(Entity.json(newBeverage))) {

            logger.info("POST management /beverages/" + type );
            System.out.println("Status code: " + response.getStatus());
            if (response.getStatus() >= 400) {
                return Response.status(Response.Status.BAD_REQUEST)
                                .entity("There was an error with your request!")
                                .build();
            }

            BottleDTO responseBody = response.readEntity(BottleDTO.class);
            UriBuilder uriBuilder = uriInfo.getAbsolutePathBuilder();
            uriBuilder.path(Integer.toString(responseBody.getId())); // Assuming getId() returns the ID of the order
            URI location = uriBuilder.build();
            return Response.created(location).entity(responseBody).build();
        }
    }

    @POST
    @Path("bottles")
    public Response postBottles(@Valid final BottlePostDTO newBottle, @Context final UriInfo uriInfo) {
        return createBeverage("bottles", newBottle, uriInfo);
    }

    @POST
    @Path("crates")
    public Response postCrates(@Valid final CratePostDTO newCrate, @Context final UriInfo uriInfo) {
        return createBeverage("crates", newCrate, uriInfo);
    }
}