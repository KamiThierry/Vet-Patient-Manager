package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Appointment;

public class AppointmentDao {
    // Global variable declaration
    private String jdbcUrl = "jdbc:mysql://localhost:3306/vet_patient_manager";
    private String dbUsername = "root";
    private String dbPasswd = "Password123@";

    // Add Appointment
  public Integer scheduleAppointment(Appointment appointment) {
    try (Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd)) {
        // Check if the patient ID already exists
        if (searchAppointmentByPatientId(appointment.getPatientId()) != null) {
            JOptionPane.showMessageDialog(null, "Patient ID already exists. Please enter a unique ID.");
            return null; // Exit the method
        }
        
        String sql = "INSERT INTO appointment (appointment_date, appointment_time, patient_id, appointment_purpose) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setDate(1, appointment.getDate());
            pst.setString(2, appointment.getTime());
            pst.setInt(3, appointment.getPatientId());
            pst.setString(4, appointment.getPurpose());

            int rowAffected = pst.executeUpdate();
            return rowAffected;
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return null;
}


   // Show Appointment by ID
public Appointment searchAppointmentByPatientId(int patientId) {
    try (Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd)) {
        String sql = "SELECT * FROM appointment WHERE patient_id = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, patientId);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    Appointment appointment = new Appointment();
                    appointment.setAppointmentId(rs.getInt("appointment_id"));
                    appointment.setDate(rs.getDate("appointment_date"));
                    appointment.setTime(rs.getString("appointment_time"));
                    appointment.setPatientId(rs.getInt("patient_id"));
                    appointment.setPurpose(rs.getString("appointment_purpose"));
                    return appointment;
                } else {
                    System.out.println("Appointment not found for patient ID: " + patientId);
                    return null; // Return null if no appointment is found
                }
            }
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
        return null; // Return null in case of any SQL exception
    }
}



   // Update Appointment
public int updateAppointment(Appointment appointment) {
    try (Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd)) {
        String sql = "UPDATE appointment SET appointment_date = ?, appointment_time = ?, appointment_purpose = ? WHERE patient_id = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setDate(1, appointment.getDate());
            pst.setString(2, appointment.getTime());
            pst.setString(3, appointment.getPurpose());
            pst.setInt(4, appointment.getPatientId());
            return pst.executeUpdate();
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return 0; // Return 0 if the update fails
}



// delete Appointment
public int deleteAppointmentByPatientId(int patientId) {
    try (Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd)) {
        String sql = "DELETE FROM appointment WHERE patient_id = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, patientId);
            return pst.executeUpdate();
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return 0; // Return 0 if the deletion fails
}

  
    // Retrieve all Appointments
   public List<Appointment> getAllAppointments() {
    List<Appointment> appointmentList = new ArrayList<>();
    try (Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd)) {
        String sql = "SELECT appointment_id, appointment_date, appointment_time, patient_id, appointment_purpose FROM appointment";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Appointment appointment = new Appointment();
                    appointment.setAppointmentId(rs.getInt("appointment_id"));
                    appointment.setDate(rs.getDate("appointment_date"));
                    appointment.setTime(rs.getString("appointment_time"));
                    appointment.setPatientId(rs.getInt("patient_id"));
                    appointment.setPurpose(rs.getString("appointment_purpose"));
                    appointmentList.add(appointment);
                }
                return appointmentList;
            }
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return null;
   }

   public List<Appointment> getAppointmentsByPatientId(int patientId) {
    List<Appointment> appointments = new ArrayList<>();
    try {
        // Create connection
        Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
        // Prepare statement
        String sql = "SELECT * FROM appointment WHERE patient_id = ?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, patientId);

        ResultSet rs = pst.executeQuery();

        // Process result set
        while (rs.next()) {
            Appointment appointment = new Appointment();
            appointment.setAppointmentId(rs.getInt("appointmentId"));
            appointment.setDate(rs.getDate("date"));
            appointment.setTime(rs.getString("time"));
            appointment.setPatientId(rs.getInt("patientId"));
            appointment.setPurpose(rs.getString("purpose"));
            appointments.add(appointment);
        }
        // Close connection
        con.close();
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return appointments;
}
   // Method to reset auto-increment value after deleting all records
    public void resetAutoIncrement() {
        try (Connection con = DriverManager.getConnection(jdbcUrl, dbUsername, dbPasswd);
             Statement stmt = con.createStatement()) {
            // Reset auto-increment to 1
            String resetQuery = "ALTER TABLE appointment AUTO_INCREMENT = 1";
            stmt.executeUpdate(resetQuery);
            System.out.println("Auto-increment reset successfully.");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
 
    
}