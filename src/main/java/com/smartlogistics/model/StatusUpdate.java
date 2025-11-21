package com.smartlogistics.model;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class StatusUpdate {
    private long id;
    private String timestamp;
    private String status;
    private String note;
    public StatusUpdate() {}
    // getters & setters...
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
