package client;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

public class doctorDashboard extends JPanel {

    private String loggedInUserName;
    private String loggedInUserRole;
    private Login loginFrame;
    private JPanel contentPanel;

    public doctorDashboard(String username, String role, Login loginFrame) {
        this.loggedInUserName = username;
        this.loggedInUserRole = role;
        this.loginFrame = loginFrame;

        setLayout(null);
        setBackground(Color.WHITE);
        setBounds(0, 0, 1080, 720);

        createSidebar();
        createContentPanel();
        loadDashboardView();
    }

    private void createSidebar() {
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(null);
        leftPanel.setBackground(new Color(248, 249, 250));
        leftPanel.setBounds(0, 0, 250, 720);
        add(leftPanel);

        JPanel borderLine = new JPanel();
        borderLine.setBackground(new Color(220, 220, 220));
        borderLine.setBounds(249, 0, 1, 720);
        add(borderLine);

        String[] navItems = { "Dashboard", "My Patients", "Add Checkup", "Appointments" };

        for (int i = 0; i < navItems.length; i++) {
            final String itemName = navItems[i];
            JButton navButton = new JButton(navItems[i]);

            navButton.setBounds(10, 70 + (i * 55), 230, 45);
            navButton.setFont(new Font("Poppins", Font.PLAIN, 15));
            navButton.setHorizontalAlignment(SwingConstants.LEFT);
            navButton.setMargin(new Insets(0, 15, 0, 0));
            navButton.setFocusPainted(false);
            navButton.setBorderPainted(false);
            navButton.setContentAreaFilled(false);
            navButton.setOpaque(true);
            navButton.setBackground(new Color(248, 249, 250));
            navButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

            navButton.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    navButton.setBackground(new Color(225, 235, 255));
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    navButton.setBackground(new Color(248, 249, 250));
                }
            });

            navButton.addActionListener(e -> handleNavigation(itemName));
            leftPanel.add(navButton);
        }

        JSeparator separator = new JSeparator();
        separator.setBounds(15, 380, 220, 1);
        separator.setForeground(new Color(200, 200, 200));
        leftPanel.add(separator);

        JPanel profilePanel = new JPanel();
        profilePanel.setLayout(null);
        profilePanel.setBackground(new Color(240, 245, 255));
        profilePanel.setBounds(10, 400, 230, 80);
        profilePanel.setBorder(BorderFactory.createLineBorder(new Color(200, 220, 255), 1, true));
        leftPanel.add(profilePanel);

        JPanel avatarCircle = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(40, 167, 69));
                g2.fillOval(0, 0, 40, 40);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Poppins", Font.BOLD, 16));
                FontMetrics fm = g2.getFontMetrics();
                String initial = loggedInUserName.substring(0, 1).toUpperCase();
                int x = (40 - fm.stringWidth(initial)) / 2;
                int y = ((40 - fm.getHeight()) / 2) + fm.getAscent();
                g2.drawString(initial, x, y);
            }
        };
        avatarCircle.setBounds(15, 20, 40, 40);
        avatarCircle.setOpaque(false);
        profilePanel.add(avatarCircle);

        JLabel profileNameLabel = new JLabel(loggedInUserName);
        profileNameLabel.setFont(new Font("Poppins", Font.BOLD, 13));
        profileNameLabel.setBounds(65, 22, 150, 20);
        profilePanel.add(profileNameLabel);

        JLabel profileRoleLabel = new JLabel(loggedInUserRole);
        profileRoleLabel.setFont(new Font("Poppins", Font.PLAIN, 11));
        profileRoleLabel.setForeground(new Color(100, 100, 100));
        profileRoleLabel.setBounds(65, 40, 150, 18);
        profilePanel.add(profileRoleLabel);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(10, 650, 230, 45);
        logoutButton.setFont(new Font("Poppins", Font.BOLD, 15));
        logoutButton.setHorizontalAlignment(SwingConstants.CENTER);
        logoutButton.setFocusPainted(false);
        logoutButton.setBorderPainted(false);
        logoutButton.setContentAreaFilled(false);
        logoutButton.setOpaque(true);
        logoutButton.setBackground(new Color(248, 249, 250));
        logoutButton.setForeground(new Color(220, 53, 69));
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        logoutButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logoutButton.setBackground(new Color(255, 220, 225));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                logoutButton.setBackground(new Color(248, 249, 250));
            }
        });

        logoutButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?",
                    "Confirm Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                loginFrame.showLoginScreen();
            }
        });

        leftPanel.add(logoutButton);

        JButton changePassButton = new JButton("Change Password");
        changePassButton.setBounds(10, 600, 230, 45);
        changePassButton.setFont(new Font("Poppins", Font.PLAIN, 14));
        changePassButton.setFocusPainted(false);
        changePassButton.setBorderPainted(false);
        changePassButton.setContentAreaFilled(false);
        changePassButton.setOpaque(true);
        changePassButton.setBackground(new Color(248, 249, 250));
        changePassButton.addActionListener(e -> Login.changePassword(this, loggedInUserName, loggedInUserRole));
        leftPanel.add(changePassButton);
    }

    private void createContentPanel() {
        contentPanel = new JPanel();
        contentPanel.setLayout(null);
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBounds(250, 0, 830, 720);
        add(contentPanel);
    }

    private void handleNavigation(String item) {
        contentPanel.removeAll();
        switch (item) {
            case "Dashboard":
                loadDashboardView();
                break;
            case "My Patients":
                loadMyPatientsView();
                break;
            case "Add Checkup":
                loadAddCheckupView();
                break;
            case "Appointments":
                loadAppointmentsView();
                break;
        }
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void loadDashboardView() {
        JLabel titleLabel = new JLabel("Doctor Dashboard");
        titleLabel.setBounds(30, 20, 400, 35);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 28));
        contentPanel.add(titleLabel);

        DoctorDB doctorDB = new DoctorDB();
        PatientDB patientDB = new PatientDB();

        try {
            // Get doctor's name
            String doctorName = getDoctorName(doctorDB);
            JLabel welcomeLabel = new JLabel("Welcome, " + doctorName);
            welcomeLabel.setBounds(30, 60, 400, 25);
            welcomeLabel.setFont(new Font("Poppins", Font.PLAIN, 16));
            welcomeLabel.setForeground(Color.GRAY);
            contentPanel.add(welcomeLabel);

            // Stats
            createStatCard("Today's Appointments", getTodayAppointments(doctorDB), new Color(52, 152, 219), 30, 110);
            createStatCard("Total Patients", getMyPatientCount(doctorDB), new Color(46, 204, 113), 230, 110);
            createStatCard("Pending Checkups", getPendingCheckups(doctorDB), new Color(241, 196, 15), 430, 110);

            // Today's Appointments
            JLabel appointmentsLabel = new JLabel("Today's Appointments");
            appointmentsLabel.setBounds(30, 250, 300, 25);
            appointmentsLabel.setFont(new Font("Poppins", Font.BOLD, 18));
            contentPanel.add(appointmentsLabel);

            String[] columns = { "Time", "Patient", "Reason", "Status" };
            DefaultTableModel model = new DefaultTableModel(columns, 0);

            // Get appointments from doctor database
            String query = "SELECT appointment_time, patient_id, reason, status " +
                    "FROM appointments " +
                    "WHERE doctor_id = ? AND appointment_date = date('now') " +
                    "ORDER BY appointment_time";

            PreparedStatement pst = doctorDB.getConnection().prepareStatement(query);
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String patientId = rs.getString("patient_id");
                String patientName = getPatientName(patientDB, patientId);

                model.addRow(new Object[] {
                        rs.getString("appointment_time"),
                        patientName,
                        rs.getString("reason"),
                        rs.getString("status")
                });
            }

            JTable table = new JTable(model);
            table.setFont(new Font("Poppins", Font.PLAIN, 12));
            table.setRowHeight(30);
            table.getTableHeader().setFont(new Font("Poppins", Font.BOLD, 13));

            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBounds(30, 285, 770, 380);
            contentPanel.add(scrollPane);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            doctorDB.closeConnection();
            patientDB.closeConnection();
        }
    }

    private void createStatCard(String title, String value, Color color, int x, int y) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        card.setLayout(null);
        card.setBounds(x, y, 180, 110);
        card.setOpaque(false);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setBounds(15, 20, 150, 40);
        valueLabel.setFont(new Font("Poppins", Font.BOLD, 32));
        valueLabel.setForeground(Color.WHITE);
        card.add(valueLabel);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setBounds(15, 65, 150, 25);
        titleLabel.setFont(new Font("Poppins", Font.PLAIN, 14));
        titleLabel.setForeground(Color.WHITE);
        card.add(titleLabel);

        contentPanel.add(card);
    }

    private String getDoctorName(DoctorDB db) {
        try {
            PreparedStatement pst = db.getConnection().prepareStatement(
                    "SELECT full_name FROM doctor_details WHERE doctor_id = ?");
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();
            if (rs.next())
                return rs.getString("full_name");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Doctor";
    }

    private String getPatientName(PatientDB db, String patientId) {
        try {
            PreparedStatement pst = db.getConnection().prepareStatement(
                    "SELECT full_name FROM patient_details WHERE patient_id = ?");
            pst.setString(1, patientId);
            ResultSet rs = pst.executeQuery();
            if (rs.next())
                return rs.getString("full_name");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Unknown Patient";
    }

    private String getTodayAppointments(DoctorDB db) {
        try {
            PreparedStatement pst = db.getConnection().prepareStatement(
                    "SELECT COUNT(*) as count FROM appointments WHERE doctor_id = ? AND appointment_date = date('now')");
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();
            if (rs.next())
                return String.valueOf(rs.getInt("count"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "0";
    }

    private String getMyPatientCount(DoctorDB db) {
        try {
            PreparedStatement pst = db.getConnection().prepareStatement(
                    "SELECT COUNT(DISTINCT patient_id) as count FROM appointments WHERE doctor_id = ?");
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();
            if (rs.next())
                return String.valueOf(rs.getInt("count"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "0";
    }

    private String getPendingCheckups(DoctorDB db) {
        try {
            PreparedStatement pst = db.getConnection().prepareStatement(
                    "SELECT COUNT(*) as count FROM appointments WHERE doctor_id = ? AND status = 'Scheduled'");
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();
            if (rs.next())
                return String.valueOf(rs.getInt("count"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "0";
    }

    private void loadMyPatientsView() {
        JLabel titleLabel = new JLabel("My Patients");
        titleLabel.setBounds(30, 20, 300, 35);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 28));
        contentPanel.add(titleLabel);

        DoctorDB doctorDB = new DoctorDB();
        PatientDB patientDB = new PatientDB();

        try {
            String[] columns = { "Patient ID", "Name", "Age", "Gender", "Blood Group", "Phone", "Last Visit" };
            DefaultTableModel model = new DefaultTableModel(columns, 0);

            // Get distinct patient IDs from appointments in doctor database
            String patientQuery = "SELECT DISTINCT patient_id FROM appointments WHERE doctor_id = ?";
            PreparedStatement pstPatients = doctorDB.getConnection().prepareStatement(patientQuery);
            pstPatients.setString(1, loggedInUserName);
            ResultSet rsPatients = pstPatients.executeQuery();

            while (rsPatients.next()) {
                String patientId = rsPatients.getString("patient_id");

                // Get patient details from patient database
                String detailsQuery = "SELECT full_name, age, gender, blood_group, phone FROM patient_details WHERE patient_id = ?";
                PreparedStatement pstDetails = patientDB.getConnection().prepareStatement(detailsQuery);
                pstDetails.setString(1, patientId);
                ResultSet rsDetails = pstDetails.executeQuery();

                if (rsDetails.next()) {
                    // Get last visit from medical records
                    String lastVisitQuery = "SELECT MAX(visit_date) as last_visit FROM medical_records WHERE patient_id = ? AND doctor_id = ?";
                    PreparedStatement pstVisit = patientDB.getConnection().prepareStatement(lastVisitQuery);
                    pstVisit.setString(1, patientId);
                    pstVisit.setString(2, loggedInUserName);
                    ResultSet rsVisit = pstVisit.executeQuery();

                    java.sql.Date lastVisit = null;
                    if (rsVisit.next()) {
                        String lastVisitStr = rsVisit.getString("last_visit");
                        if (lastVisitStr != null && !lastVisitStr.isEmpty()) {
                            try {
                                lastVisit = java.sql.Date.valueOf(lastVisitStr);
                            } catch (IllegalArgumentException ex) {
                                lastVisit = null;
                            }
                        }
                    }

                    model.addRow(new Object[] {
                            patientId,
                            rsDetails.getString("full_name"),
                            rsDetails.getInt("age"),
                            rsDetails.getString("gender"),
                            rsDetails.getString("blood_group"),
                            rsDetails.getString("phone"),
                            lastVisit
                    });
                }
            }

            JTable table = new JTable(model);
            table.setFont(new Font("Poppins", Font.PLAIN, 12));
            table.setRowHeight(30);
            table.getTableHeader().setFont(new Font("Poppins", Font.BOLD, 13));

            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBounds(30, 70, 770, 590);
            contentPanel.add(scrollPane);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            doctorDB.closeConnection();
            patientDB.closeConnection();
        }
    }

    private void loadAddCheckupView() {
        JLabel titleLabel = new JLabel("Add Checkup Report");
        titleLabel.setBounds(30, 20, 400, 35);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 28));
        contentPanel.add(titleLabel);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(new Color(248, 249, 250));
        formPanel.setBounds(30, 70, 770, 590);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true));
        contentPanel.add(formPanel);

        // Patient Selection
        JLabel patientLabel = new JLabel("Select Patient:");
        patientLabel.setBounds(30, 30, 150, 25);
        patientLabel.setFont(new Font("Poppins", Font.BOLD, 14));
        formPanel.add(patientLabel);

        JComboBox<String> patientCombo = new JComboBox<>();
        patientCombo.setBounds(200, 30, 300, 30);
        patientCombo.setFont(new Font("Poppins", Font.PLAIN, 13));
        formPanel.add(patientCombo);

        // Load patients
        DoctorDB doctorDB = new DoctorDB();
        PatientDB patientDB = new PatientDB();
        try {
            // Get patient IDs from appointments
            String patientQuery = "SELECT DISTINCT patient_id FROM appointments WHERE doctor_id = ?";
            PreparedStatement pstPatients = doctorDB.getConnection().prepareStatement(patientQuery);
            pstPatients.setString(1, loggedInUserName);
            ResultSet rsPatients = pstPatients.executeQuery();

            while (rsPatients.next()) {
                String patientId = rsPatients.getString("patient_id");
                // Get patient name from patient database
                String nameQuery = "SELECT full_name FROM patient_details WHERE patient_id = ?";
                PreparedStatement pstName = patientDB.getConnection().prepareStatement(nameQuery);
                pstName.setString(1, patientId);
                ResultSet rsName = pstName.executeQuery();
                if (rsName.next()) {
                    patientCombo.addItem(patientId + " - " + rsName.getString("full_name"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            doctorDB.closeConnection();
            patientDB.closeConnection();
        }

        // Diagnosis
        JLabel diagnosisLabel = new JLabel("Diagnosis:");
        diagnosisLabel.setBounds(30, 80, 150, 25);
        diagnosisLabel.setFont(new Font("Poppins", Font.BOLD, 14));
        formPanel.add(diagnosisLabel);

        JTextField diagnosisField = new JTextField();
        diagnosisField.setBounds(200, 80, 500, 30);
        diagnosisField.setFont(new Font("Poppins", Font.PLAIN, 13));
        formPanel.add(diagnosisField);

        // Symptoms
        JLabel symptomsLabel = new JLabel("Symptoms:");
        symptomsLabel.setBounds(30, 130, 150, 25);
        symptomsLabel.setFont(new Font("Poppins", Font.BOLD, 14));
        formPanel.add(symptomsLabel);

        JTextArea symptomsArea = new JTextArea();
        symptomsArea.setFont(new Font("Poppins", Font.PLAIN, 13));
        symptomsArea.setLineWrap(true);
        symptomsArea.setWrapStyleWord(true);
        JScrollPane symptomsScroll = new JScrollPane(symptomsArea);
        symptomsScroll.setBounds(200, 130, 500, 60);
        formPanel.add(symptomsScroll);

        // Treatment
        JLabel treatmentLabel = new JLabel("Treatment:");
        treatmentLabel.setBounds(30, 210, 150, 25);
        treatmentLabel.setFont(new Font("Poppins", Font.BOLD, 14));
        formPanel.add(treatmentLabel);

        JTextArea treatmentArea = new JTextArea();
        treatmentArea.setFont(new Font("Poppins", Font.PLAIN, 13));
        treatmentArea.setLineWrap(true);
        treatmentArea.setWrapStyleWord(true);
        JScrollPane treatmentScroll = new JScrollPane(treatmentArea);
        treatmentScroll.setBounds(200, 210, 500, 60);
        formPanel.add(treatmentScroll);

        // Prescription
        JLabel prescriptionLabel = new JLabel("Prescription:");
        prescriptionLabel.setBounds(30, 290, 150, 25);
        prescriptionLabel.setFont(new Font("Poppins", Font.BOLD, 14));
        formPanel.add(prescriptionLabel);

        JTextArea prescriptionArea = new JTextArea();
        prescriptionArea.setFont(new Font("Poppins", Font.PLAIN, 13));
        prescriptionArea.setLineWrap(true);
        prescriptionArea.setWrapStyleWord(true);
        JScrollPane prescriptionScroll = new JScrollPane(prescriptionArea);
        prescriptionScroll.setBounds(200, 290, 500, 60);
        formPanel.add(prescriptionScroll);

        // Vitals
        JLabel bpLabel = new JLabel("Blood Pressure:");
        bpLabel.setBounds(30, 370, 150, 25);
        bpLabel.setFont(new Font("Poppins", Font.BOLD, 14));
        formPanel.add(bpLabel);

        JTextField bpField = new JTextField();
        bpField.setBounds(200, 370, 150, 30);
        bpField.setFont(new Font("Poppins", Font.PLAIN, 13));
        formPanel.add(bpField);

        JLabel tempLabel = new JLabel("Temperature:");
        tempLabel.setBounds(380, 370, 120, 25);
        tempLabel.setFont(new Font("Poppins", Font.BOLD, 14));
        formPanel.add(tempLabel);

        JTextField tempField = new JTextField();
        tempField.setBounds(500, 370, 100, 30);
        tempField.setFont(new Font("Poppins", Font.PLAIN, 13));
        formPanel.add(tempField);

        // Notes
        JLabel notesLabel = new JLabel("Additional Notes:");
        notesLabel.setBounds(30, 420, 150, 25);
        notesLabel.setFont(new Font("Poppins", Font.BOLD, 14));
        formPanel.add(notesLabel);

        JTextArea notesArea = new JTextArea();
        notesArea.setFont(new Font("Poppins", Font.PLAIN, 13));
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        JScrollPane notesScroll = new JScrollPane(notesArea);
        notesScroll.setBounds(200, 420, 500, 60);
        formPanel.add(notesScroll);

        // Save Button
        JButton saveButton = new JButton("Save Checkup Report");
        saveButton.setBounds(250, 510, 270, 45);
        saveButton.setFont(new Font("Poppins", Font.BOLD, 16));
        saveButton.setBackground(new Color(40, 167, 69));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);
        saveButton.setBorderPainted(false);
        saveButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        saveButton.addActionListener(e -> {
            try {
                if (patientCombo.getSelectedItem() == null) {
                    JOptionPane.showMessageDialog(formPanel, "Please select a patient", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(formPanel, "Save this checkup report?", "Confirm Save",
                        JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION)
                    return;

                String patientId = patientCombo.getSelectedItem().toString().split(" - ")[0];
                PatientDB db = new PatientDB();

                String query = "INSERT INTO medical_records (patient_id, doctor_id, visit_date, diagnosis, symptoms, " +
                        "treatment, prescription, notes, blood_pressure, temperature) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement pst = db.getConnection().prepareStatement(query);
                pst.setString(1, patientId);
                pst.setString(2, loggedInUserName);
                pst.setString(3, LocalDate.now().toString());
                pst.setString(4, diagnosisField.getText());
                pst.setString(5, symptomsArea.getText());
                pst.setString(6, treatmentArea.getText());
                pst.setString(7, prescriptionArea.getText());
                pst.setString(8, notesArea.getText());
                pst.setString(9, bpField.getText());
                pst.setString(10, tempField.getText().isEmpty() ? null : tempField.getText());

                pst.executeUpdate();
                JOptionPane.showMessageDialog(formPanel, "Checkup report saved successfully!", "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                // Clear form
                diagnosisField.setText("");
                symptomsArea.setText("");
                treatmentArea.setText("");
                prescriptionArea.setText("");
                bpField.setText("");
                tempField.setText("");
                notesArea.setText("");

                db.closeConnection();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(formPanel, "Error saving checkup report: " + ex.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        formPanel.add(saveButton);
    }

    private void loadAppointmentsView() {
        JLabel titleLabel = new JLabel("All Appointments");
        titleLabel.setBounds(30, 20, 300, 35);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 28));
        contentPanel.add(titleLabel);

        DoctorDB doctorDB = new DoctorDB();
        PatientDB patientDB = new PatientDB();

        try {
            String[] columns = { "Date", "Time", "Patient", "Reason", "Status" };
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return column == 4; // allow editing status cell
                }
            };

            // Get appointments from doctor database
            String query = "SELECT appointment_date, appointment_time, patient_id, reason, status " +
                    "FROM appointments " +
                    "WHERE doctor_id = ? " +
                    "ORDER BY appointment_date DESC, appointment_time DESC";

            PreparedStatement pst = doctorDB.getConnection().prepareStatement(query);
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String patientId = rs.getString("patient_id");
                String patientName = getPatientName(patientDB, patientId);

                model.addRow(new Object[] {
                        rs.getString("appointment_date"),
                        rs.getString("appointment_time"),
                        patientName,
                        rs.getString("reason"),
                        rs.getString("status")
                });
            }

            JTable table = new JTable(model);
            table.setFont(new Font("Poppins", Font.PLAIN, 12));
            table.setRowHeight(30);
            table.getTableHeader().setFont(new Font("Poppins", Font.BOLD, 13));

            // Provide a dropdown for status column
            JComboBox<String> statusCombo = new JComboBox<>(new String[] { "Scheduled", "Completed", "Cancelled" });
            table.getColumnModel().getColumn(4).setCellEditor(new DefaultCellEditor(statusCombo));

            // Save status changes with confirmation and DB update
            model.addTableModelListener(evt -> {
                if (evt.getColumn() == 4 && evt.getFirstRow() >= 0) {
                    int row = evt.getFirstRow();
                    String date = String.valueOf(model.getValueAt(row, 0));
                    String time = String.valueOf(model.getValueAt(row, 1));
                    String patientName = String.valueOf(model.getValueAt(row, 2));
                    String reason = String.valueOf(model.getValueAt(row, 3));
                    String newStatus = String.valueOf(model.getValueAt(row, 4));

                    int confirm = JOptionPane.showConfirmDialog(contentPanel,
                            "Update status to '" + newStatus + "' for this appointment?", "Confirm Update",
                            JOptionPane.YES_NO_OPTION);
                    if (confirm != JOptionPane.YES_OPTION)
                        return;

                    // Look up patient_id by name for this doctor
                    try {
                        PatientDB pdb = new PatientDB();
                        String patientId = null;
                        try (PreparedStatement ps = pdb.getConnection().prepareStatement(
                                "SELECT patient_id FROM patient_details WHERE full_name = ? LIMIT 1")) {
                            ps.setString(1, patientName);
                            try (ResultSet r = ps.executeQuery()) {
                                if (r.next())
                                    patientId = r.getString(1);
                            }
                        }
                        pdb.closeConnection();

                        if (patientId == null)
                            return; // silently ignore if not found

                        DoctorDB ddb = new DoctorDB();
                        try (PreparedStatement ps = ddb.getConnection().prepareStatement(
                                "UPDATE appointments SET status=? WHERE doctor_id=? AND patient_id=? AND appointment_date=? AND appointment_time=?")) {
                            ps.setString(1, newStatus);
                            ps.setString(2, loggedInUserName);
                            ps.setString(3, patientId);
                            ps.setString(4, date);
                            ps.setString(5, time);
                            ps.executeUpdate();
                        }
                        ddb.closeConnection();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });

            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBounds(30, 70, 770, 590);
            contentPanel.add(scrollPane);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            doctorDB.closeConnection();
            patientDB.closeConnection();
        }
    }
}