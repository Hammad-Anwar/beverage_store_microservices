package de.uniba.dsg.jaxrs.put;

import de.uniba.dsg.jaxrs.model.Beverage;
import de.uniba.dsg.jaxrs.model.Bottle;
import de.uniba.dsg.jaxrs.model.Crate;
import de.uniba.dsg.jaxrs.stubs.BeverageService;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

@Path("beverages")
public class Update {

    @PUT
    @Path("bottles/{bottle-id}")
    public Response updateBottle(@PathParam("bottle-id") int id, Bottle updatedBeverage) {
        Bottle bottle = BeverageService.getInstance().getBottleById(id);
        if (bottle == null) {
            throw new WebApplicationException("No cat found with id: " + id, 404);
        }

        if (updatedBeverage == null) {
            throw new WebApplicationException("Invalid request body", 400);
        }

        Bottle resultBottle = BeverageService.getInstance().updateBottle(id, updatedBeverage);
        return Response.ok().entity(resultBottle).build();
    }

    @PUT
    @Path("crates/{crate-id}")
    public Response updateCrate(@PathParam("crate-id") int id, Crate updatedBeverage) {
        Crate crate = BeverageService.getInstance().getCrateById(id);
        if (crate == null) {
            throw new WebApplicationException("No crate found with id: " + id, 404);
        }

        if (updatedBeverage == null) {
            throw new WebApplicationException("Invalid request body", 400);
        }

        Crate resultCrate = BeverageService.getInstance().updateCrate(id, updatedBeverage);
        return Response.ok().entity(resultCrate).build();
    }
}
