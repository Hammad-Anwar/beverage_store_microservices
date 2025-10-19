package de.uniba.dsg.jaxrs.stubs;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

public class BeverageService {
    private static BeverageService instance;

    public static BeverageService getInstance() {
		return BeverageService.instance;
	}
    
    public Response getBottles() {
        Client client = ClientBuilder.newClient();
        WebTarget target = client.target("http://db-handler-service:9999/v1/beverages/bottles");

        Response response = target.request(MediaType.APPLICATION_JSON)
                                  .get();
        System.out.println(response.getStatus());
        if (response.getStatus() != 200) {
            return Response.status(Response.Status.BAD_REQUEST)
                           .entity("Failed to call the API")
                           .build();
        }
        String responseBody = response.readEntity(String.class);

        response.close();
        client.close();
        return Response.ok(responseBody).build();

    }

    public Response getCrates() {
        Client client = ClientBuilder.newClient();
        WebTarget target = client.target("http://db-handler-service:9999/v1/beverages/crates");

        Response response = target.request(MediaType.APPLICATION_JSON)
                                  .get();
        System.out.println(response.getStatus());
        if (response.getStatus() != 200) {
            return Response.status(Response.Status.BAD_REQUEST)
                           .entity("Failed to call the API")
                           .build();
        }

        String responseBody = response.readEntity(String.class);

        response.close();
        client.close();

        return Response.ok(responseBody).build();

    }
}
