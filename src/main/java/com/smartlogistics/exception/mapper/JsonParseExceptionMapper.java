package com.smartlogistics.exception.mapper;

import com.smartlogistics.model.ErrorMessage;
import jakarta.json.bind.JsonbException;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.*;

@Provider
public class JsonParseExceptionMapper implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(Throwable ex) {

        if (ex instanceof JsonbException 
            || ex instanceof BadRequestException 
            || (ex instanceof ProcessingException && ex.getCause() instanceof JsonbException)) {

            ErrorMessage err = new ErrorMessage(
                    "Invalid or malformed JSON input",
                    Response.Status.BAD_REQUEST.getStatusCode(),   // 400
                    "http://smartlogistics/docs/errors"
            );
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(err)
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }

        // Let GenericExceptionMapper handle the rest
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(new ErrorMessage(
                        "Internal server error",
                        Response.Status.INTERNAL_SERVER_ERROR.getStatusCode(),
                        "http://smartlogistics/docs/errors"))
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
