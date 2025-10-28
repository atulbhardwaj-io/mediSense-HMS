package client;

import java.sql.*;

public class PatientDB {
    private Connection connection;

    public PatientDB() {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection("jdbc:sqlite:src/server/patient.db");
            SchemaInitializer.enableForeignKeys(connection);
            SchemaInitializer.ensurePatientSchema(connection);
            System.out.println("Connected to Patient SQLite DB successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    // Get patient details
    public ResultSet getPatientDetails(String patientId) {
        try {
            String query = "SELECT * FROM patient_details WHERE patient_id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, patientId);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Get all patients
    public ResultSet getAllPatients() {
        try {
            String query = "SELECT * FROM patient_details";
            PreparedStatement ps = connection.prepareStatement(query);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Get patient appointments
    public ResultSet getPatientAppointments(String patientId) {
        try {
            String query = "SELECT * FROM patient_appointments WHERE patient_id = ? " +
                    "ORDER BY appointment_date DESC, appointment_time DESC";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, patientId);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Get patient medical history
    public ResultSet getPatientMedicalHistory(String patientId) {
        try {
            String query = "SELECT * FROM patient_medical_history WHERE patient_id = ? " +
                    "ORDER BY visit_date DESC";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, patientId);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Get patient lab tests
    public ResultSet getPatientLabTests(String patientId) {
        try {
            String query = "SELECT * FROM patient_lab_tests WHERE patient_id = ? " +
                    "ORDER BY test_date DESC";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, patientId);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Get available doctors
    public ResultSet getAvailableDoctors() {
        try {
            String query = "SELECT * FROM doctor_reference ORDER BY specialization, full_name";
            PreparedStatement ps = connection.prepareStatement(query);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Book appointment
    public boolean bookAppointment(String patientId, String doctorId, String doctorName,
            String specialization, String appointmentDate,
            String appointmentTime, String reason, double consultationFee) {
        try {
            String query = "INSERT INTO patient_appointments (patient_id, doctor_id, doctor_name, " +
                    "specialization, appointment_date, appointment_time, reason, consultation_fee) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, patientId);
            ps.setString(2, doctorId);
            ps.setString(3, doctorName);
            ps.setString(4, specialization);
            ps.setString(5, appointmentDate);
            ps.setString(6, appointmentTime);
            ps.setString(7, reason);
            ps.setDouble(8, consultationFee);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}