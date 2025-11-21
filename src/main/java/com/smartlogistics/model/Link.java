package com.smartlogistics.model;

public class Link {
    private String rel;
    private String href;
    public Link() {}
    public Link(String href, String rel) { this.href = href; this.rel = rel; }
    public String getRel() { return rel; }
    public void setRel(String rel) { this.rel = rel; }
    public String getHref() { return href; }
    public void setHref(String href) { this.href = href; }
}
