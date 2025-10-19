package de.uniba.dsg.jaxrs.provider;

import de.uniba.dsg.jaxrs.dto.ApiErrorResponse;
import de.uniba.dsg.jaxrs.dto.ApiErrorResponse.ValidationError;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.*;
import java.util.List;
import java.util.stream.Collectors;

@Provider
public class CustomConstraintViolationExceptionMapper
        implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException ex) {
        List<ValidationError> errors = ex.getConstraintViolations().stream()
                .map(this::toValidationError)
                .collect(Collectors.toList());

        ApiErrorResponse payload = new ApiErrorResponse(errors);

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(payload)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }

    private ValidationError toValidationError(ConstraintViolation<?> cv) {
        String message = cv.getMessage();
        return new ValidationError(message);
    }
}
