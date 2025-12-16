package model;

public class Patient {
    private int patientId;
    private String patientName;
    private String patientBreed;
    private int patientAge; 
    private String patientOwner; 

    public Patient() {
        // Default constructor with no parameters
    }

    // Parameterized constructor
    public Patient(int id, String name, String breed, int age, String owner) {
        this.patientId = id;
        this.patientName = name;
        this.patientBreed = breed;
        this.patientAge = age;
        this.patientOwner = owner;
    }

    // Getters and setters...
    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientBreed() {
        return patientBreed;
    }

    public void setPatientBreed(String patientBreed) {
        this.patientBreed = patientBreed;
    }

    public int getPatientAge() {
        return patientAge;
    }

    public void setPatientAge(int patientAge) {
        this.patientAge = patientAge;
    }

    public String getPatientOwner() {
        return patientOwner;
    }

    public void setPatientOwner(String patientOwner) {
        this.patientOwner = patientOwner;
    }

    public void setId(int id) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void setDiagnosis(String text) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
