package com.smartlogistics.resources;

import com.smartlogistics.model.MaintenanceRecord;
import com.smartlogistics.service.VehicleService;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.net.URI;
import java.util.List;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MaintenanceResource {
    private long vehicleId;
    private VehicleService vehicleService = new VehicleService();

    public MaintenanceResource(long vehicleId) { this.vehicleId = vehicleId; }

    @GET
    public Response getMaintenance(@Context UriInfo uriInfo) {
        List<MaintenanceRecord> list = vehicleService.getMaintenanceForVehicle(vehicleId);
        return Response.ok(list).build();
    }

    @POST
    public Response addMaintenance(MaintenanceRecord mr, @Context UriInfo uriInfo) {
        MaintenanceRecord created = vehicleService.addMaintenance(vehicleId, mr);
        URI uri = uriInfo.getBaseUriBuilder().path("vehicles").path(Long.toString(vehicleId)).path("maintenance").path(Long.toString(created.getId())).build();
        return Response.created(uri).entity(created).build();
    }
}
