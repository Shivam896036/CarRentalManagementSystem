package view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import config.DBConnection;
import model.LoggedInUser;

public class LoginFrame extends JFrame {

    JTextField txtUsername; // Isme Customer apni Email ya Admin username daalega
    JPasswordField txtPassword;
    JComboBox<String> comboRole; // Role selection dropdown
    JButton btnLogin, btnExit, btnRegister; // Register button sirf customer ke liye dikhayenge
    JCheckBox showPassword;

    public LoginFrame() {

        setTitle("Login - Car Rental System");

        // FULL SCREEN
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // ================= LEFT PANEL =================
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(15, 23, 42));
        leftPanel.setLayout(null);

        JLabel logo = new JLabel("🚘");
        logo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 100));
        logo.setBounds(280, 120, 150, 120);
        logo.setForeground(Color.WHITE);
        leftPanel.add(logo);

        JLabel title = new JLabel("CAR RENTAL");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 48));
        title.setBounds(170, 260, 500, 60);
        leftPanel.add(title);

        JLabel title2 = new JLabel("SYSTEM PORTAL");
        title2.setForeground(new Color(96, 165, 250));
        title2.setFont(new Font("SansSerif", Font.BOLD, 42));
        title2.setBounds(180, 330, 400, 50);
        leftPanel.add(title2);

        JLabel desc = new JLabel(
                "<html><center>Manage & Book Cars easily<br>"
                + "Secure • Fast • Modern</center></html>");
        desc.setForeground(Color.LIGHT_GRAY);
        desc.setFont(new Font("Arial", Font.PLAIN, 24));
        desc.setBounds(150, 430, 450, 80);
        leftPanel.add(desc);

        // ================= RIGHT PANEL =================
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(248, 250, 252));
        rightPanel.setLayout(null);

        JPanel loginCard = new JPanel();
        loginCard.setLayout(null);
        loginCard.setBackground(Color.WHITE);
        loginCard.setBounds(220, 90, 450, 580); // Height thodi badhai hai component ke liye

        loginCard.setBorder(new CompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(20, 20, 20, 20)));
        rightPanel.add(loginCard);

        JLabel loginTitle = new JLabel("Welcome Login");
        loginTitle.setFont(new Font("SansSerif", Font.BOLD, 36));
        loginTitle.setBounds(100, 20, 280, 40);
        loginCard.add(loginTitle);

        JLabel loginSub = new JLabel("Select role and enter credentials");
        loginSub.setForeground(Color.GRAY);
        loginSub.setFont(new Font("Arial", Font.PLAIN, 16));
        loginSub.setBounds(115, 65, 250, 20);
        loginCard.add(loginSub);

        // ROLE SELECTION DROPDOWN
        JLabel roleLabel = new JLabel("Select Role");
        roleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        roleLabel.setBounds(50, 110, 150, 25);
        loginCard.add(roleLabel);

        comboRole = new JComboBox<>(new String[]{"Customer", "Admin"});
        comboRole.setBounds(50, 140, 340, 45);
        comboRole.setFont(new Font("Arial", Font.PLAIN, 16));
        comboRole.setBackground(Color.WHITE);
        loginCard.add(comboRole);

        // USERNAME / EMAIL LABEL
        JLabel userLabel = new JLabel("Username / Email");
        userLabel.setFont(new Font("Arial", Font.BOLD, 16));
        userLabel.setBounds(50, 200, 150, 25);
        loginCard.add(userLabel);

        txtUsername = new JTextField();
        txtUsername.setBounds(50, 230, 340, 45);
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 17));
        txtUsername.setBorder(new LineBorder(new Color(200, 200, 200), 2, true));
        loginCard.add(txtUsername);

        // PASSWORD
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Arial", Font.BOLD, 16));
        passLabel.setBounds(50, 290, 150, 25);
        loginCard.add(passLabel);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(50, 320, 340, 45);
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 17));
        txtPassword.setBorder(new LineBorder(new Color(200, 200, 200), 2, true));
        loginCard.add(txtPassword);

        // SHOW PASSWORD
        showPassword = new JCheckBox("Show Password");
        showPassword.setBackground(Color.WHITE);
        showPassword.setFont(new Font("Arial", Font.PLAIN, 15));
        showPassword.setBounds(50, 375, 180, 25);
        showPassword.addActionListener(e -> {
            if (showPassword.isSelected()) {
                txtPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar('•');
            }
        });
        loginCard.add(showPassword);

        // LOGIN BUTTON
        btnLogin = new JButton("LOGIN");
        btnLogin.setBounds(50, 415, 340, 45);
        btnLogin.setBackground(new Color(37, 99, 235));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 18));
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginCard.add(btnLogin);

        // NEW REGISTER BUTTON (For new customers)
        btnRegister = new JButton("Don't have an account? Register Here");
        btnRegister.setBounds(50, 470, 340, 30);
        btnRegister.setForeground(new Color(37, 99, 235));
        btnRegister.setFont(new Font("Arial", Font.PLAIN, 14));
        btnRegister.setContentAreaFilled(false);
        btnRegister.setBorderPainted(false);
        btnRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginCard.add(btnRegister);

        // EXIT BUTTON
        btnExit = new JButton("EXIT");
        btnExit.setBounds(50, 515, 340, 40);
        btnExit.setBackground(new Color(239, 68, 68));
        btnExit.setForeground(Color.WHITE);
        btnExit.setFont(new Font("Arial", Font.BOLD, 16));
        btnExit.setFocusPainted(false);
        loginCard.add(btnExit);

        // Dropdown ke change hone par Register button show/hide hoga
        comboRole.addActionListener(e -> {
            if (comboRole.getSelectedItem().toString().equals("Admin")) {
                btnRegister.setVisible(false);
            } else {
                btnRegister.setVisible(true);
            }
        });

        // ================= LOGIN LOGIC (COMBINED) =================
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String inputUser = txtUsername.getText().trim();
                String password = String.valueOf(txtPassword.getPassword());
                String selectedRole = comboRole.getSelectedItem().toString();

                if (inputUser.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all fields!", "Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (selectedRole.equals("Admin")) {
                    // ADMIN LOGIN LOGIC
                    if (inputUser.equals("admin") && password.equals("1234")) {
                        JOptionPane.showMessageDialog(null, "Welcome Admin!", "Login Successful", JOptionPane.INFORMATION_MESSAGE);
                        dispose();
                        new DashboardFrame();
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid Admin Credentials", "Login Failed", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    // CUSTOMER LOGIN LOGIC FROM DATABASE
                    try (Connection con = DBConnection.getConnection()) {
                        String sql = "SELECT * FROM Customer WHERE email=? AND password=?";
                        PreparedStatement ps = con.prepareStatement(sql);
                        ps.setString(1, inputUser);
                        ps.setString(2, password);

                        ResultSet rs = ps.executeQuery();
                        if (rs.next()) {
                            LoggedInUser.customerId = rs.getInt("customer_id");
                            LoggedInUser.customerName = rs.getString("name");

                            JOptionPane.showMessageDialog(null, "Login Successful 🚗✨", "Welcome", JOptionPane.INFORMATION_MESSAGE);
                            dispose();
                            new AvailableCarsFrame();
                        } else {
                            JOptionPane.showMessageDialog(null, "Invalid Email or Password", "Login Failed", JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(null, "Database Error!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        // REGISTER BUTTON ACTION
        btnRegister.addActionListener(e -> {
            dispose();
            new CustomerRegistrationFrame();
        });

        btnExit.addActionListener(e -> System.exit(0));

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);
        add(mainPanel);

        setVisible(true);
    }
}