package de.uniba.dsg.jaxrs.provider;

import de.uniba.dsg.jaxrs.dto.ApiErrorResponse;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class GlobalApiExceptionMapper implements ExceptionMapper<RuntimeException> {

    @Override
    public Response toResponse(RuntimeException ex) {
        ApiErrorResponse payload = new ApiErrorResponse(ex.getMessage());
        if (ex instanceof NotFoundException) {
            // mapped to 404 Not Found
            return Response
                    .status(Response.Status.NOT_FOUND)
                    .entity(payload)
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        } else if (ex instanceof IllegalStateException) {
            // mapped to 409 Conflict
            return Response
                    .status(Response.Status.CONFLICT)
                    .entity(payload)
                    .type(MediaType.APPLICATION_JSON)
                    .build();

        } else if (ex instanceof IllegalArgumentException) {
            // mapped to 400 Bad Request
            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(payload)
                    .type(MediaType.APPLICATION_JSON)
                    .build();

        } else {
            // fallback for everything else
            return Response
                    .status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ApiErrorResponse("An unexpected error occurred"))
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }
    }
}
