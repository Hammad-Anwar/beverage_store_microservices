package de.uniba.dsg.jaxrs.get;

import de.uniba.dsg.jaxrs.model.Bottle;
import de.uniba.dsg.jaxrs.model.Crate;
import de.uniba.dsg.jaxrs.stubs.BeverageService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.WebApplicationException;

@Path("beverages")
public class ReadSingle {

    @GET
    @Path("bottles/{bottle-id}")
    public Bottle getBottle(@PathParam("bottle-id") int id) {
    	Bottle bottle = BeverageService.getInstance().getBottleById(id);

        if (bottle == null) {
            throw new WebApplicationException("No beverage found with id: " + id, 404);
        }
        return bottle;
    }

    @GET
    @Path("crates/{crate-id}")
    public Crate getCrate(@PathParam("crate-id") int id) {
    	Crate crate = BeverageService.getInstance().getCrateById(id);

        if (crate == null) {
            throw new WebApplicationException("No crate found with id: " + id, 404);
        }
        return crate;
    }
}
