package model;

import java.sql.Date;

public class Appointment {
    private int appointmentId;
    private Date date;
    private String time;
    private int patientId;
    private String purpose;

    public Appointment() {
        // Default constructor with no parameters
    }

    // Parameterized constructor
    public Appointment(int appointmentId, Date date, String time, int patientId, String purpose) {
        this.appointmentId = appointmentId;
        this.date = date;
        this.time = time;
        this.patientId = patientId;
        this.purpose = purpose;
    }

    // Getters and setters...
    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    // Adjusted methods
    public void setAddId(int appointmentId) {
        this.appointmentId = appointmentId;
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
