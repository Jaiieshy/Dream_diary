package com.dreamportal.models;

public class DreamEntry {
    private String name;
    private String daysAgo;
    private String type;
    
    public DreamEntry(String name, String daysAgo, String type) {
        this.name = name;
        this.daysAgo = daysAgo;
        this.type = type;
    }
    
    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDaysAgo() { return daysAgo; }
    public void setDaysAgo(String daysAgo) { this.daysAgo = daysAgo; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    @Override
    public String toString() {
        return String.format("DreamEntry{name='%s', daysAgo='%s', type='%s'}", name, daysAgo, type);
    }
}