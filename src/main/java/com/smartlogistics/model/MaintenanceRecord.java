package com.smartlogistics.model;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class MaintenanceRecord {
    private long id;
    private String date; 
    private String type; // e.g. brake-check
    private String description;
    public MaintenanceRecord() {}
    // getters & setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
