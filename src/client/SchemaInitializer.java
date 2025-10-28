package client;

import java.sql.Connection;
import java.sql.Statement;

public class SchemaInitializer {
    // Enable foreign keys on SQLite
    public static void enableForeignKeys(Connection con) throws Exception {
        try (Statement st = con.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON");
        }
    }

    public static void ensureAdminSchema(Connection con) throws Exception {
        try (Statement st = con.createStatement()) {
            st.execute(
                    "CREATE TABLE IF NOT EXISTS login (id TEXT PRIMARY KEY, pass TEXT NOT NULL, user_type TEXT NOT NULL, created_at TEXT DEFAULT (datetime('now'))) ");
            st.execute(
                    "CREATE TABLE IF NOT EXISTS admin_details (admin_id TEXT PRIMARY KEY, full_name TEXT NOT NULL, email TEXT, phone TEXT, address TEXT, join_date TEXT, FOREIGN KEY(admin_id) REFERENCES login(id) ON DELETE CASCADE)");
            st.execute(
                    "CREATE TABLE IF NOT EXISTS system_stats (stat_id INTEGER PRIMARY KEY AUTOINCREMENT, total_doctors INTEGER DEFAULT 0, total_patients INTEGER DEFAULT 0, total_appointments INTEGER DEFAULT 0, active_appointments INTEGER DEFAULT 0, last_updated TEXT DEFAULT (datetime('now')))");
            st.execute(
                    "CREATE TABLE IF NOT EXISTS seed_metadata (seed_key TEXT PRIMARY KEY, applied_at TEXT DEFAULT (datetime('now')))");
            // seed system_stats row if empty
            st.execute(
                    "INSERT INTO system_stats(stat_id) SELECT 1 WHERE NOT EXISTS (SELECT 1 FROM system_stats WHERE stat_id=1)");
            // seed a default admin if none exists
            st.execute(
                    "INSERT INTO login(id, pass, user_type) SELECT 'admin', 'admin', 'Admin' WHERE NOT EXISTS (SELECT 1 FROM login WHERE id='admin')");
            st.execute(
                    "INSERT INTO admin_details(admin_id, full_name, join_date) SELECT 'admin', 'System Administrator', date('now') WHERE NOT EXISTS (SELECT 1 FROM admin_details WHERE admin_id='admin')");
        }
    }

    public static void ensureDoctorSchema(Connection con) throws Exception {
        try (Statement st = con.createStatement()) {
            st.execute(
                    "CREATE TABLE IF NOT EXISTS login (id TEXT PRIMARY KEY, pass TEXT NOT NULL, user_type TEXT NOT NULL, created_at TEXT DEFAULT (datetime('now'))) ");
            st.execute(
                    "CREATE TABLE IF NOT EXISTS doctor_details (doctor_id TEXT PRIMARY KEY, full_name TEXT NOT NULL, specialization TEXT, qualification TEXT, email TEXT, phone TEXT, experience_years INTEGER, consultation_fee REAL, address TEXT, join_date TEXT, availability TEXT, FOREIGN KEY(doctor_id) REFERENCES login(id) ON DELETE CASCADE)");
            st.execute(
                    "CREATE TABLE IF NOT EXISTS patient_reference (patient_id TEXT PRIMARY KEY, full_name TEXT NOT NULL, date_of_birth TEXT, age INTEGER, gender TEXT, blood_group TEXT, phone TEXT)");
            st.execute(
                    "CREATE TABLE IF NOT EXISTS appointments (appointment_id INTEGER PRIMARY KEY AUTOINCREMENT, patient_id TEXT, doctor_id TEXT, appointment_date TEXT, appointment_time TEXT, reason TEXT, status TEXT DEFAULT 'Scheduled', FOREIGN KEY(doctor_id) REFERENCES login(id) ON DELETE CASCADE)");
            st.execute(
                    "CREATE TABLE IF NOT EXISTS medical_records (record_id INTEGER PRIMARY KEY AUTOINCREMENT, patient_id TEXT, doctor_id TEXT, visit_date TEXT, diagnosis TEXT, symptoms TEXT, treatment TEXT, prescription TEXT, notes TEXT, blood_pressure TEXT, temperature REAL, weight REAL, height REAL)");
        }
    }

    public static void ensurePatientSchema(Connection con) throws Exception {
        try (Statement st = con.createStatement()) {
            st.execute(
                    "CREATE TABLE IF NOT EXISTS login (id TEXT PRIMARY KEY, pass TEXT NOT NULL, user_type TEXT NOT NULL, created_at TEXT DEFAULT (datetime('now'))) ");
            st.execute(
                    "CREATE TABLE IF NOT EXISTS patient_details (patient_id TEXT PRIMARY KEY, full_name TEXT NOT NULL, date_of_birth TEXT, age INTEGER, gender TEXT, blood_group TEXT, email TEXT, phone TEXT, address TEXT, emergency_contact TEXT, registration_date TEXT, FOREIGN KEY(patient_id) REFERENCES login(id) ON DELETE CASCADE)");
            st.execute(
                    "CREATE TABLE IF NOT EXISTS doctor_reference (doctor_id TEXT PRIMARY KEY, full_name TEXT NOT NULL, specialization TEXT, consultation_fee REAL, phone TEXT, availability TEXT)");
            st.execute(
                    "CREATE TABLE IF NOT EXISTS patient_appointments (appointment_id INTEGER PRIMARY KEY AUTOINCREMENT, patient_id TEXT, doctor_id TEXT, doctor_name TEXT, specialization TEXT, appointment_date TEXT, appointment_time TEXT, reason TEXT, status TEXT DEFAULT 'Scheduled', consultation_fee REAL)");
            st.execute(
                    "CREATE TABLE IF NOT EXISTS medical_records (record_id INTEGER PRIMARY KEY AUTOINCREMENT, patient_id TEXT, doctor_id TEXT, visit_date TEXT, diagnosis TEXT, symptoms TEXT, treatment TEXT, prescription TEXT, notes TEXT, blood_pressure TEXT, temperature REAL)");
        }
    }
}
