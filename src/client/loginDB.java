package client;

import java.sql.*;

public class loginDB {

    private Connection connection;
    private String currentDatabase;

    public loginDB() {
        // Default constructor - will connect based on user role
    }

    // Connect to specific database based on user role
    public boolean connectToDatabase(String role) {
        try {
            Class.forName("org.sqlite.JDBC");

            String dbPath;
            switch (role) {
                case "Admin":
                    dbPath = "jdbc:sqlite:src/server/admin.db";
                    break;
                case "Doctor":
                    dbPath = "jdbc:sqlite:src/server/doctor.db";
                    break;
                case "Patient":
                    dbPath = "jdbc:sqlite:src/server/patient.db";
                    break;
                default:
                    throw new IllegalArgumentException("Invalid role: " + role);
            }

            connection = DriverManager.getConnection(dbPath);

            // Ensure schema is present and foreign keys are enabled
            SchemaInitializer.enableForeignKeys(connection);
            if ("Admin".equals(role)) {
                SchemaInitializer.ensureAdminSchema(connection);
            } else if ("Doctor".equals(role)) {
                SchemaInitializer.ensureDoctorSchema(connection);
            } else if ("Patient".equals(role)) {
                SchemaInitializer.ensurePatientSchema(connection);
            }

            currentDatabase = dbPath;
            System.out.println("Connected to " + role + " SQLite DB successfully!");
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public String getCurrentDatabase() {
        return currentDatabase;
    }

    // ✅ Authenticate user and return role if valid
    public String authenticateUser(String id, String password, String role) {
        String userRole = null;
        try {
            // First connect to the appropriate database
            if (!connectToDatabase(role)) {
                return null;
            }

            String query = "SELECT user_type FROM login WHERE id = ? AND pass = ? AND user_type = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, id);
            ps.setString(2, password);
            ps.setString(3, role);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                userRole = rs.getString("user_type"); // Admin / Doctor / Patient
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userRole;
    }

    // Close connection
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}