package com.smartlogistics.exception.mapper;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.*;
import com.smartlogistics.model.ErrorMessage;

@Provider
public class GenericExceptionMapper implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(Throwable ex) {
        int status;
        String message;

        if (ex instanceof WebApplicationException wae) {
            status = wae.getResponse().getStatus();
            message = wae.getMessage() != null ? wae.getMessage() : "HTTP " + status;
        } else {
            status = Response.Status.INTERNAL_SERVER_ERROR.getStatusCode(); // 500
            message = "Internal server error";
        }

        ErrorMessage err = new ErrorMessage(
                message,
                status,
                "http://smartlogistics/docs/errors"
        );

        return Response.status(status)
                .entity(err)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
