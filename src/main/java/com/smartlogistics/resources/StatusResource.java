package com.smartlogistics.resources;

import com.smartlogistics.model.StatusUpdate;
import com.smartlogistics.service.DeliveryService;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.net.URI;
import java.util.List;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StatusResource {
    private long deliveryId;
    private DeliveryService deliveryService = new DeliveryService();

    public StatusResource(long deliveryId) { this.deliveryId = deliveryId; }

    @GET
    public Response getStatusUpdates() {
        List<StatusUpdate> list = deliveryService.getStatusForDelivery(deliveryId);
        return Response.ok(list).build();
    }

    @POST
    public Response addStatusUpdate(StatusUpdate s, @Context UriInfo uriInfo) {
        StatusUpdate created = deliveryService.addStatus(deliveryId, s);
        URI uri = uriInfo.getBaseUriBuilder().path("deliveries").path(Long.toString(deliveryId)).path("status").path(Long.toString(created.getId())).build();
        return Response.created(uri).entity(created).build();
    }
}
