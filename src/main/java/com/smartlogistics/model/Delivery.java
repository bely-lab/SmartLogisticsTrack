package com.smartlogistics.model;

import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement
public class Delivery {
    private long id;
    private String pickupAddress;
    private String dropoffAddress;
    private Long assignedVehicleId; // nullable
    private String driverId;
    private String scheduledTime;
    private String status; // pending, in-progress, completed
    private List<Link> links = new ArrayList<>();

    public Delivery() {}
    // getters & setters
    public void addLink(String href, String rel) { links.add(new Link(href, rel)); }
    // other getters/setters...
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getPickupAddress() { return pickupAddress; }
    public void setPickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; }
    public String getDropoffAddress() { return dropoffAddress; }
    public void setDropoffAddress(String dropoffAddress) { this.dropoffAddress = dropoffAddress; }
    public Long getAssignedVehicleId() { return assignedVehicleId; }
    public void setAssignedVehicleId(Long assignedVehicleId) { this.assignedVehicleId = assignedVehicleId; }
    public String getDriverId() { return driverId; }
    public void setDriverId(String driverId) { this.driverId = driverId; }
    public String getScheduledTime() { return scheduledTime; }
    public void setScheduledTime(String scheduledTime) { this.scheduledTime = scheduledTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<Link> getLinks() { return links; }
    public void setLinks(List<Link> links) { this.links = links; }
}
