package client;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

public class DataSeeder {
    public static void seedAll() {
        try {
            // Ensure schemas
            AdminDB adminDB = new AdminDB();
            DoctorDB doctorDB = new DoctorDB();
            PatientDB patientDB = new PatientDB();

            try {
                if (shouldApplySeed(adminDB.getConnection())) {
                    seedDoctorsAndAppointments(doctorDB.getConnection());
                    seedPatientsAndRecords(patientDB.getConnection());
                    seedCrossReferences(doctorDB.getConnection(), patientDB.getConnection());
                    updateSystemStats(adminDB.getConnection(), doctorDB.getConnection(), patientDB.getConnection());
                    markSeedApplied(adminDB.getConnection());
                }
            } finally {
                adminDB.closeConnection();
                doctorDB.closeConnection();
                patientDB.closeConnection();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean shouldApplySeed(Connection adminCon) {
        // Use a single key to track sample seed application
        final String key = "sample_seed_v1";
        try (PreparedStatement ps = adminCon.prepareStatement("SELECT 1 FROM seed_metadata WHERE seed_key=?")) {
            ps.setString(1, key);
            try (ResultSet rs = ps.executeQuery()) {
                return !rs.next();
            }
        } catch (Exception e) {
            e.printStackTrace();
            // If seed table missing or error, default to apply seed (first run)
            return true;
        }
    }

    private static void markSeedApplied(Connection adminCon) {
        final String key = "sample_seed_v1";
        try (PreparedStatement ps = adminCon
                .prepareStatement(
                        "INSERT OR IGNORE INTO seed_metadata(seed_key, applied_at) VALUES(?, datetime('now'))")) {
            ps.setString(1, key);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void seedDoctorsAndAppointments(Connection doctorCon) throws Exception {
        // Doctors (login + details)
        insertIfNotExists(doctorCon, "SELECT 1 FROM login WHERE id=?",
                "INSERT OR IGNORE INTO login(id, pass, user_type) VALUES(?,?,?)",
                new Object[] { "DR1001" }, new Object[] { "DR1001", "DOC@1234", "Doctor" });
        insertIfNotExists(doctorCon, "SELECT 1 FROM login WHERE id=?",
                "INSERT OR IGNORE INTO login(id, pass, user_type) VALUES(?,?,?)",
                new Object[] { "DR1002" }, new Object[] { "DR1002", "DOC@1234", "Doctor" });
        insertIfNotExists(doctorCon, "SELECT 1 FROM login WHERE id=?",
                "INSERT OR IGNORE INTO login(id, pass, user_type) VALUES(?,?,?)",
                new Object[] { "DR1003" }, new Object[] { "DR1003", "DOC@1234", "Doctor" });
        insertIfNotExists(doctorCon, "SELECT 1 FROM login WHERE id=?",
                "INSERT OR IGNORE INTO login(id, pass, user_type) VALUES(?,?,?)",
                new Object[] { "DR1004" }, new Object[] { "DR1004", "DOC@1234", "Doctor" });
        insertIfNotExists(doctorCon, "SELECT 1 FROM login WHERE id=?",
                "INSERT OR IGNORE INTO login(id, pass, user_type) VALUES(?,?,?)",
                new Object[] { "DR1005" }, new Object[] { "DR1005", "DOC@1234", "Doctor" });

        insertIfNotExists(doctorCon, "SELECT 1 FROM doctor_details WHERE doctor_id=?",
                "INSERT OR IGNORE INTO doctor_details(doctor_id, full_name, specialization, email, phone, join_date) VALUES(?,?,?,?,?, date('now'))",
                new Object[] { "DR1001" },
                new Object[] { "DR1001", "Dr. Alice Gupta", "Cardiology", "alice@hospital.com", "9991112222" });
        insertIfNotExists(doctorCon, "SELECT 1 FROM doctor_details WHERE doctor_id=?",
                "INSERT OR IGNORE INTO doctor_details(doctor_id, full_name, specialization, email, phone, join_date) VALUES(?,?,?,?,?, date('now'))",
                new Object[] { "DR1002" },
                new Object[] { "DR1002", "Dr. Rahul Verma", "Dermatology", "rahul@hospital.com", "9993334444" });
        insertIfNotExists(doctorCon, "SELECT 1 FROM doctor_details WHERE doctor_id=?",
                "INSERT OR IGNORE INTO doctor_details(doctor_id, full_name, specialization, email, phone, join_date) VALUES(?,?,?,?,?, date('now'))",
                new Object[] { "DR1003" },
                new Object[] { "DR1003", "Dr. Meera Nair", "Pediatrics", "meera@hospital.com", "9876543210" });
        insertIfNotExists(doctorCon, "SELECT 1 FROM doctor_details WHERE doctor_id=?",
                "INSERT OR IGNORE INTO doctor_details(doctor_id, full_name, specialization, email, phone, join_date) VALUES(?,?,?,?,?, date('now'))",
                new Object[] { "DR1004" },
                new Object[] { "DR1004", "Dr. Arjun Reddy", "Orthopedics", "arjun@hospital.com", "9812345678" });
        insertIfNotExists(doctorCon, "SELECT 1 FROM doctor_details WHERE doctor_id=?",
                "INSERT OR IGNORE INTO doctor_details(doctor_id, full_name, specialization, email, phone, join_date) VALUES(?,?,?,?,?, date('now'))",
                new Object[] { "DR1005" },
                new Object[] { "DR1005", "Dr. Priya Kulkarni", "Gynecology", "priya@hospital.com", "9822334455" });

        // Patient references in doctor DB (names only)
        insertIfNotExists(doctorCon, "SELECT 1 FROM patient_reference WHERE patient_id=?",
                "INSERT OR IGNORE INTO patient_reference(patient_id, full_name, age, gender, blood_group, phone) VALUES(?,?,?,?,?,?)",
                new Object[] { "PT2001" }, new Object[] { "PT2001", "Sana Iyer", 28, "Female", "O+", "8885551212" });
        insertIfNotExists(doctorCon, "SELECT 1 FROM patient_reference WHERE patient_id=?",
                "INSERT OR IGNORE INTO patient_reference(patient_id, full_name, age, gender, blood_group, phone) VALUES(?,?,?,?,?,?)",
                new Object[] { "PT2002" }, new Object[] { "PT2002", "Karan Mehta", 34, "Male", "A-", "8887776666" });
        insertIfNotExists(doctorCon, "SELECT 1 FROM patient_reference WHERE patient_id=?",
                "INSERT OR IGNORE INTO patient_reference(patient_id, full_name, age, gender, blood_group, phone) VALUES(?,?,?,?,?,?)",
                new Object[] { "PT2003" },
                new Object[] { "PT2003", "Ritika Sharma", 26, "Female", "B+", "8882223344" });
        insertIfNotExists(doctorCon, "SELECT 1 FROM patient_reference WHERE patient_id=?",
                "INSERT OR IGNORE INTO patient_reference(patient_id, full_name, age, gender, blood_group, phone) VALUES(?,?,?,?,?,?)",
                new Object[] { "PT2004" }, new Object[] { "PT2004", "Vivek Saini", 45, "Male", "AB+", "7771112222" });
        insertIfNotExists(doctorCon, "SELECT 1 FROM patient_reference WHERE patient_id=?",
                "INSERT OR IGNORE INTO patient_reference(patient_id, full_name, age, gender, blood_group, phone) VALUES(?,?,?,?,?,?)",
                new Object[] { "PT2005" }, new Object[] { "PT2005", "Ananya Rao", 31, "Female", "O-", "7773335555" });

        // Appointments in doctor DB
        LocalDate today = LocalDate.now();
        insertIfNotExists(doctorCon,
                "SELECT 1 FROM appointments WHERE doctor_id=? AND patient_id=? AND appointment_date=? AND appointment_time=?",
                "INSERT INTO appointments(patient_id, doctor_id, appointment_date, appointment_time, reason, status) VALUES(?,?,?,?,?,?)",
                new Object[] { "DR1001", "PT2001", today.toString(), "10:00" },
                new Object[] { "PT2001", "DR1001", today.toString(), "10:00", "General Checkup", "Scheduled" });
        insertIfNotExists(doctorCon,
                "SELECT 1 FROM appointments WHERE doctor_id=? AND patient_id=? AND appointment_date=? AND appointment_time=?",
                "INSERT INTO appointments(patient_id, doctor_id, appointment_date, appointment_time, reason, status) VALUES(?,?,?,?,?,?)",
                new Object[] { "DR1002", "PT2002", today.plusDays(1).toString(), "11:00" },
                new Object[] { "PT2002", "DR1002", today.plusDays(1).toString(), "11:00", "Skin Rash", "Scheduled" });
        insertIfNotExists(doctorCon,
                "SELECT 1 FROM appointments WHERE doctor_id=? AND patient_id=? AND appointment_date=? AND appointment_time=?",
                "INSERT INTO appointments(patient_id, doctor_id, appointment_date, appointment_time, reason, status) VALUES(?,?,?,?,?,?)",
                new Object[] { "DR1003", "PT2003", today.plusDays(2).toString(), "09:30" },
                new Object[] { "PT2003", "DR1003", today.plusDays(2).toString(), "09:30", "Child fever", "Scheduled" });
        insertIfNotExists(doctorCon,
                "SELECT 1 FROM appointments WHERE doctor_id=? AND patient_id=? AND appointment_date=? AND appointment_time=?",
                "INSERT INTO appointments(patient_id, doctor_id, appointment_date, appointment_time, reason, status) VALUES(?,?,?,?,?,?)",
                new Object[] { "DR1004", "PT2004", today.plusDays(3).toString(), "12:00" },
                new Object[] { "PT2004", "DR1004", today.plusDays(3).toString(), "12:00", "Back pain", "Scheduled" });
        insertIfNotExists(doctorCon,
                "SELECT 1 FROM appointments WHERE doctor_id=? AND patient_id=? AND appointment_date=? AND appointment_time=?",
                "INSERT INTO appointments(patient_id, doctor_id, appointment_date, appointment_time, reason, status) VALUES(?,?,?,?,?,?)",
                new Object[] { "DR1005", "PT2005", today.plusDays(4).toString(), "14:15" },
                new Object[] { "PT2005", "DR1005", today.plusDays(4).toString(), "14:15", "Prenatal consult",
                        "Scheduled" });
    }

    private static void seedPatientsAndRecords(Connection patientCon) throws Exception {
        // Patients (login + details)
        insertIfNotExists(patientCon, "SELECT 1 FROM login WHERE id=?",
                "INSERT OR IGNORE INTO login(id, pass, user_type) VALUES(?,?,?)",
                new Object[] { "PT2001" }, new Object[] { "PT2001", "PAT@1234", "Patient" });
        insertIfNotExists(patientCon, "SELECT 1 FROM login WHERE id=?",
                "INSERT OR IGNORE INTO login(id, pass, user_type) VALUES(?,?,?)",
                new Object[] { "PT2002" }, new Object[] { "PT2002", "PAT@1234", "Patient" });
        insertIfNotExists(patientCon, "SELECT 1 FROM login WHERE id=?",
                "INSERT OR IGNORE INTO login(id, pass, user_type) VALUES(?,?,?)",
                new Object[] { "PT2003" }, new Object[] { "PT2003", "PAT@1234", "Patient" });
        insertIfNotExists(patientCon, "SELECT 1 FROM login WHERE id=?",
                "INSERT OR IGNORE INTO login(id, pass, user_type) VALUES(?,?,?)",
                new Object[] { "PT2004" }, new Object[] { "PT2004", "PAT@1234", "Patient" });
        insertIfNotExists(patientCon, "SELECT 1 FROM login WHERE id=?",
                "INSERT OR IGNORE INTO login(id, pass, user_type) VALUES(?,?,?)",
                new Object[] { "PT2005" }, new Object[] { "PT2005", "PAT@1234", "Patient" });

        insertIfNotExists(patientCon, "SELECT 1 FROM patient_details WHERE patient_id=?",
                "INSERT OR IGNORE INTO patient_details(patient_id, full_name, age, gender, blood_group, email, phone, registration_date) VALUES(?,?,?,?,?,?,?, date('now'))",
                new Object[] { "PT2001" },
                new Object[] { "PT2001", "Sana Iyer", 28, "Female", "O+", "sana@example.com", "8885551212" });
        insertIfNotExists(patientCon, "SELECT 1 FROM patient_details WHERE patient_id=?",
                "INSERT OR IGNORE INTO patient_details(patient_id, full_name, age, gender, blood_group, email, phone, registration_date) VALUES(?,?,?,?,?,?,?, date('now'))",
                new Object[] { "PT2002" },
                new Object[] { "PT2002", "Karan Mehta", 34, "Male", "A-", "karan@example.com", "8887776666" });
        insertIfNotExists(patientCon, "SELECT 1 FROM patient_details WHERE patient_id=?",
                "INSERT OR IGNORE INTO patient_details(patient_id, full_name, age, gender, blood_group, email, phone, registration_date) VALUES(?,?,?,?,?,?,?, date('now'))",
                new Object[] { "PT2003" },
                new Object[] { "PT2003", "Ritika Sharma", 26, "Female", "B+", "ritika@example.com", "8882223344" });
        insertIfNotExists(patientCon, "SELECT 1 FROM patient_details WHERE patient_id=?",
                "INSERT OR IGNORE INTO patient_details(patient_id, full_name, age, gender, blood_group, email, phone, registration_date) VALUES(?,?,?,?,?,?,?, date('now'))",
                new Object[] { "PT2004" },
                new Object[] { "PT2004", "Vivek Saini", 45, "Male", "AB+", "vivek@example.com", "7771112222" });
        insertIfNotExists(patientCon, "SELECT 1 FROM patient_details WHERE patient_id=?",
                "INSERT OR IGNORE INTO patient_details(patient_id, full_name, age, gender, blood_group, email, phone, registration_date) VALUES(?,?,?,?,?,?,?, date('now'))",
                new Object[] { "PT2005" },
                new Object[] { "PT2005", "Ananya Rao", 31, "Female", "O-", "ananya@example.com", "7773335555" });

        // Doctor references in patient DB
        insertIfNotExists(patientCon, "SELECT 1 FROM doctor_reference WHERE doctor_id=?",
                "INSERT OR IGNORE INTO doctor_reference(doctor_id, full_name, specialization, consultation_fee, phone, availability) VALUES(?,?,?,?,?,?)",
                new Object[] { "DR1001" },
                new Object[] { "DR1001", "Dr. Alice Gupta", "Cardiology", 800.0, "9991112222", "Mon-Fri" });
        insertIfNotExists(patientCon, "SELECT 1 FROM doctor_reference WHERE doctor_id=?",
                "INSERT OR IGNORE INTO doctor_reference(doctor_id, full_name, specialization, consultation_fee, phone, availability) VALUES(?,?,?,?,?,?)",
                new Object[] { "DR1002" },
                new Object[] { "DR1002", "Dr. Rahul Verma", "Dermatology", 600.0, "9993334444", "Tue-Sat" });
        insertIfNotExists(patientCon, "SELECT 1 FROM doctor_reference WHERE doctor_id=?",
                "INSERT OR IGNORE INTO doctor_reference(doctor_id, full_name, specialization, consultation_fee, phone, availability) VALUES(?,?,?,?,?,?)",
                new Object[] { "DR1003" },
                new Object[] { "DR1003", "Dr. Meera Nair", "Pediatrics", 700.0, "9876543210", "Mon-Sat" });
        insertIfNotExists(patientCon, "SELECT 1 FROM doctor_reference WHERE doctor_id=?",
                "INSERT OR IGNORE INTO doctor_reference(doctor_id, full_name, specialization, consultation_fee, phone, availability) VALUES(?,?,?,?,?,?)",
                new Object[] { "DR1004" },
                new Object[] { "DR1004", "Dr. Arjun Reddy", "Orthopedics", 750.0, "9812345678", "Mon-Fri" });
        insertIfNotExists(patientCon, "SELECT 1 FROM doctor_reference WHERE doctor_id=?",
                "INSERT OR IGNORE INTO doctor_reference(doctor_id, full_name, specialization, consultation_fee, phone, availability) VALUES(?,?,?,?,?,?)",
                new Object[] { "DR1005" },
                new Object[] { "DR1005", "Dr. Priya Kulkarni", "Gynecology", 900.0, "9822334455", "Tue-Sat" });

        // Medical records for patients in patient DB
        LocalDate today = LocalDate.now();
        insertIfNotExists(patientCon,
                "SELECT 1 FROM medical_records WHERE patient_id=? AND doctor_id=? AND visit_date=?",
                "INSERT INTO medical_records(patient_id, doctor_id, visit_date, diagnosis, symptoms, treatment, prescription, notes, blood_pressure, temperature) VALUES(?,?,?,?,?,?,?,?,?,?)",
                new Object[] { "PT2001", "DR1001", today.minusDays(5).toString() },
                new Object[] { "PT2001", "DR1001", today.minusDays(5).toString(), "Hypertension", "Headache",
                        "Lifestyle changes", "Amlodipine 5mg", "Monitor BP", "130/85", 98.6 });
        insertIfNotExists(patientCon,
                "SELECT 1 FROM medical_records WHERE patient_id=? AND doctor_id=? AND visit_date=?",
                "INSERT INTO medical_records(patient_id, doctor_id, visit_date, diagnosis, symptoms, treatment, prescription, notes, blood_pressure, temperature) VALUES(?,?,?,?,?,?,?,?,?,?)",
                new Object[] { "PT2002", "DR1002", today.minusDays(12).toString() },
                new Object[] { "PT2002", "DR1002", today.minusDays(12).toString(), "Dermatitis", "Itchy rash",
                        "Topical steroid", "Hydrocortisone", "Follow up in 2 weeks", "--", 98.4 });
        insertIfNotExists(patientCon,
                "SELECT 1 FROM medical_records WHERE patient_id=? AND doctor_id=? AND visit_date=?",
                "INSERT INTO medical_records(patient_id, doctor_id, visit_date, diagnosis, symptoms, treatment, prescription, notes, blood_pressure, temperature) VALUES(?,?,?,?,?,?,?,?,?,?)",
                new Object[] { "PT2003", "DR1003", today.minusDays(3).toString() },
                new Object[] { "PT2003", "DR1003", today.minusDays(3).toString(), "Viral fever", "Fever, fatigue",
                        "Paracetamol, fluids", "Paracetamol 500mg", "Rest advised", "--", 100.2 });
    }

    private static void seedCrossReferences(Connection doctorCon, Connection patientCon) throws Exception {
        // Ensure cross references are present (simple idempotent copies already handled
        // by inserts above)
        // Nothing additional needed beyond the above explicit
        // doctor_reference/patient_reference entries.
    }

    private static void updateSystemStats(Connection adminCon, Connection doctorCon, Connection patientCon)
            throws Exception {
        int totalDoctors = 0;
        int totalPatients = 0;
        int totalAppointments = 0;
        int activeAppointments = 0;

        // Count doctors
        try (PreparedStatement ps = doctorCon.prepareStatement("SELECT COUNT(*) FROM doctor_details");
                ResultSet rs = ps.executeQuery()) {
            if (rs.next())
                totalDoctors = rs.getInt(1);
        }

        // Count patients
        try (PreparedStatement ps = patientCon.prepareStatement("SELECT COUNT(*) FROM patient_details");
                ResultSet rs = ps.executeQuery()) {
            if (rs.next())
                totalPatients = rs.getInt(1);
        }

        // Count appointments
        try (PreparedStatement ps = doctorCon.prepareStatement("SELECT COUNT(*) FROM appointments");
                ResultSet rs = ps.executeQuery()) {
            if (rs.next())
                totalAppointments = rs.getInt(1);
        }

        // Count active (Scheduled) appointments
        try (PreparedStatement ps = doctorCon
                .prepareStatement("SELECT COUNT(*) FROM appointments WHERE status='Scheduled'");
                ResultSet rs = ps.executeQuery()) {
            if (rs.next())
                activeAppointments = rs.getInt(1);
        }

        // Update admin system_stats
        try (PreparedStatement ps = adminCon.prepareStatement(
                "UPDATE system_stats SET total_doctors=?, total_patients=?, total_appointments=?, active_appointments=?, last_updated=datetime('now') WHERE stat_id=1")) {
            ps.setInt(1, totalDoctors);
            ps.setInt(2, totalPatients);
            ps.setInt(3, totalAppointments);
            ps.setInt(4, activeAppointments);
            ps.executeUpdate();
        }
    }

    private static void insertIfNotExists(Connection con, String checkSql, String insertSql, Object[] checkParams,
            Object[] insertParams) throws Exception {
        try (PreparedStatement check = con.prepareStatement(checkSql)) {
            for (int i = 0; i < checkParams.length; i++) {
                check.setObject(i + 1, checkParams[i]);
            }
            try (ResultSet rs = check.executeQuery()) {
                if (!rs.next()) {
                    try (PreparedStatement ins = con.prepareStatement(insertSql)) {
                        for (int i = 0; i < insertParams.length; i++) {
                            ins.setObject(i + 1, insertParams[i]);
                        }
                        ins.executeUpdate();
                    }
                }
            }
        }
    }
}
