package de.uniba.dsg.jaxrs.get;

import java.util.List;

import de.uniba.dsg.jaxrs.model.Bottle;
import de.uniba.dsg.jaxrs.model.Crate;
import de.uniba.dsg.jaxrs.stubs.BeverageService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;


@Path("beverages")
@Produces(MediaType.APPLICATION_JSON)
public class ReadAll {

    @GET
    @Path("bottles")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Bottle> getBottles() {
        return BeverageService.getInstance().getBottles();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("crates")
    public List<Crate> getCrates() {
        return BeverageService.getInstance().getCrates();
    }
}
