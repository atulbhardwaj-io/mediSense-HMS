package client;

import java.sql.*;

public class DoctorDB {
    private Connection connection;

    public DoctorDB() {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection("jdbc:sqlite:src/server/doctor.db");
            SchemaInitializer.enableForeignKeys(connection);
            SchemaInitializer.ensureDoctorSchema(connection);
            System.out.println("Connected to Doctor SQLite DB successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    // Get doctor details
    public ResultSet getDoctorDetails(String doctorId) {
        try {
            String query = "SELECT * FROM doctor_details WHERE doctor_id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, doctorId);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Get all doctors
    public ResultSet getAllDoctors() {
        try {
            String query = "SELECT * FROM doctor_details";
            PreparedStatement ps = connection.prepareStatement(query);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Get appointments for a doctor
    public ResultSet getDoctorAppointments(String doctorId) {
        try {
            String query = "SELECT a.*, p.full_name as patient_name FROM appointments a " +
                    "JOIN patient_reference p ON a.patient_id = p.patient_id " +
                    "WHERE a.doctor_id = ? ORDER BY a.appointment_date, a.appointment_time";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, doctorId);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Get medical records for a doctor
    public ResultSet getDoctorMedicalRecords(String doctorId) {
        try {
            String query = "SELECT m.*, p.full_name as patient_name FROM medical_records m " +
                    "JOIN patient_reference p ON m.patient_id = p.patient_id " +
                    "WHERE m.doctor_id = ? ORDER BY m.visit_date DESC";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, doctorId);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Add medical record
    public boolean addMedicalRecord(String patientId, String doctorId, String diagnosis,
            String symptoms, String treatment, String prescription,
            String notes, String bloodPressure, double temperature,
            double weight, double height) {
        try {
            String query = "INSERT INTO medical_records (patient_id, doctor_id, visit_date, " +
                    "diagnosis, symptoms, treatment, prescription, notes, blood_pressure, " +
                    "temperature, weight, height) VALUES (?, ?, date('now'), ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, patientId);
            ps.setString(2, doctorId);
            ps.setString(3, diagnosis);
            ps.setString(4, symptoms);
            ps.setString(5, treatment);
            ps.setString(6, prescription);
            ps.setString(7, notes);
            ps.setString(8, bloodPressure);
            ps.setDouble(9, temperature);
            ps.setDouble(10, weight);
            ps.setDouble(11, height);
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