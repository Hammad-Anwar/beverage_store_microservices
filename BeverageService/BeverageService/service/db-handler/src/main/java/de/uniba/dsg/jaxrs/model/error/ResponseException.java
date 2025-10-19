package de.uniba.dsg.jaxrs.model.error;

import jakarta.ws.rs.core.Response;

public class ResponseException extends RuntimeException{
    public Response.Status status;

    public ResponseException() {};

    public ResponseException(String message, Response.Status status){
        super(message);
        this.status = status;
    } 

    public Response.Status getStatus() {
        return this.status;
    }
}
