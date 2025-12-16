package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Patient;

/**
 * DAO class for handling operations related to patients.
 */
public class PatientDao {
    // Global variable declaration
    private String jdbcUrl = "jdbc:mysql://localhost:3306/vet_patient_manager";
    private String dbUsername = "root";
    private String dbPasswd = "Password123@";

    // Add Patient
    public Integer addPatient(Patient patient) {
    try {
        // Check if the patient ID already exists
        if (searchPatientById(patient.getPatientId()) != null) {
            JOptionPane.showMessageDialog(null, "Patient ID already exists. Please enter a unique ID.");
            return null; // Exit the method
        }
        
        // Create connection
        Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
        // Prepare statement
        String sql = "INSERT INTO animal_patient (Id, name, breed, age, owner) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, patient.getPatientId());
        pst.setString(2, patient.getPatientName());
        pst.setString(3, patient.getPatientBreed());
        pst.setInt(4, patient.getPatientAge());
        pst.setString(5, patient.getPatientOwner());

        // Execute the insert
        int rowAffected = pst.executeUpdate();

        // Close connection
        con.close();
        return rowAffected;
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return null;
}


    // Search Patient by ID
    public Patient searchPatientById(int id) {
        try {
            Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
            String sql = "SELECT * FROM animal_patient WHERE Id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                Patient patient = new Patient();
                patient.setPatientId(rs.getInt("Id"));
                patient.setPatientName(rs.getString("name"));
                patient.setPatientBreed(rs.getString("breed"));
                patient.setPatientAge(rs.getInt("age"));
                patient.setPatientOwner(rs.getString("owner"));

                con.close();
                return patient;
            } else {
                System.out.println("Patient not found with ID: " + id);
            }
        } catch(Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    // Update Patient
    public int updatePatient(Patient patient) {
        int rowAffected = 0;
        try {
            // Create connection
            Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
            // Prepare SQL statement
            String sql = "UPDATE animal_patient SET name=?, breed=?, age=?, owner=? WHERE Id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, patient.getPatientName());
            pst.setString(2, patient.getPatientBreed());
            pst.setInt(3, patient.getPatientAge());
            pst.setString(4, patient.getPatientOwner());
            pst.setInt(5, patient.getPatientId());

            // Execute the update
            rowAffected = pst.executeUpdate();

            // Close connection
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return rowAffected;
    }

    // Delete Patient by ID
    public int deletePatientById(int id) {
        int rowAffected = 0;
        try {
            // Create connection
            Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
            // Prepare SQL statement
            String sql = "DELETE FROM animal_patient WHERE Id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            // Execute the delete
            rowAffected = pst.executeUpdate();

            // Close connection
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return rowAffected;
    }

   public List<Patient> retrieveAllPatients() {
    try {
        // Create connection
        Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
        // Prepare SQL statement
        String sql = "SELECT * FROM animal_patient";
        PreparedStatement pst = con.prepareStatement(sql);

        // Execute query
        ResultSet rs = pst.executeQuery();
        List<Patient> patients = new ArrayList<>();

        // Process result set
        while (rs.next()) {
            Patient patient = new Patient();
            patient.setPatientId(rs.getInt("Id"));
            patient.setPatientName(rs.getString("name"));
            patient.setPatientBreed(rs.getString("breed"));
            patient.setPatientAge(rs.getInt("age"));
            patient.setPatientOwner(rs.getString("owner"));
            patients.add(patient);
        }

        // Close connection
        con.close();
        return patients;
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return null;
}

}
    
