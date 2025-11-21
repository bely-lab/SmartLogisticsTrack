package com.smartlogistics.resources;

import com.smartlogistics.model.Delivery;
import com.smartlogistics.service.DeliveryService;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.net.URI;
import java.util.List;

@Path("/deliveries")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DeliveryResource {
    private DeliveryService deliveryService = new DeliveryService();

    @GET
    public Response getDeliveries(@QueryParam("status") String status, @QueryParam("start") Integer start, @QueryParam("size") Integer size, @Context UriInfo uriInfo) {
        List<Delivery> result;
        if (status != null) {
            result = deliveryService.getDeliveriesByStatus(status);
        } else if (start != null && size != null) {
            result = deliveryService.getDeliveriesPaginated(start, size);
        } else {
            result = deliveryService.getAllDeliveries();
        }
        // add HATEOAS links
        for (Delivery d : result) {
            d.getLinks().clear();
            d.addLink(uriInfo.getBaseUriBuilder().path("deliveries").path(Long.toString(d.getId())).build().toString(), "self");
            d.addLink(uriInfo.getBaseUriBuilder().path("deliveries").path(Long.toString(d.getId())).path("status").build().toString(), "status");
        }
        return Response.ok(result).build();
    }

    @POST
    public Response addDelivery(Delivery d, @Context UriInfo uriInfo) {
        Delivery created = deliveryService.addDelivery(d);
        URI uri = uriInfo.getAbsolutePathBuilder().path(Long.toString(created.getId())).build();
        created.getLinks().clear();
        created.addLink(uri.toString(), "self");
        created.addLink(uriInfo.getBaseUriBuilder().path("deliveries").path(Long.toString(created.getId())).path("status").build().toString(), "status");
        return Response.created(uri).entity(created).build();
    }

    @GET
    @Path("/{deliveryId}")
    public Response getDelivery(@PathParam("deliveryId") long id, @Context UriInfo uriInfo) {
        Delivery d = deliveryService.getDelivery(id);
        d.getLinks().clear();
        d.addLink(uriInfo.getBaseUriBuilder().path("deliveries").path(Long.toString(id)).build().toString(), "self");
        d.addLink(uriInfo.getBaseUriBuilder().path("deliveries").path(Long.toString(id)).path("status").build().toString(), "status");
        return Response.ok(d).build();
    }

    @PUT
    @Path("/{deliveryId}")
    public Response updateDelivery(@PathParam("deliveryId") long id, Delivery d) {
        d.setId(id);
        Delivery updated = deliveryService.updateDelivery(d);
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("/{deliveryId}")
    public Response deleteDelivery(@PathParam("deliveryId") long id) {
        deliveryService.removeDelivery(id);
        return Response.noContent().build();
    }

    @Path("/{deliveryId}/status")
    public StatusResource getStatusResource(@PathParam("deliveryId") long deliveryId) {
        return new StatusResource(deliveryId);
    }
}
