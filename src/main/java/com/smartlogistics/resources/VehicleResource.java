package com.smartlogistics.resources;

import com.smartlogistics.model.Vehicle;
import com.smartlogistics.service.VehicleService;
import com.smartlogistics.resources.filters.VehicleFilterBean;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.net.URI;
import java.util.List;

@Path("/vehicles")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VehicleResource {
    private VehicleService vehicleService = new VehicleService();

    @GET
    public Response getVehicles(@BeanParam VehicleFilterBean filter, @Context UriInfo uriInfo) {
        List<Vehicle> result;
        if (filter.getType() != null) {
            result = vehicleService.getVehiclesByType(filter.getType());
        } else if (filter.getStart() != null && filter.getSize() != null) {
            result = vehicleService.getVehiclesPaginated(filter.getStart(), filter.getSize());
        } else {
            result = vehicleService.getAllVehicles();
        }
        // add HATEOAS links
        for (Vehicle v : result) {
            v.getLinks().clear();
            String self = uriInfo.getBaseUriBuilder().path("vehicles").path(Long.toString(v.getId())).build().toString();
            v.addLink(self, "self");
            String maint = uriInfo.getBaseUriBuilder().path("vehicles").path(Long.toString(v.getId())).path("maintenance").build().toString();
            v.addLink(maint, "maintenance");
        }
        return Response.ok(result).build();
    }

    @POST
    public Response addVehicle(Vehicle v, @Context UriInfo uriInfo) {
        Vehicle newV = vehicleService.addVehicle(v);
        URI uri = uriInfo.getAbsolutePathBuilder().path(Long.toString(newV.getId())).build();
        newV.getLinks().clear();
        newV.addLink(uri.toString(), "self");
        newV.addLink(uriInfo.getBaseUriBuilder().path("vehicles").path(Long.toString(newV.getId())).path("maintenance").build().toString(), "maintenance");
        return Response.created(uri).entity(newV).build();
    }

    @GET
    @Path("/{vehicleId}")
    public Response getVehicle(@PathParam("vehicleId") long id, @Context UriInfo uriInfo) {
        Vehicle v = vehicleService.getVehicle(id);
        if (v == null) {
            throw new com.smartlogistics.exception.DataNotFoundException("Vehicle " + id + " not found");
        }
        v.getLinks().clear();
        v.addLink(uriInfo.getBaseUriBuilder().path("vehicles").path(Long.toString(id)).build().toString(), "self");
        v.addLink(uriInfo.getBaseUriBuilder().path("vehicles").path(Long.toString(id)).path("maintenance").build().toString(), "maintenance");
        return Response.ok(v).build();
    }

    @PUT
    @Path("/{vehicleId}")
    public Response updateVehicle(@PathParam("vehicleId") long id, Vehicle v) {
        v.setId(id);
        Vehicle updated = vehicleService.updateVehicle(v);
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("/{vehicleId}")
    public Response deleteVehicle(@PathParam("vehicleId") long id) {
        vehicleService.removeVehicle(id);
        return Response.noContent().build();
    }

    // Sub-resource locator for nested maintenance
    @Path("/{vehicleId}/maintenance")
    public MaintenanceResource getMaintenanceResource(@PathParam("vehicleId") long vehicleId) {
        return new MaintenanceResource(vehicleId);
    }
}
