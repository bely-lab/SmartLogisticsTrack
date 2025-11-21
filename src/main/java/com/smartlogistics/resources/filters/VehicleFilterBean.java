package com.smartlogistics.resources.filters;

import jakarta.ws.rs.QueryParam;

public class VehicleFilterBean {
    @QueryParam("type") private String type;
    @QueryParam("start") private Integer start;
    @QueryParam("size") private Integer size;

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Integer getStart() { return start; }
    public void setStart(Integer start) { this.start = start; }
    public Integer getSize() { return size; }
    public void setSize(Integer size) { this.size = size; }
}
