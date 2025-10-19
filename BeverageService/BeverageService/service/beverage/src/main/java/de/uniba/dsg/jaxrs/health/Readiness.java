package de.uniba.dsg.jaxrs.health;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("ready")
public class Readiness {

    @GET
    public Response checkReadiness() {
        System.out.println("Succeeded readiness probe . . .");
        return Response.ok().build();
    }
}
