package com.example.tripplanningapp;

public class Trip {
    private String id;
    private String destination;
    private String startDate;
    private String endDate;
    private String description;
    private boolean isPacked;
    private boolean hasBookedAccommodation; // hotel and reservation status
    private String priority;
    private double estimatedBudget;
    private String transportation;

    // Constructor
    public Trip(String id, String destination, String startDate, String endDate,
                String description, boolean isPacked,
                boolean hasBookedAccommodation, String priority,
                double estimatedBudget, String transportation) {
        this.id = id;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
        this.isPacked = isPacked;
        this.hasBookedAccommodation = hasBookedAccommodation;
        this.priority = priority;
        this.estimatedBudget = estimatedBudget;
        this.transportation = transportation;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isPacked() {
        return isPacked;
    }

    public void setPacked(boolean packed) {
        isPacked = packed;
    }

    public boolean isHasBookedAccommodation() {
        return hasBookedAccommodation;
    }

    public void setHasBookedAccommodation(boolean hasBookedAccommodation) {
        this.hasBookedAccommodation = hasBookedAccommodation;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public double getEstimatedBudget() {
        return estimatedBudget;
    }

    public void setEstimatedBudget(double estimatedBudget) {
        this.estimatedBudget = estimatedBudget;
    }

    public String getTransportation() {
        return transportation;
    }

    public void setTransportation(String transportation) {
        this.transportation = transportation;
    }
}
