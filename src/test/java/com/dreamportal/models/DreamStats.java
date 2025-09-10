package com.dreamportal.models;

public class DreamStats {
    private int goodDreams;
    private int badDreams;
    private int totalDreams;
    private int recurringDreams;
    
    // Constructors
    public DreamStats() {}
    
    public DreamStats(int goodDreams, int badDreams, int totalDreams, int recurringDreams) {
        this.goodDreams = goodDreams;
        this.badDreams = badDreams;
        this.totalDreams = totalDreams;
        this.recurringDreams = recurringDreams;
    }
    
    // Getters and Setters
    public int getGoodDreams() { return goodDreams; }
    public void setGoodDreams(int goodDreams) { this.goodDreams = goodDreams; }
    
    public int getBadDreams() { return badDreams; }
    public void setBadDreams(int badDreams) { this.badDreams = badDreams; }
    
    public int getTotalDreams() { return totalDreams; }
    public void setTotalDreams(int totalDreams) { this.totalDreams = totalDreams; }
    
    public int getRecurringDreams() { return recurringDreams; }
    public void setRecurringDreams(int recurringDreams) { this.recurringDreams = recurringDreams; }
    
    @Override
    public String toString() {
        return String.format("DreamStats{good=%d, bad=%d, total=%d, recurring=%d}", 
                           goodDreams, badDreams, totalDreams, recurringDreams);
    }
}