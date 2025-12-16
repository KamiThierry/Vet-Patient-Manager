package model;

import java.sql.Date;

public class MedicalRecord {
    private int id;
    private String diagnosis;
    private String treatment;
    private Date date;

    public MedicalRecord() {
        // Default constructor with no parameters
    }

    // Parameterized constructor
    public MedicalRecord(int id, String diagnosis, String treatment, Date date) {
        this.id = id;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.date = date;
    }

    // Getters and setters...
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getTreatment() {
        return treatment;
    }

    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    // Adjusted methods
    public void setAddId(int id) {
        this.id = id;
    }

    public void setAddDetails(String details) {
        // Implement this method to set additional details
        // Example: this.additionalDetails = details;
    }

    public void setVisible(boolean visible) {
        // Implement this method to set visibility
        // Example: this.visible = visible;
    }
}
