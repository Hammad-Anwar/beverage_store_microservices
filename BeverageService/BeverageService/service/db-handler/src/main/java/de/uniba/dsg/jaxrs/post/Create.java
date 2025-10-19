package de.uniba.dsg.jaxrs.post;

import java.net.URI;

import de.uniba.dsg.jaxrs.model.Bottle;
import de.uniba.dsg.jaxrs.model.Crate;
import de.uniba.dsg.jaxrs.stubs.BeverageService;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;
import jakarta.ws.rs.core.UriInfo;

@Path("beverages")
public class Create {

    @POST
    @Path("bottles")
    public Response createBottle(Bottle newBottle, @Context UriInfo uriInfo) {
    	Bottle bottle = BeverageService.getInstance().addBottle(newBottle);

        if (bottle == null) {
            throw new WebApplicationException("Invalid request body" , 400);
        }

        UriBuilder uriBuilder = uriInfo.getAbsolutePathBuilder();
        uriBuilder.path(Integer.toString(bottle.getId())); // Assuming getId() returns the ID of the order
        URI location = uriBuilder.build();

        return Response.created(location).entity(bottle).build();
    }

    @POST
    @Path("crates")
    public Response createCrate(Crate newCrate, @Context UriInfo uriInfo) {
    	Crate crate = BeverageService.getInstance().addCrate(newCrate);

        if (crate == null) {
            throw new WebApplicationException("Invalid request body" , 400);
        }

        UriBuilder uriBuilder = uriInfo.getAbsolutePathBuilder();
        uriBuilder.path(Integer.toString(crate.getId())); // Assuming getId() returns the ID of the order
        URI location = uriBuilder.build();

        return Response.created(location).entity(crate).build();
    }
}
