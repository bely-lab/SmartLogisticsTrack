package com.smartlogistics.exception.mapper;

import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.MediaType;
import com.smartlogistics.model.ErrorMessage;
import com.smartlogistics.exception.DataNotFoundException;

@Provider
public class DataNotFoundExceptionMapper implements ExceptionMapper<DataNotFoundException> {
    @Override
    public Response toResponse(DataNotFoundException ex) {
        ErrorMessage err = new ErrorMessage(ex.getMessage(), 404, "http://smartlogistics/docs/errors");
        return Response.status(Response.Status.NOT_FOUND).entity(err).type(MediaType.APPLICATION_JSON).build();
    }
}
