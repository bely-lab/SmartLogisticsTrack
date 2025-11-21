package com.smartlogistics.exception.mapper;

import com.smartlogistics.model.ErrorMessage;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.*;

@Provider
public class BadRequestExceptionMapper implements ExceptionMapper<BadRequestException> {

    @Override
    public Response toResponse(BadRequestException ex) {
        ErrorMessage err = new ErrorMessage(
                "Bad request: " + ex.getMessage(),
                Response.Status.BAD_REQUEST.getStatusCode(),   // 400
                "http://smartlogistics/docs/errors"
        );
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(err)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
