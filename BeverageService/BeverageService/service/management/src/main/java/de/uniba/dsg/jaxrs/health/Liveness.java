package de.uniba.dsg.jaxrs.health;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("healthy")
public class Liveness {

    @GET
    public Response checkLiveness() {
        System.out.println("Liveness probe . . . ");

        return Response.ok().build();
    }
}
