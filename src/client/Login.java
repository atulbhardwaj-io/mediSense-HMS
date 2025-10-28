package client;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField textField;
    JPasswordField passwordField;
    JRadioButton adminRadioButton, doctorRadioButton, patientRadioButton;
    JButton loginButton;

    Login() {

        // Login Card
        JPanel loginCard = getJPanel();
        loginCard.setLayout(null);
        loginCard.setBackground(Color.WHITE);
        loginCard.setOpaque(false);
        add(loginCard);

        // Logo
        ImageIcon originalIcon = new ImageIcon("assets/logo.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
        ImageIcon logoIcon = new ImageIcon(scaledImage);
        JLabel logoLabel = new JLabel(logoIcon);
        logoLabel.setBounds(50, -30, 300, 200);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        loginCard.add(logoLabel);

        // Username Label
        JLabel nameLabel = new JLabel("Username");
        nameLabel.setBounds(50, 150, 300, 30);
        nameLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        loginCard.add(nameLabel);

        textField = new JTextField();
        textField.setBounds(50, 180, 300, 30);
        textField.setFont(new Font("Poppins", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        textField.setOpaque(false);
        loginCard.add(textField);

        // Password Label
        JLabel password = new JLabel("Password");
        password.setBounds(50, 230, 300, 30);
        password.setFont(new Font("Poppins", Font.BOLD, 16));
        loginCard.add(password);

        passwordField = new JPasswordField();
        passwordField.setBounds(50, 260, 300, 30);
        passwordField.setFont(new Font("Poppins", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        passwordField.setOpaque(false);
        loginCard.add(passwordField);

        // Options Label - Radio Buttons
        JLabel optionsLabel = new JLabel("Login as");
        optionsLabel.setBounds(50, 310, 300, 30);
        optionsLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        loginCard.add(optionsLabel);

        adminRadioButton = new JRadioButton("Admin");
        adminRadioButton.setBounds(43, 340, 100, 30);
        adminRadioButton.setFont(new Font("Poppins", Font.PLAIN, 14));
        adminRadioButton.setBackground(Color.WHITE);
        loginCard.add(adminRadioButton);

        doctorRadioButton = new JRadioButton("Doctor");
        doctorRadioButton.setBounds(150, 340, 100, 30);
        doctorRadioButton.setFont(new Font("Poppins", Font.PLAIN, 14));
        doctorRadioButton.setBackground(Color.WHITE);
        loginCard.add(doctorRadioButton);

        patientRadioButton = new JRadioButton("Patient");
        patientRadioButton.setBounds(250, 340, 100, 30);
        patientRadioButton.setFont(new Font("Poppins", Font.PLAIN, 14));
        patientRadioButton.setBackground(Color.WHITE);
        loginCard.add(patientRadioButton);

        ButtonGroup roleGroup = new ButtonGroup();
        roleGroup.add(adminRadioButton);
        roleGroup.add(doctorRadioButton);
        roleGroup.add(patientRadioButton);

        loginButton = new JButton("Login") {
            private boolean hover = false;
            private boolean pressed = false;

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int shadowOffset = pressed ? 2 : (hover ? 6 : 10);

                g2.setColor(new Color(0, 0, 0, 50));
                g2.fillRoundRect(shadowOffset, shadowOffset, getWidth() - shadowOffset * 2,
                        getHeight() - shadowOffset * 2, 20, 20);

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

                g2.setColor(Color.GRAY);
                g2.setStroke(new BasicStroke(0.5f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

                g2.dispose();

                super.paintComponent(g);
            }

            {
                addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseEntered(java.awt.event.MouseEvent e) {
                        hover = true;
                        repaint();
                    }

                    @Override
                    public void mouseExited(java.awt.event.MouseEvent e) {
                        hover = false;
                        pressed = false;
                        repaint();
                    }

                    @Override
                    public void mousePressed(java.awt.event.MouseEvent e) {
                        pressed = true;
                        repaint();
                    }

                    @Override
                    public void mouseReleased(java.awt.event.MouseEvent e) {
                        pressed = false;
                        repaint();
                    }
                });
            }
        };

        loginButton.setBounds(50, 400, 300, 40);
        loginButton.setFont(new Font("Poppins", Font.BOLD, 16));
        loginButton.setBackground(new Color(0, 123, 255));
        loginButton.setForeground(Color.BLACK);
        loginButton.setFocusPainted(false);
        loginButton.addActionListener(this);
        loginButton.setContentAreaFilled(false);

        loginCard.add(loginButton);
        setSize(1080, 720);
        setLayout(null);
        setVisible(true);
        setLocation(200, 100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private JPanel getJPanel() {
        JPanel loginCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(new Color(0, 0, 0, 50));
                g2.fillRoundRect(5, 5, getWidth() - 10, getHeight() - 10, 30, 30);

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth() - 10, getHeight() - 10, 30, 30);

                g2.dispose();
            }
        };

        loginCard.setBounds(340, 100, 400, 500);
        return loginCard;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String username = textField.getText();
            String password = new String(passwordField.getPassword());
            String role = null;

            if (adminRadioButton.isSelected())
                role = "Admin";
            else if (doctorRadioButton.isSelected())
                role = "Doctor";
            else if (patientRadioButton.isSelected())
                role = "Patient";

            if (role == null) {
                JOptionPane.showMessageDialog(this, "Please select a role to login.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both username and password.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            loginDB db = new loginDB();
            String authenticatedRole = db.authenticateUser(username, password, role);

            if (authenticatedRole != null) {
                // Clear the login panel
                this.getContentPane().removeAll();

                // Create dashboard with user details and reference to this frame
                JPanel dashboardPanel;
                switch (role) {
                    case "Admin":
                        dashboardPanel = new adminDashboard(username, role, this);
                        break;
                    case "Doctor":
                        dashboardPanel = new doctorDashboard(username, role, this);
                        break;
                    case "Patient":
                        dashboardPanel = new patientDashboard(username, role, this);
                        break;
                    default:
                        throw new IllegalStateException("Unexpected role: " + role);
                }

                this.add(dashboardPanel);
                this.revalidate();
                this.repaint();

            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials or role. Please try again.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // Method to show login screen again (called from dashboard on logout)
    public void showLoginScreen() {
        this.getContentPane().removeAll();

        JPanel loginCard = getJPanel();
        loginCard.setLayout(null);
        loginCard.setBackground(Color.WHITE);
        loginCard.setOpaque(false);

        // Recreate all login components
        ImageIcon originalIcon = new ImageIcon("assets/logo.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
        ImageIcon logoIcon = new ImageIcon(scaledImage);
        JLabel logoLabel = new JLabel(logoIcon);
        logoLabel.setBounds(50, -30, 300, 200);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        loginCard.add(logoLabel);

        JLabel nameLabel = new JLabel("Username");
        nameLabel.setBounds(50, 150, 300, 30);
        nameLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        loginCard.add(nameLabel);

        textField = new JTextField();
        textField.setBounds(50, 180, 300, 30);
        textField.setFont(new Font("Poppins", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        textField.setOpaque(false);
        loginCard.add(textField);

        JLabel password = new JLabel("Password");
        password.setBounds(50, 230, 300, 30);
        password.setFont(new Font("Poppins", Font.BOLD, 16));
        loginCard.add(password);

        passwordField = new JPasswordField();
        passwordField.setBounds(50, 260, 300, 30);
        passwordField.setFont(new Font("Poppins", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.GRAY));
        passwordField.setOpaque(false);
        loginCard.add(passwordField);

        JLabel optionsLabel = new JLabel("Login as");
        optionsLabel.setBounds(50, 310, 300, 30);
        optionsLabel.setFont(new Font("Poppins", Font.BOLD, 16));
        loginCard.add(optionsLabel);

        adminRadioButton = new JRadioButton("Admin");
        adminRadioButton.setBounds(43, 340, 100, 30);
        adminRadioButton.setFont(new Font("Poppins", Font.PLAIN, 14));
        adminRadioButton.setBackground(Color.WHITE);
        loginCard.add(adminRadioButton);

        doctorRadioButton = new JRadioButton("Doctor");
        doctorRadioButton.setBounds(150, 340, 100, 30);
        doctorRadioButton.setFont(new Font("Poppins", Font.PLAIN, 14));
        doctorRadioButton.setBackground(Color.WHITE);
        loginCard.add(doctorRadioButton);

        patientRadioButton = new JRadioButton("Patient");
        patientRadioButton.setBounds(250, 340, 100, 30);
        patientRadioButton.setFont(new Font("Poppins", Font.PLAIN, 14));
        patientRadioButton.setBackground(Color.WHITE);
        loginCard.add(patientRadioButton);

        ButtonGroup roleGroup = new ButtonGroup();
        roleGroup.add(adminRadioButton);
        roleGroup.add(doctorRadioButton);
        roleGroup.add(patientRadioButton);

        loginButton = new JButton("Login") {
            private boolean hover = false;
            private boolean pressed = false;

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int shadowOffset = pressed ? 2 : (hover ? 6 : 10);

                g2.setColor(new Color(0, 0, 0, 50));
                g2.fillRoundRect(shadowOffset, shadowOffset, getWidth() - shadowOffset * 2,
                        getHeight() - shadowOffset * 2, 20, 20);

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

                g2.setColor(Color.GRAY);
                g2.setStroke(new BasicStroke(0.5f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

                g2.dispose();

                super.paintComponent(g);
            }

            {
                addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseEntered(java.awt.event.MouseEvent e) {
                        hover = true;
                        repaint();
                    }

                    @Override
                    public void mouseExited(java.awt.event.MouseEvent e) {
                        hover = false;
                        pressed = false;
                        repaint();
                    }

                    @Override
                    public void mousePressed(java.awt.event.MouseEvent e) {
                        pressed = true;
                        repaint();
                    }

                    @Override
                    public void mouseReleased(java.awt.event.MouseEvent e) {
                        pressed = false;
                        repaint();
                    }
                });
            }
        };

        loginButton.setBounds(50, 400, 300, 40);
        loginButton.setFont(new Font("Poppins", Font.BOLD, 16));
        loginButton.setBackground(new Color(0, 123, 255));
        loginButton.setForeground(Color.BLACK);
        loginButton.setFocusPainted(false);
        loginButton.addActionListener(this);
        loginButton.setContentAreaFilled(false);

        loginCard.add(loginButton);

        this.add(loginCard);
        this.revalidate();
        this.repaint();
    }

    public static void main(String[] args) {
        // Seed example data on startup (idempotent)
        try {
            DataSeeder.seedAll();
        } catch (Exception e) {
            e.printStackTrace();
        }
        new Login();
    }

    // Simple change password utility. role is one of Admin/Doctor/Patient
    public static void changePassword(Component parent, String userId, String role) {
        JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
        JPasswordField oldPass = new JPasswordField();
        JPasswordField newPass = new JPasswordField();
        JPasswordField confirmPass = new JPasswordField();
        panel.add(new JLabel("Current Password:"));
        panel.add(oldPass);
        panel.add(new JLabel("New Password:"));
        panel.add(newPass);
        panel.add(new JLabel("Confirm New Password:"));
        panel.add(confirmPass);

        int res = JOptionPane.showConfirmDialog(parent, panel, "Change Password",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (res != JOptionPane.OK_OPTION)
            return;

        String oldP = new String(oldPass.getPassword());
        String newP = new String(newPass.getPassword());
        String confP = new String(confirmPass.getPassword());
        if (newP.isEmpty() || !newP.equals(confP)) {
            JOptionPane.showMessageDialog(parent, "Passwords do not match or are empty.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String dbUrl = role.equals("Admin") ? "jdbc:sqlite:src/server/admin.db"
                    : role.equals("Doctor") ? "jdbc:sqlite:src/server/doctor.db" : "jdbc:sqlite:src/server/patient.db";
            Class.forName("org.sqlite.JDBC");
            try (java.sql.Connection con = java.sql.DriverManager.getConnection(dbUrl)) {
                SchemaInitializer.enableForeignKeys(con);
                String check = "SELECT 1 FROM login WHERE id=? AND pass=?";
                try (java.sql.PreparedStatement ps = con.prepareStatement(check)) {
                    ps.setString(1, userId);
                    ps.setString(2, oldP);
                    try (java.sql.ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            JOptionPane.showMessageDialog(parent, "Current password is incorrect.", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }
                try (java.sql.PreparedStatement ps = con
                        .prepareStatement("UPDATE login SET pass=? WHERE id=?")) {
                    ps.setString(1, newP);
                    ps.setString(2, userId);
                    ps.executeUpdate();
                }
            }
            JOptionPane.showMessageDialog(parent, "Password updated successfully.", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(parent, "Error updating password: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}