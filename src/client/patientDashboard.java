package client;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class patientDashboard extends JPanel {

    private String loggedInUserName;
    private String loggedInUserRole;
    private Login loginFrame;
    private JPanel contentPanel;

    public patientDashboard(String username, String role, Login loginFrame) {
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

        String[] navItems = { "Dashboard", "My Appointments", "Medical Records", "Profile" };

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
                g2.setColor(new Color(108, 117, 125));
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
            case "My Appointments":
                loadAppointmentsView();
                break;
            case "Medical Records":
                loadMedicalRecordsView();
                break;
            case "Profile":
                loadProfileView();
                break;
        }
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void loadDashboardView() {
        JLabel titleLabel = new JLabel("Patient Dashboard");
        titleLabel.setBounds(30, 20, 400, 35);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 28));
        contentPanel.add(titleLabel);

        PatientDB patientDB = new PatientDB();
        DoctorDB doctorDB = new DoctorDB();

        try {
            // Get patient name
            String patientName = getPatientName(patientDB);
            JLabel welcomeLabel = new JLabel("Welcome, " + patientName);
            welcomeLabel.setBounds(30, 60, 400, 25);
            welcomeLabel.setFont(new Font("Poppins", Font.PLAIN, 16));
            welcomeLabel.setForeground(Color.GRAY);
            contentPanel.add(welcomeLabel);

            // Stats
            createStatCard("Total Visits", getTotalVisits(doctorDB), new Color(52, 152, 219), 30, 110);
            createStatCard("Upcoming Appointments", getUpcomingAppointments(doctorDB), new Color(46, 204, 113), 230,
                    110);
            createStatCard("Medical Records", getMedicalRecordsCount(patientDB), new Color(155, 89, 182), 430, 110);

            // Recent Appointments
            JLabel appointmentsLabel = new JLabel("Recent Appointments");
            appointmentsLabel.setBounds(30, 250, 300, 25);
            appointmentsLabel.setFont(new Font("Poppins", Font.BOLD, 18));
            contentPanel.add(appointmentsLabel);

            String[] columns = { "Date", "Time", "Doctor", "Status" };
            DefaultTableModel model = new DefaultTableModel(columns, 0);

            // Get appointments from doctor database and doctor names from doctor database
            String query = "SELECT a.appointment_date, a.appointment_time, a.doctor_id, a.status " +
                    "FROM appointments a " +
                    "WHERE a.patient_id = ? " +
                    "ORDER BY a.appointment_date DESC LIMIT 10";

            PreparedStatement pst = doctorDB.getConnection().prepareStatement(query);
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String doctorId = rs.getString("doctor_id");
                String doctorName = getDoctorName(doctorDB, doctorId);

                model.addRow(new Object[] {
                        rs.getString("appointment_date"),
                        rs.getString("appointment_time"),
                        doctorName,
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
            patientDB.closeConnection();
            doctorDB.closeConnection();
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

    private String getPatientName(PatientDB db) {
        try {
            PreparedStatement pst = db.getConnection().prepareStatement(
                    "SELECT full_name FROM patient_details WHERE patient_id = ?");
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();
            if (rs.next())
                return rs.getString("full_name");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Patient";
    }

    private String getDoctorName(DoctorDB db, String doctorId) {
        try {
            PreparedStatement pst = db.getConnection().prepareStatement(
                    "SELECT full_name FROM doctor_details WHERE doctor_id = ?");
            pst.setString(1, doctorId);
            ResultSet rs = pst.executeQuery();
            if (rs.next())
                return rs.getString("full_name");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Doctor";
    }

    private String[] getDoctorInfo(DoctorDB db, String doctorId) {
        try {
            PreparedStatement pst = db.getConnection().prepareStatement(
                    "SELECT full_name, specialization FROM doctor_details WHERE doctor_id = ?");
            pst.setString(1, doctorId);
            ResultSet rs = pst.executeQuery();
            if (rs.next())
                return new String[] { rs.getString("full_name"), rs.getString("specialization") };
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new String[] { "Doctor", "N/A" };
    }

    private String getTotalVisits(DoctorDB db) {
        try {
            PreparedStatement pst = db.getConnection().prepareStatement(
                    "SELECT COUNT(*) as count FROM appointments WHERE patient_id = ? AND status = 'Completed'");
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();
            if (rs.next())
                return String.valueOf(rs.getInt("count"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "0";
    }

    private String getUpcomingAppointments(DoctorDB db) {
        try {
            PreparedStatement pst = db.getConnection().prepareStatement(
                    "SELECT COUNT(*) as count FROM appointments WHERE patient_id = ? AND status = 'Scheduled' AND appointment_date >= date('now')");
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();
            if (rs.next())
                return String.valueOf(rs.getInt("count"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "0";
    }

    private String getMedicalRecordsCount(PatientDB db) {
        try {
            PreparedStatement pst = db.getConnection().prepareStatement(
                    "SELECT COUNT(*) as count FROM medical_records WHERE patient_id = ?");
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();
            if (rs.next())
                return String.valueOf(rs.getInt("count"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "0";
    }

    private void loadAppointmentsView() {
        JLabel titleLabel = new JLabel("My Appointments");
        titleLabel.setBounds(30, 20, 300, 35);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 28));
        contentPanel.add(titleLabel);

        DoctorDB doctorDB = new DoctorDB();

        try {
            // Action buttons
            JButton bookBtn = new JButton("Book Appointment");
            bookBtn.setBounds(340, 22, 180, 28);
            bookBtn.addActionListener(e -> openBookAppointmentDialog());
            contentPanel.add(bookBtn);

            JButton cancelBtn = new JButton("Cancel Selected");
            cancelBtn.setBounds(530, 22, 160, 28);
            cancelBtn.addActionListener(e -> cancelSelectedAppointment());
            contentPanel.add(cancelBtn);

            String[] columns = { "Date", "Time", "Doctor", "Specialization", "Reason", "Status" };
            DefaultTableModel model = new DefaultTableModel(columns, 0);

            // Get appointments from doctor database
            String query = "SELECT a.appointment_date, a.appointment_time, a.doctor_id, a.reason, a.status " +
                    "FROM appointments a " +
                    "WHERE a.patient_id = ? " +
                    "ORDER BY a.appointment_date DESC";

            PreparedStatement pst = doctorDB.getConnection().prepareStatement(query);
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String doctorId = rs.getString("doctor_id");
                String[] doctorInfo = getDoctorInfo(doctorDB, doctorId);

                model.addRow(new Object[] {
                        rs.getString("appointment_date"),
                        rs.getString("appointment_time"),
                        doctorInfo[0], // full_name
                        doctorInfo[1], // specialization
                        rs.getString("reason"),
                        rs.getString("status")
                });
            }

            JTable table = new JTable(model);
            table.setFont(new Font("Poppins", Font.PLAIN, 12));
            table.setRowHeight(30);
            table.getTableHeader().setFont(new Font("Poppins", Font.BOLD, 13));
            // store table reference for actions
            this.appointmentsTable = table;

            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBounds(30, 70, 770, 590);
            contentPanel.add(scrollPane);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            doctorDB.closeConnection();
        }
    }

    // Keep a reference for cancel action
    private JTable appointmentsTable;

    private void openBookAppointmentDialog() {
        try {
            PatientDB pdb = new PatientDB();
            DoctorDB ddb = new DoctorDB();

            // Build doctor list from patient DB references
            DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
            try (PreparedStatement ps = pdb.getConnection().prepareStatement(
                    "SELECT doctor_id, full_name, specialization FROM doctor_reference ORDER BY full_name")) {
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    String entry = rs.getString(1) + " - " + rs.getString(2) +
                            (rs.getString(3) != null ? " (" + rs.getString(3) + ")" : "");
                    model.addElement(entry);
                }
            }

            JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
            JComboBox<String> doctorCombo = new JComboBox<>(model);
            JTextField dateField = new JTextField(java.time.LocalDate.now().toString());
            JTextField timeField = new JTextField("10:00");
            JTextField reasonField = new JTextField();
            panel.add(new JLabel("Doctor:"));
            panel.add(doctorCombo);
            panel.add(new JLabel("Date (YYYY-MM-DD):"));
            panel.add(dateField);
            panel.add(new JLabel("Time (HH:MM):"));
            panel.add(timeField);
            panel.add(new JLabel("Reason:"));
            panel.add(reasonField);

            int res = JOptionPane.showConfirmDialog(contentPanel, panel, "Book Appointment",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (res != JOptionPane.OK_OPTION) {
                pdb.closeConnection();
                ddb.closeConnection();
                return;
            }

            if (doctorCombo.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(contentPanel, "Please select a doctor.");
                pdb.closeConnection();
                ddb.closeConnection();
                return;
            }

            String selected = doctorCombo.getSelectedItem().toString();
            String doctorId = selected.split(" - ")[0];
            String date = dateField.getText().trim();
            String time = timeField.getText().trim();
            String reason = reasonField.getText().trim();

            int confirm = JOptionPane.showConfirmDialog(contentPanel,
                    "Book appointment on " + date + " at " + time + "?", "Confirm Booking",
                    JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) {
                pdb.closeConnection();
                ddb.closeConnection();
                return;
            }

            // Ensure patient reference exists in doctor DB
            String patientName = null;
            try (PreparedStatement ps = pdb.getConnection().prepareStatement(
                    "SELECT full_name, age, gender, blood_group, phone FROM patient_details WHERE patient_id=?")) {
                ps.setString(1, loggedInUserName);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    patientName = rs.getString("full_name");
                    // upsert patient_reference minimally
                    try (PreparedStatement chk = ddb.getConnection().prepareStatement(
                            "SELECT 1 FROM patient_reference WHERE patient_id=?")) {
                        chk.setString(1, loggedInUserName);
                        ResultSet r2 = chk.executeQuery();
                        if (!r2.next()) {
                            try (PreparedStatement ins = ddb.getConnection().prepareStatement(
                                    "INSERT INTO patient_reference(patient_id, full_name, age, gender, blood_group, phone) VALUES(?,?,?,?,?,?)")) {
                                ins.setString(1, loggedInUserName);
                                ins.setString(2, patientName);
                                ins.setObject(3, rs.getObject("age"));
                                ins.setString(4, rs.getString("gender"));
                                ins.setString(5, rs.getString("blood_group"));
                                ins.setString(6, rs.getString("phone"));
                                ins.executeUpdate();
                            }
                        }
                    }
                }
            }

            // Insert appointment into doctor DB
            try (PreparedStatement ps = ddb.getConnection().prepareStatement(
                    "INSERT INTO appointments(patient_id, doctor_id, appointment_date, appointment_time, reason, status) VALUES(?,?,?,?,?, 'Scheduled')")) {
                ps.setString(1, loggedInUserName);
                ps.setString(2, doctorId);
                ps.setString(3, date);
                ps.setString(4, time);
                ps.setString(5, reason.isEmpty() ? "Checkup" : reason);
                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(contentPanel, "Appointment booked.");
            // reload
            contentPanel.removeAll();
            loadAppointmentsView();
            contentPanel.revalidate();
            contentPanel.repaint();

            pdb.closeConnection();
            ddb.closeConnection();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(contentPanel, "Error booking appointment: " + ex.getMessage());
        }
    }

    private void cancelSelectedAppointment() {
        if (appointmentsTable == null)
            return;
        int r = appointmentsTable.getSelectedRow();
        if (r == -1) {
            JOptionPane.showMessageDialog(contentPanel, "Select an appointment to cancel.");
            return;
        }
        // map through sorter if any
        int mr = appointmentsTable.convertRowIndexToModel(r);
        String date = String.valueOf(appointmentsTable.getModel().getValueAt(mr, 0));
        String time = String.valueOf(appointmentsTable.getModel().getValueAt(mr, 1));
        String doctorName = String.valueOf(appointmentsTable.getModel().getValueAt(mr, 2));
        String status = String.valueOf(appointmentsTable.getModel().getValueAt(mr, 5));
        if (!"Scheduled".equalsIgnoreCase(status)) {
            JOptionPane.showMessageDialog(contentPanel, "Only scheduled appointments can be cancelled.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(contentPanel,
                "Cancel the selected appointment?", "Confirm Cancel", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION)
            return;

        try {
            DoctorDB ddb = new DoctorDB();
            // Lookup doctor_id by name
            String doctorId = null;
            try (PreparedStatement ps = ddb.getConnection().prepareStatement(
                    "SELECT doctor_id FROM doctor_details WHERE full_name=? LIMIT 1")) {
                ps.setString(1, doctorName);
                ResultSet rs = ps.executeQuery();
                if (rs.next())
                    doctorId = rs.getString(1);
            }
            if (doctorId == null) {
                ddb.closeConnection();
                return;
            }

            try (PreparedStatement ps = ddb.getConnection().prepareStatement(
                    "UPDATE appointments SET status='Cancelled' WHERE doctor_id=? AND patient_id=? AND appointment_date=? AND appointment_time=? AND status='Scheduled'")) {
                ps.setString(1, doctorId);
                ps.setString(2, loggedInUserName);
                ps.setString(3, date);
                ps.setString(4, time);
                ps.executeUpdate();
            }
            ddb.closeConnection();

            JOptionPane.showMessageDialog(contentPanel, "Appointment cancelled.");
            // reload
            contentPanel.removeAll();
            loadAppointmentsView();
            contentPanel.revalidate();
            contentPanel.repaint();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void loadMedicalRecordsView() {
        JLabel titleLabel = new JLabel("Medical Records");
        titleLabel.setBounds(30, 20, 300, 35);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 28));
        contentPanel.add(titleLabel);

        PatientDB patientDB = new PatientDB();
        DoctorDB doctorDB = new DoctorDB();

        try {
            String[] columns = { "Visit Date", "Doctor", "Diagnosis", "View Details" };
            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return column == 3;
                }
            };

            // Get medical records from patient database
            String query = "SELECT m.record_id, m.visit_date, m.doctor_id, m.diagnosis " +
                    "FROM medical_records m " +
                    "WHERE m.patient_id = ? " +
                    "ORDER BY m.visit_date DESC";

            PreparedStatement pst = patientDB.getConnection().prepareStatement(query);
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String doctorId = rs.getString("doctor_id");
                String doctorName = getDoctorName(doctorDB, doctorId);

                model.addRow(new Object[] {
                        rs.getString("visit_date"),
                        doctorName,
                        rs.getString("diagnosis"),
                        "View"
                });
            }

            JTable table = new JTable(model);
            table.setFont(new Font("Poppins", Font.PLAIN, 12));
            table.setRowHeight(30);
            table.getTableHeader().setFont(new Font("Poppins", Font.BOLD, 13));

            // Add mouse listener for viewing details
            table.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent evt) {
                    int row = table.rowAtPoint(evt.getPoint());
                    int col = table.columnAtPoint(evt.getPoint());
                    if (col == 3) {
                        showMedicalRecordDetails(row);
                    }
                }
            });

            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBounds(30, 70, 770, 590);
            contentPanel.add(scrollPane);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            patientDB.closeConnection();
            doctorDB.closeConnection();
        }
    }

    private void showMedicalRecordDetails(int row) {
        PatientDB patientDB = new PatientDB();
        DoctorDB doctorDB = new DoctorDB();

        try {
            // First get the record_id for the specific row
            String recordQuery = "SELECT record_id, doctor_id FROM medical_records " +
                    "WHERE patient_id = ? " +
                    "ORDER BY visit_date DESC LIMIT 1 OFFSET ?";

            PreparedStatement pstRecord = patientDB.getConnection().prepareStatement(recordQuery);
            pstRecord.setString(1, loggedInUserName);
            pstRecord.setInt(2, row);
            ResultSet rsRecord = pstRecord.executeQuery();

            if (rsRecord.next()) {
                String doctorId = rsRecord.getString("doctor_id");

                // Get medical record details
                String detailsQuery = "SELECT * FROM medical_records WHERE record_id = ?";
                PreparedStatement pstDetails = patientDB.getConnection().prepareStatement(detailsQuery);
                pstDetails.setInt(1, rsRecord.getInt("record_id"));
                ResultSet rsDetails = pstDetails.executeQuery();

                // Get doctor info
                String[] doctorInfo = getDoctorInfo(doctorDB, doctorId);

                if (rsDetails.next()) {
                    StringBuilder details = new StringBuilder();
                    details.append("Visit Date: ").append(rsDetails.getString("visit_date")).append("\n\n");
                    details.append("Doctor: ").append(doctorInfo[0]).append("\n");
                    details.append("Specialization: ").append(doctorInfo[1]).append("\n\n");
                    details.append("Diagnosis: ").append(rsDetails.getString("diagnosis")).append("\n\n");
                    details.append("Symptoms: ").append(rsDetails.getString("symptoms")).append("\n\n");
                    details.append("Treatment: ").append(rsDetails.getString("treatment")).append("\n\n");
                    details.append("Prescription: ").append(rsDetails.getString("prescription")).append("\n\n");
                    details.append("Vitals:\n");
                    details.append("  Blood Pressure: ").append(rsDetails.getString("blood_pressure")).append("\n");
                    details.append("  Temperature: ").append(rsDetails.getString("temperature")).append("°F\n\n");
                    details.append("Notes: ").append(rsDetails.getString("notes"));

                    JTextArea textArea = new JTextArea(details.toString());
                    textArea.setFont(new Font("Poppins", Font.PLAIN, 13));
                    textArea.setEditable(false);
                    textArea.setLineWrap(true);
                    textArea.setWrapStyleWord(true);

                    JScrollPane scrollPane = new JScrollPane(textArea);
                    scrollPane.setPreferredSize(new Dimension(600, 400));

                    JOptionPane.showMessageDialog(this, scrollPane, "Medical Record Details",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            patientDB.closeConnection();
            doctorDB.closeConnection();
        }
    }

    private void loadProfileView() {
        JLabel titleLabel = new JLabel("My Profile");
        titleLabel.setBounds(30, 20, 300, 35);
        titleLabel.setFont(new Font("Poppins", Font.BOLD, 28));
        contentPanel.add(titleLabel);

        PatientDB patientDB = new PatientDB();

        try {
            String query = "SELECT * FROM patient_details WHERE patient_id = ?";
            PreparedStatement pst = patientDB.getConnection().prepareStatement(query);
            pst.setString(1, loggedInUserName);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JPanel profileCard = new JPanel();
                profileCard.setLayout(null);
                profileCard.setBackground(new Color(248, 249, 250));
                profileCard.setBounds(30, 80, 770, 580);
                profileCard.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true));
                contentPanel.add(profileCard);

                int yPos = 30;
                addProfileField(profileCard, "Patient ID:", rs.getString("patient_id"), yPos);
                yPos += 60;
                addProfileField(profileCard, "Full Name:", rs.getString("full_name"), yPos);
                yPos += 60;
                addProfileField(profileCard, "Date of Birth:", rs.getString("date_of_birth"), yPos);
                yPos += 60;
                addProfileField(profileCard, "Age:", rs.getString("age") + " years", yPos);
                yPos += 60;
                addProfileField(profileCard, "Gender:", rs.getString("gender"), yPos);
                yPos += 60;
                addProfileField(profileCard, "Blood Group:", rs.getString("blood_group"), yPos);
                yPos += 60;
                addProfileField(profileCard, "Phone:", rs.getString("phone"), yPos);
                yPos += 60;
                addProfileField(profileCard, "Email:", rs.getString("email"), yPos);
                yPos += 60;
                addProfileField(profileCard, "Emergency Contact:", rs.getString("emergency_contact"), yPos);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            patientDB.closeConnection();
        }
    }

    private void addProfileField(JPanel panel, String label, String value, int y) {
        JLabel labelComponent = new JLabel(label);
        labelComponent.setBounds(50, y, 200, 25);
        labelComponent.setFont(new Font("Poppins", Font.BOLD, 15));
        panel.add(labelComponent);

        JLabel valueComponent = new JLabel(value);
        valueComponent.setBounds(300, y, 400, 25);
        valueComponent.setFont(new Font("Poppins", Font.PLAIN, 15));
        panel.add(valueComponent);
    }
}