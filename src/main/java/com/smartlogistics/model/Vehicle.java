package com.smartlogistics.model;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement
public class Vehicle {
    private long id;
    private String plate;
    private String type; // e.g. truck, van
    private String status; // active, idle, moving, stopped
    private Double latitude;
    private Double longitude;
    private List<Link> links = new ArrayList<>();

    public Vehicle() {}
    public Vehicle(long id, String plate, String type, String status, Double lat, Double lon) {
        this.id = id; this.plate = plate; this.type = type; this.status = status; this.latitude = lat; this.longitude = lon;
    }
    // getters/setters...
    public void addLink(String href, String rel) { links.add(new Link(href, rel)); }

    // getters & setters for all fields (omitted here for brevity)
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public List<Link> getLinks() { return links; }
    public void setLinks(List<Link> links) { this.links = links; }
}
