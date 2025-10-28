package client;

import java.sql.*;

public class AdminDB {
    private Connection connection;

    public AdminDB() {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection("jdbc:sqlite:src/server/admin.db");
            SchemaInitializer.enableForeignKeys(connection);
            SchemaInitializer.ensureAdminSchema(connection);
            System.out.println("Connected to Admin SQLite DB successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    // Get admin details
    public ResultSet getAdminDetails(String adminId) {
        try {
            String query = "SELECT * FROM admin_details WHERE admin_id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, adminId);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Get system statistics
    public ResultSet getSystemStats() {
        try {
            String query = "SELECT * FROM system_stats ORDER BY last_updated DESC LIMIT 1";
            PreparedStatement ps = connection.prepareStatement(query);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Update system statistics
    public boolean updateSystemStats(int totalDoctors, int totalPatients, int totalAppointments,
            int activeAppointments) {
        try {
            String query = "UPDATE system_stats SET total_doctors = ?, total_patients = ?, total_appointments = ?, active_appointments = ? WHERE stat_id = 1";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, totalDoctors);
            ps.setInt(2, totalPatients);
            ps.setInt(3, totalAppointments);
            ps.setInt(4, activeAppointments);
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