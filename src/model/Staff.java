package model;

import java.util.List;

public class Staff {
    private int staff_id;
    private List<String> specialization;
    private String specializationDisplay;
    private boolean specialized;
    
    private String sname;
    

    // Getters and setters
    public int getStaff_id() {
        return staff_id;
    }
    public void setStaff_id(int staff_id) {
        this.staff_id = staff_id;
    }
    
    public String getSname() {
        return sname;
    }
    public void setSname(String sname) {
        this.sname = sname;
    }
    
    public List<String> getSpecialization() {
        return specialization;
    }

    public void setSpecialization(List<String> specialization) {
        this.specialization = specialization;
        this.specializationDisplay = String.join(", ", specialization);
    }

    public String getSpecializationDisplay() {
        return specializationDisplay;
    }
    
    public int getId() {
        return staff_id;
    }

    public void setId(int id) {
        this.staff_id = id;
    }
    public boolean isSpecialized() {
        return specialized;
    }

    public void setSpecialized(boolean specialized) {
        this.specialized = specialized;
    }

    
}
