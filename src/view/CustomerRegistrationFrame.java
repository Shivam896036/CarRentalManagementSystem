package view;

import config.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class CustomerRegistrationFrame extends JFrame {

    JTextField txtName, txtEmail, txtPhone;
    JPasswordField txtPassword;

    JButton btnRegister, btnBack;

    JPanel formPanel;

    public CustomerRegistrationFrame() {

        setTitle("Customer Registration - Car Rental System");

        // ========== FULL SCREEN ==========
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        // ========== BACKGROUND ==========
        getContentPane().setBackground(new Color(235, 240, 245));

        // ========== CENTER CARD PANEL ==========
        formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setPreferredSize(new Dimension(500, 520));
        formPanel.setBackground(Color.WHITE);

        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // ================= TITLE =================
        JLabel title = new JLabel("Customer Registration", SwingConstants.CENTER);
        title.setBounds(50, 10, 400, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(33, 37, 41));
        formPanel.add(title);

        // ================= NAME =================
        addLabel("Full Name", 70);
        txtName = addField(95);

        // ================= EMAIL =================
        addLabel("Email", 145);
        txtEmail = addField(170);

        // ================= PHONE =================
        addLabel("Phone", 220);
        txtPhone = addField(245);

        // ================= PASSWORD =================
        addLabel("Password", 295);
        txtPassword = new JPasswordField();
        txtPassword.setBounds(60, 320, 380, 35);
        styleField(txtPassword);
        formPanel.add(txtPassword);

        // ================= REGISTER BUTTON =================
        btnRegister = new JButton("REGISTER");
        btnRegister.setBounds(60, 380, 180, 40);
        btnRegister.setBackground(new Color(25, 135, 84));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegister.setFocusPainted(false);
        formPanel.add(btnRegister);

        // ================= BACK BUTTON =================
        btnBack = new JButton("BACK");
        btnBack.setBounds(260, 380, 180, 40);
        btnBack.setBackground(new Color(108, 117, 125));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnBack.setFocusPainted(false);
        formPanel.add(btnBack);

        // ========== ADD PANEL TO FRAME ==========
        add(formPanel);

        // ================= ACTIONS =================
        btnRegister.addActionListener(e -> registerCustomer());

        btnBack.addActionListener(e -> {
            dispose();
            new CustomerLoginFrame();
        });

        setVisible(true);
    }

    // ================= HELPERS =================
    private void addLabel(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(60, y, 200, 20);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(label);
    }

    private JTextField addField(int y) {
        JTextField field = new JTextField();
        field.setBounds(60, y, 380, 35);
        styleField(field);
        formPanel.add(field);
        return field;
    }

    private void styleField(JComponent field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
    }

    // ================= REGISTER LOGIC =================
    private void registerCustomer() {

        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Fill All Fields!");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement check =
                    con.prepareStatement("SELECT * FROM Customer WHERE email=?");
            check.setString(1, email);

            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Email Already Registered!");
                return;
            }

            PreparedStatement ps =
                    con.prepareStatement(
                            "INSERT INTO Customer(name, email, phone, password) VALUES(?,?,?,?)"
                    );

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, password);

            int result = ps.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Registration Successful ✅");
                dispose();
                new CustomerLoginFrame();
            } else {
                JOptionPane.showMessageDialog(this, "Registration Failed ❌");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error!");
        }
    }

    public static void main(String[] args) {
        new CustomerRegistrationFrame();
    }
}