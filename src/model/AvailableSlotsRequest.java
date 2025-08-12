package model;

import java.util.List;

public class AvailableSlotsRequest {
    private String date;
    private List<Integer> services;
    private List<Integer> staff;

    public String getDate() {
        return date;
    }

    public List<Integer> getServices() {
        return services;
    }

    public List<Integer> getStaff() {
        return staff;
    }
    
    
}
