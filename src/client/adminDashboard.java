package client;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class adminDashboard extends JPanel {

    private final String username;
    private final String role;
    private final Login loginFrame;

    // Doctor UI
    private final DefaultTableModel doctorModel;
    private final JTable doctorTable;
    private final JTextField dNameField = new JTextField();
    private final JTextField dSpecField = new JTextField();
    private final JTextField dEmailField = new JTextField();
    private final JTextField dPhoneField = new JTextField();

    // Patient UI
    private final DefaultTableModel patientModel;
    private final JTable patientTable;
    private final JTextField pNameField = new JTextField();
    private final JTextField pAgeField = new JTextField();
    private final JTextField pEmailField = new JTextField();
    private final JTextField pPhoneField = new JTextField();

    public adminDashboard(String username, String role, Login loginFrame) {
        this.username = username;
        this.role = role;
        this.loginFrame = loginFrame;

        // Panel configuration
        setLayout(null);
        setBounds(0, 0, 1080, 720);
        setBackground(Color.WHITE);

        // Top: welcome + logout
        JLabel welcome = new JLabel("Admin Dashboard — " + username);
        welcome.setFont(new Font("Poppins", Font.BOLD, 18));
        welcome.setBounds(20, 12, 500, 28);
        add(welcome);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(940, 12, 100, 28);
        add(logoutBtn);
        logoutBtn.addActionListener(e -> {
            // Use the existing Login method to restore the login screen
            loginFrame.showLoginScreen();
        });

        // Tabbed area
        JTabbedPane tabs = new JTabbedPane();
        tabs.setBounds(20, 60, 1040, 640);
        add(tabs);

        // Doctors Tab

        JPanel docPanel = new JPanel(new BorderLayout());
        // Search bar for doctors
        JPanel dTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        JTextField doctorSearch = new JTextField(24);
        doctorSearch.setToolTipText("Search doctors...");
        dTop.add(new JLabel("Search:"));
        dTop.add(doctorSearch);
        docPanel.add(dTop, BorderLayout.NORTH);
        doctorModel = new DefaultTableModel(new String[] { "ID", "Name", "Specialization", "Email", "Phone" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        doctorTable = new JTable(doctorModel);
        doctorTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        docPanel.add(new JScrollPane(doctorTable), BorderLayout.CENTER);

        // Doctor form + buttons (bottom of tab)
        JPanel docForm = new JPanel();
        docForm.setBorder(BorderFactory.createTitledBorder("Doctor Management"));
        docForm.setLayout(new GridBagLayout());
        GridBagConstraints dgb = new GridBagConstraints();
        dgb.insets = new Insets(6, 6, 6, 6);
        dgb.fill = GridBagConstraints.HORIZONTAL;

        dgb.gridx = 0;
        dgb.gridy = 0;
        docForm.add(new JLabel("Name:"), dgb);
        dgb.gridx = 1;
        dgb.gridy = 0;
        dgb.weightx = 1.0;
        docForm.add(dNameField, dgb);
        dgb.weightx = 0;

        dgb.gridx = 2;
        dgb.gridy = 0;
        docForm.add(new JLabel("Specialization:"), dgb);
        dgb.gridx = 3;
        dgb.gridy = 0;
        dgb.weightx = 1.0;
        docForm.add(dSpecField, dgb);
        dgb.weightx = 0;

        dgb.gridx = 0;
        dgb.gridy = 1;
        docForm.add(new JLabel("Email:"), dgb);
        dgb.gridx = 1;
        dgb.gridy = 1;
        dgb.weightx = 1.0;
        docForm.add(dEmailField, dgb);
        dgb.weightx = 0;

        dgb.gridx = 2;
        dgb.gridy = 1;
        docForm.add(new JLabel("Phone:"), dgb);
        dgb.gridx = 3;
        dgb.gridy = 1;
        dgb.weightx = 1.0;
        docForm.add(dPhoneField, dgb);
        dgb.weightx = 0;

        // Buttons
        JButton dAddBtn = new JButton("Add");
        JButton dEditBtn = new JButton("Update");
        JButton dDeleteBtn = new JButton("Delete");
        JButton dRefreshBtn = new JButton("Refresh");

        JPanel dButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        dButtons.add(dRefreshBtn);
        dButtons.add(dAddBtn);
        dButtons.add(dEditBtn);
        dButtons.add(dDeleteBtn);

        dgb.gridx = 0;
        dgb.gridy = 2;
        dgb.gridwidth = 4;
        docForm.add(dButtons, dgb);
        dgb.gridwidth = 1;

        docPanel.add(docForm, BorderLayout.SOUTH);
        tabs.addTab("Doctors", docPanel);

        // Patients Tab

        JPanel patPanel = new JPanel(new BorderLayout());
        // Search bar for patients
        JPanel pTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        JTextField patientSearch = new JTextField(24);
        patientSearch.setToolTipText("Search patients...");
        pTop.add(new JLabel("Search:"));
        pTop.add(patientSearch);
        patPanel.add(pTop, BorderLayout.NORTH);
        patientModel = new DefaultTableModel(new String[] { "ID", "Name", "Age", "Email", "Phone" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        patientTable = new JTable(patientModel);
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        patPanel.add(new JScrollPane(patientTable), BorderLayout.CENTER);

        JPanel patForm = new JPanel();
        patForm.setBorder(BorderFactory.createTitledBorder("Patient Management"));
        patForm.setLayout(new GridBagLayout());
        GridBagConstraints pgb = new GridBagConstraints();
        pgb.insets = new Insets(6, 6, 6, 6);
        pgb.fill = GridBagConstraints.HORIZONTAL;

        pgb.gridx = 0;
        pgb.gridy = 0;
        patForm.add(new JLabel("Name:"), pgb);
        pgb.gridx = 1;
        pgb.gridy = 0;
        pgb.weightx = 1.0;
        patForm.add(pNameField, pgb);
        pgb.weightx = 0;

        pgb.gridx = 2;
        pgb.gridy = 0;
        patForm.add(new JLabel("Age:"), pgb);
        pgb.gridx = 3;
        pgb.gridy = 0;
        pgb.weightx = 1.0;
        patForm.add(pAgeField, pgb);
        pgb.weightx = 0;

        pgb.gridx = 0;
        pgb.gridy = 1;
        patForm.add(new JLabel("Email:"), pgb);
        pgb.gridx = 1;
        pgb.gridy = 1;
        pgb.weightx = 1.0;
        patForm.add(pEmailField, pgb);
        pgb.weightx = 0;

        pgb.gridx = 2;
        pgb.gridy = 1;
        patForm.add(new JLabel("Phone:"), pgb);
        pgb.gridx = 3;
        pgb.gridy = 1;
        pgb.weightx = 1.0;
        patForm.add(pPhoneField, pgb);
        pgb.weightx = 0;

        JButton pAddBtn = new JButton("Add");
        JButton pEditBtn = new JButton("Update");
        JButton pDeleteBtn = new JButton("Delete");
        JButton pRefreshBtn = new JButton("Refresh");

        JPanel pButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        pButtons.add(pRefreshBtn);
        pButtons.add(pAddBtn);
        pButtons.add(pEditBtn);
        pButtons.add(pDeleteBtn);

        pgb.gridx = 0;
        pgb.gridy = 2;
        pgb.gridwidth = 4;
        patForm.add(pButtons, pgb);
        pgb.gridwidth = 1;

        patPanel.add(patForm, BorderLayout.SOUTH);
        tabs.addTab("Patients", patPanel);

        // Event wiring & initial load

        // Table selection listeners: populate forms
        doctorTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting())
                populateDoctorFormFromSelection();
        });

        patientTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting())
                populatePatientFormFromSelection();
        });

        // Doctor button actions
        dAddBtn.addActionListener(e -> addDoctor());
        dEditBtn.addActionListener(e -> updateSelectedDoctor());
        dDeleteBtn.addActionListener(e -> deleteSelectedDoctor());
        dRefreshBtn.addActionListener(e -> loadDoctors());
        // Wire doctor search filter
        TableRowSorter<DefaultTableModel> dSorter = new TableRowSorter<>(doctorModel);
        doctorTable.setRowSorter(dSorter);
        doctorSearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            private void filter() {
                String text = doctorSearch.getText().trim();
                if (text.isEmpty())
                    dSorter.setRowFilter(null);
                else
                    dSorter.setRowFilter(RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(text)));
            }

            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }
        });

        // Patient button actions
        pAddBtn.addActionListener(e -> addPatient());
        pEditBtn.addActionListener(e -> updateSelectedPatient());
        pDeleteBtn.addActionListener(e -> deleteSelectedPatient());
        pRefreshBtn.addActionListener(e -> loadPatients());
        // Wire patient search filter
        TableRowSorter<DefaultTableModel> pSorter = new TableRowSorter<>(patientModel);
        patientTable.setRowSorter(pSorter);
        patientSearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            private void filter() {
                String text = patientSearch.getText().trim();
                if (text.isEmpty())
                    pSorter.setRowFilter(null);
                else
                    pSorter.setRowFilter(RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(text)));
            }

            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }
        });

        // Initial load
        loadDoctors();
        loadPatients();
    }

    /*
     * -------------------------
     * Database helper methods for different databases
     * -------------------------
     */
    private AdminDB getAdminDB() {
        return new AdminDB();
    }

    private DoctorDB getDoctorDB() {
        return new DoctorDB();
    }

    private PatientDB getPatientDB() {
        return new PatientDB();
    }

    // Next ID generator (uses same Connection so transactions can work)
    // Example formats: DR000001, PT000001

    private String getNextId(Connection con, String table, String idColumn, String prefix) throws SQLException {
        String sql = "SELECT " + idColumn + " FROM " + table + " WHERE " + idColumn + " LIKE ? ORDER BY " + idColumn
                + " DESC LIMIT 1";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, prefix + "%");
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    String lastId = rs.getString(1);
                    String numericPart = lastId.substring(prefix.length());
                    int num = Integer.parseInt(numericPart);
                    num++;
                    return prefix + String.format("%06d", num);
                } else {
                    return prefix + "000001";
                }
            }
        }
    }

    // DOCTOR CRUD

    private void loadDoctors() {
        doctorModel.setRowCount(0);
        DoctorDB doctorDB = getDoctorDB();
        try (ResultSet rs = doctorDB.getAllDoctors()) {
            while (rs != null && rs.next()) {
                doctorModel.addRow(new Object[] {
                        rs.getString("doctor_id"),
                        rs.getString("full_name"),
                        rs.getString("specialization"),
                        rs.getString("email"),
                        rs.getString("phone")

                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading doctors: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            doctorDB.closeConnection();
        }
    }

    private void populateDoctorFormFromSelection() {
        int r = doctorTable.getSelectedRow();
        if (r == -1) {
            dNameField.setText("");
            dSpecField.setText("");
            dEmailField.setText("");
            dPhoneField.setText("");
            return;
        }
        dNameField.setText(String.valueOf(doctorModel.getValueAt(r, 1)));
        dSpecField.setText(String.valueOf(doctorModel.getValueAt(r, 2)));
        dEmailField.setText(String.valueOf(doctorModel.getValueAt(r, 3)));
        dPhoneField.setText(String.valueOf(doctorModel.getValueAt(r, 4)));
    }

    private void addDoctor() {
        String name = dNameField.getText().trim();
        String spec = dSpecField.getText().trim();
        String email = dEmailField.getText().trim();
        String phone = dPhoneField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Doctor name is required.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        AdminDB adminDB = getAdminDB();
        DoctorDB doctorDB = getDoctorDB();

        try {
            // Generate new doctor ID (simplified - in production you'd use a more robust
            // method)
            String newId = "DR" + String.format("%06d", (int) (Math.random() * 999999));

            // Insert into DOCTOR database login table (credentials live in role DB)
            try (PreparedStatement pstLogin = doctorDB.getConnection()
                    .prepareStatement("INSERT INTO login (id, pass, user_type) VALUES (?, ?, ?)")) {
                pstLogin.setString(1, newId);
                pstLogin.setString(2, "DOC@1234");
                pstLogin.setString(3, "Doctor");
                pstLogin.executeUpdate();
            }

            // Insert into doctor database doctor_details table
            try (PreparedStatement pstDoc = doctorDB.getConnection().prepareStatement(
                    "INSERT INTO doctor_details (doctor_id, full_name, specialization, email, phone, join_date) VALUES (?, ?, ?, ?, ?, date('now'))")) {
                pstDoc.setString(1, newId);
                pstDoc.setString(2, name);
                pstDoc.setString(3, spec.isEmpty() ? null : spec);
                pstDoc.setString(4, email.isEmpty() ? null : email);
                pstDoc.setString(5, phone.isEmpty() ? null : phone);
                pstDoc.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, "Doctor added: ID = " + newId + "  (default pass: DOC@1234)");
            loadDoctors();
            clearDoctorForm();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding doctor: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            adminDB.closeConnection();
            doctorDB.closeConnection();
        }
    }

    private void updateSelectedDoctor() {
        int r = doctorTable.getSelectedRow();
        if (r == -1) {
            JOptionPane.showMessageDialog(this, "Select a doctor to update.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int confirmUpdate = JOptionPane.showConfirmDialog(this, "Apply changes to this doctor?", "Confirm Update",
                JOptionPane.YES_NO_OPTION);
        if (confirmUpdate != JOptionPane.YES_OPTION)
            return;
        String id = String.valueOf(doctorModel.getValueAt(r, 0));
        String name = dNameField.getText().trim();
        String spec = dSpecField.getText().trim();
        String email = dEmailField.getText().trim();
        String phone = dPhoneField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name cannot be empty.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DoctorDB doctorDB = getDoctorDB();
        try (PreparedStatement pst = doctorDB.getConnection().prepareStatement(
                "UPDATE doctor_details SET full_name=?, specialization=?, email=?, phone=? WHERE doctor_id=?")) {
            pst.setString(1, name);
            pst.setString(2, spec.isEmpty() ? null : spec);
            pst.setString(3, email.isEmpty() ? null : email);
            pst.setString(4, phone.isEmpty() ? null : phone);
            pst.setString(5, id);
            int updated = pst.executeUpdate();
            if (updated > 0) {
                JOptionPane.showMessageDialog(this, "Doctor updated.");
                loadDoctors();
            } else {
                JOptionPane.showMessageDialog(this, "No doctor updated (id not found).", "Warning",
                        JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating doctor: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            doctorDB.closeConnection();
        }
    }

    private void deleteSelectedDoctor() {
        int r = doctorTable.getSelectedRow();
        if (r == -1) {
            JOptionPane.showMessageDialog(this, "Select a doctor to delete.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String id = String.valueOf(doctorModel.getValueAt(r, 0));
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete doctor " + id + " ?\nThis will remove login and related data.", "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION)
            return;

        AdminDB adminDB = getAdminDB();
        DoctorDB doctorDB = getDoctorDB();

        try {
            // Delete from doctor database first
            try (PreparedStatement pst = doctorDB.getConnection()
                    .prepareStatement("DELETE FROM doctor_details WHERE doctor_id = ?")) {
                pst.setString(1, id);
                pst.executeUpdate();
            }

            // Delete from DOCTOR database login table
            try (PreparedStatement pst = doctorDB.getConnection().prepareStatement("DELETE FROM login WHERE id = ?")) {
                pst.setString(1, id);
                int deleted = pst.executeUpdate();
                if (deleted > 0) {
                    JOptionPane.showMessageDialog(this, "Doctor deleted.");
                    loadDoctors();
                    clearDoctorForm();
                } else {
                    JOptionPane.showMessageDialog(this, "No doctor deleted (id not found).", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error deleting doctor: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            adminDB.closeConnection();
            doctorDB.closeConnection();
        }
    }

    private void clearDoctorForm() {
        dNameField.setText("");
        dSpecField.setText("");
        dEmailField.setText("");
        dPhoneField.setText("");
        doctorTable.clearSelection();
    }

    /*
     * -------------------------
     * PATIENT CRUD
     * -------------------------
     */

    private void loadPatients() {
        patientModel.setRowCount(0);
        PatientDB patientDB = getPatientDB();
        try (ResultSet rs = patientDB.getAllPatients()) {
            while (rs != null && rs.next()) {
                patientModel.addRow(new Object[] {
                        rs.getString("patient_id"),
                        rs.getString("full_name"),
                        rs.getObject("age"),
                        rs.getString("email"),
                        rs.getString("phone")
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading patients: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            patientDB.closeConnection();
        }
    }

    private void populatePatientFormFromSelection() {
        int r = patientTable.getSelectedRow();
        if (r == -1) {
            pNameField.setText("");
            pAgeField.setText("");
            pEmailField.setText("");
            pPhoneField.setText("");
            return;
        }
        pNameField.setText(String.valueOf(patientModel.getValueAt(r, 1)));
        pAgeField.setText(String.valueOf(patientModel.getValueAt(r, 2)));
        pEmailField.setText(String.valueOf(patientModel.getValueAt(r, 3)));
        pPhoneField.setText(String.valueOf(patientModel.getValueAt(r, 4)));
    }

    private void addPatient() {
        String name = pNameField.getText().trim();
        String ageText = pAgeField.getText().trim();
        String email = pEmailField.getText().trim();
        String phone = pPhoneField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Patient name is required.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer age = null;
        if (!ageText.isEmpty()) {
            try {
                age = Integer.parseInt(ageText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Age must be a number.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        AdminDB adminDB = getAdminDB();
        PatientDB patientDB = getPatientDB();

        try {
            // Generate new patient ID (simplified)
            String newId = "PT" + String.format("%06d", (int) (Math.random() * 999999));

            // Insert into PATIENT database login table (credentials live in role DB)
            try (PreparedStatement pstLogin = patientDB.getConnection()
                    .prepareStatement("INSERT INTO login (id, pass, user_type) VALUES (?, ?, ?)")) {
                pstLogin.setString(1, newId);
                pstLogin.setString(2, "PAT@1234");
                pstLogin.setString(3, "Patient");
                pstLogin.executeUpdate();
            }

            // Insert into patient database patient_details table
            try (PreparedStatement pstPat = patientDB.getConnection().prepareStatement(
                    "INSERT INTO patient_details (patient_id, full_name, age, email, phone, registration_date) VALUES (?, ?, ?, ?, ?, date('now'))")) {
                pstPat.setString(1, newId);
                pstPat.setString(2, name);
                if (age == null)
                    pstPat.setNull(3, Types.INTEGER);
                else
                    pstPat.setInt(3, age);
                pstPat.setString(4, email.isEmpty() ? null : email);
                pstPat.setString(5, phone.isEmpty() ? null : phone);
                pstPat.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, "Patient added: ID = " + newId + "  (default pass: PAT@1234)");
            loadPatients();
            clearPatientForm();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding patient: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            adminDB.closeConnection();
            patientDB.closeConnection();
        }
    }

    private void updateSelectedPatient() {
        int r = patientTable.getSelectedRow();
        if (r == -1) {
            JOptionPane.showMessageDialog(this, "Select a patient to update.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int confirmUpdate = JOptionPane.showConfirmDialog(this, "Apply changes to this patient?", "Confirm Update",
                JOptionPane.YES_NO_OPTION);
        if (confirmUpdate != JOptionPane.YES_OPTION)
            return;
        String id = String.valueOf(patientModel.getValueAt(r, 0));
        String name = pNameField.getText().trim();
        String ageText = pAgeField.getText().trim();
        String email = pEmailField.getText().trim();
        String phone = pPhoneField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name cannot be empty.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer age = null;
        if (!ageText.isEmpty()) {
            try {
                age = Integer.parseInt(ageText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Age must be a number.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        PatientDB patientDB = getPatientDB();
        try (PreparedStatement pst = patientDB.getConnection().prepareStatement(
                "UPDATE patient_details SET full_name=?, age=?, email=?, phone=? WHERE patient_id=?")) {
            pst.setString(1, name);
            if (age == null)
                pst.setNull(2, Types.INTEGER);
            else
                pst.setInt(2, age);
            pst.setString(3, email.isEmpty() ? null : email);
            pst.setString(4, phone.isEmpty() ? null : phone);
            pst.setString(5, id);
            int updated = pst.executeUpdate();
            if (updated > 0) {
                JOptionPane.showMessageDialog(this, "Patient updated.");
                loadPatients();
            } else {
                JOptionPane.showMessageDialog(this, "No patient updated (id not found).", "Warning",
                        JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating patient: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            patientDB.closeConnection();
        }
    }

    private void deleteSelectedPatient() {
        int r = patientTable.getSelectedRow();
        if (r == -1) {
            JOptionPane.showMessageDialog(this, "Select a patient to delete.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String id = String.valueOf(patientModel.getValueAt(r, 0));
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete patient " + id + " ?\nThis will remove login and related data (cascade).", "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION)
            return;

        AdminDB adminDB = getAdminDB();
        PatientDB patientDB = getPatientDB();

        try {
            // Delete from patient database first
            try (PreparedStatement pst = patientDB.getConnection()
                    .prepareStatement("DELETE FROM patient_details WHERE patient_id = ?")) {
                pst.setString(1, id);
                pst.executeUpdate();
            }

            // Delete from PATIENT database login table
            try (PreparedStatement pst = patientDB.getConnection().prepareStatement("DELETE FROM login WHERE id = ?")) {
                pst.setString(1, id);
                int deleted = pst.executeUpdate();
                if (deleted > 0) {
                    JOptionPane.showMessageDialog(this, "Patient deleted.");
                    loadPatients();
                    clearPatientForm();
                } else {
                    JOptionPane.showMessageDialog(this, "No patient deleted (id not found).", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error deleting patient: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            adminDB.closeConnection();
            patientDB.closeConnection();
        }
    }

    private void clearPatientForm() {
        pNameField.setText("");
        pAgeField.setText("");
        pEmailField.setText("");
        pPhoneField.setText("");
        patientTable.clearSelection();
    }
}
