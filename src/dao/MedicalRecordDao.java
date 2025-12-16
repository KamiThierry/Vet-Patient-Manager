package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.MedicalRecord;

/**
 *
 * @author Thierry
 */
public class MedicalRecordDao {
    // Global variable declaration
    private String jdbcUrl = "jdbc:mysql://localhost:3306/vet_patient_manager";
    private String dbUsername = "root";
    private String dbPasswd = "Password123@";

 // Add Medical Record
public Integer addMedicalRecord(MedicalRecord record) {
   try {
        // Check if the patient ID already exists
        if (showMedicalRecordById(record. getId()) != null) {
            JOptionPane.showMessageDialog(null, "Patient ID already exists. Please enter a unique ID.");
            return null; // Exit the method
        }
        // Create connection
        Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
        // Prepare statement
        String sql = "INSERT INTO medical_records (Id, diagnosis, treatment, date) VALUES (?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, record.getId());
        pst.setString(2, record.getDiagnosis());
        pst.setString(3, record.getTreatment());
        pst.setDate(4, record.getDate());

        int rowAffected = pst.executeUpdate();
        // Close connection
        con.close();
        return rowAffected;
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return null;
}

    // Show Medical Record by ID
    public MedicalRecord showMedicalRecordById(int id) {
        try {
            // Create connection
            Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
            String sql = "SELECT * FROM medical_records WHERE Id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                MedicalRecord record = new MedicalRecord();
                record.setId(rs.getInt("Id"));
                record.setDiagnosis(rs.getString("diagnosis"));
                record.setTreatment(rs.getString("treatment"));
                record.setDate(rs.getDate("date"));

                con.close();
                return record;
            } else {
                System.out.println("Medical record not found with ID: " + id);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    // Update Medical Record
    public int updateMedicalRecord(MedicalRecord record) {
        int rowAffected = 0;
        try {
            // Create connection
            Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
            // Prepare SQL statement
            String sql = "UPDATE medical_records SET diagnosis=?, treatment=?, date=? WHERE Id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, record.getDiagnosis());
            pst.setString(2, record.getTreatment());
            pst.setDate(3, record.getDate());
            pst.setInt(4, record.getId());

            // Execute the update
            rowAffected = pst.executeUpdate();

            // Close connection
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return rowAffected;
    }

    // Delete Medical Record by ID
    public int deleteMedicalRecordById(int id) {
        int rowAffected = 0;
        try {
            // Create connection
            Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
            // Prepare SQL statement
            String sql = "DELETE FROM medical_records WHERE Id=?";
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
    
     public List<MedicalRecord> getAllMedicalRecords() {
        List<MedicalRecord> medicalRecords = new ArrayList<>();
        try {
            // Create connection
            Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
            // Create statement
            Statement stmt = con.createStatement();
            // Execute query
            String sql = "SELECT * FROM medical_records";
            ResultSet rs = stmt.executeQuery(sql);

            // Process result set
            while (rs.next()) {
                MedicalRecord record = new MedicalRecord();
                record.setId(rs.getInt("Id"));
                record.setDiagnosis(rs.getString("diagnosis"));
                record.setTreatment(rs.getString("treatment"));
                record.setDate(rs.getDate("date"));
                medicalRecords.add(record);
            }
            // Close connection
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return medicalRecords;
    }

//    private Object searchPatientById(int id) {
  //      throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    //}
    
}
