package de.uniba.dsg.jaxrs.delete;

import de.uniba.dsg.jaxrs.stubs.BeverageService;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.WebApplicationException;

@Path("beverages")
public class Delete {
    @DELETE
    @Path("bottles/{bottle-id}")
    public void deleteBeverage(@PathParam("bottle-id") int id) {
        boolean deleted = BeverageService.getInstance().deleteBottle(id);

        if (!deleted) {
            throw new WebApplicationException("No beverage found with id: " + id, 404);
        }
    }

    @DELETE
    @Path("crates/{crate-id}")
    public void deleteCrate(@PathParam("crate-id") int id) {
        boolean deleted = BeverageService.getInstance().deleteCrate(id);

        if (!deleted) {
            throw new WebApplicationException("No beverage found with id: " + id, 404);
        }
    }
}
