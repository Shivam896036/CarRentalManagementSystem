package view;

import dao.CustomerDAO;
import model.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ManageCustomersFrame extends JFrame {

    private JTextField txtName, txtEmail, txtPhone, txtPassword;
    private JTable customerTable;
    private DefaultTableModel tableModel;
    private JButton btnAdd, btnUpdate, btnDelete, btnBack;
    private int selectedCustomerId = -1;

    public ManageCustomersFrame() {
        setTitle("Manage Customers - Car Rental System");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 247, 250));

        // Header Title
        JLabel lblHeader = new JLabel("Manage Customers 👥");
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblHeader.setBounds(40, 20, 400, 40);
        add(lblHeader);

        // Left Panel: Form
        JPanel formPanel = new JPanel();
        formPanel.setBounds(40, 80, 350, 480);
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(230, 235, 240)));
        formPanel.setLayout(null);
        add(formPanel);

        JLabel lblName = new JLabel("Customer Name");
        lblName.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblName.setBounds(25, 20, 150, 25);
        formPanel.add(lblName);

        txtName = new JTextField();
        txtName.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtName.setBounds(25, 45, 300, 35);
        formPanel.add(txtName);

        JLabel lblEmail = new JLabel("Email Address");
        lblEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblEmail.setBounds(25, 100, 150, 25);
        formPanel.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtEmail.setBounds(25, 125, 300, 35);
        formPanel.add(txtEmail);

        JLabel lblPhone = new JLabel("Phone Number");
        lblPhone.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblPhone.setBounds(25, 180, 150, 25);
        formPanel.add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPhone.setBounds(25, 205, 300, 35);
        formPanel.add(txtPhone);

        JLabel lblPassword = new JLabel("Account Password");
        lblPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblPassword.setBounds(25, 260, 150, 25);
        formPanel.add(lblPassword);

        txtPassword = new JTextField(); // Textfield use kiya hai taaki viewing me aasaani ho
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.setBounds(25, 285, 300, 35);
        formPanel.add(txtPassword);

        // Buttons
        btnAdd = new JButton("Add Customer");
        styleButton(btnAdd, new Color(43, 108, 176));
        btnAdd.setBounds(25, 380, 140, 40);
        formPanel.add(btnAdd);

        btnUpdate = new JButton("Update");
        styleButton(btnUpdate, new Color(49, 151, 149));
        btnUpdate.setBounds(185, 380, 140, 40);
        formPanel.add(btnUpdate);

        // Right Panel: Table
        String[] columns = {"ID", "Name", "Email", "Phone", "Password"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        customerTable = new JTable(tableModel);
        customerTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        customerTable.setRowHeight(30);
        customerTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        customerTable.getTableHeader().setBackground(new Color(20, 33, 61));
        customerTable.getTableHeader().setForeground(Color.WHITE);
        customerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(customerTable);
        scrollPane.setBounds(420, 80, 630, 420);
        add(scrollPane);

        btnDelete = new JButton("Delete Customer");
        styleButton(btnDelete, new Color(229, 62, 62));
        btnDelete.setBounds(420, 520, 180, 40);
        add(btnDelete);

        btnBack = new JButton("Back to Dashboard");
        styleButton(btnBack, new Color(74, 85, 104));
        btnBack.setBounds(870, 520, 180, 40);
        add(btnBack);

        // Logic Actions
        refreshTable();

        // Add
        btnAdd.addActionListener(e -> {
            if (validateForm()) {
                Customer c = new Customer(0, txtName.getText().trim(), txtEmail.getText().trim(), txtPhone.getText().trim(), txtPassword.getText().trim());
                if (CustomerDAO.addCustomer(c)) {
                    JOptionPane.showMessageDialog(this, "Customer added successfully! 🎉");
                    clearForm();
                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add customer.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Table Selection
        customerTable.getSelectionModel().addListSelectionListener(e -> {
            int row = customerTable.getSelectedRow();
            if (row != -1) {
                selectedCustomerId = (int) tableModel.getValueAt(row, 0);
                txtName.setText((String) tableModel.getValueAt(row, 1));
                txtEmail.setText((String) tableModel.getValueAt(row, 2));
                txtPhone.setText((String) tableModel.getValueAt(row, 3));
                txtPassword.setText((String) tableModel.getValueAt(row, 4));
            }
        });

        // Update
        btnUpdate.addActionListener(e -> {
            if (selectedCustomerId == -1) {
                JOptionPane.showMessageDialog(this, "Table se koi customer select karo!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (validateForm()) {
                Customer c = new Customer(selectedCustomerId, txtName.getText().trim(), txtEmail.getText().trim(), txtPhone.getText().trim(), txtPassword.getText().trim());
                if (CustomerDAO.updateCustomer(c)) {
                    JOptionPane.showMessageDialog(this, "Customer data updated! 🛠️");
                    clearForm();
                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(this, "Update failed.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Delete
        btnDelete.addActionListener(e -> {
            if (selectedCustomerId == -1) {
                JOptionPane.showMessageDialog(this, "Pehle customer select karo!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this, "Kya aap is customer ko remove karna chahte hain?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (CustomerDAO.deleteCustomer(selectedCustomerId)) {
                    JOptionPane.showMessageDialog(this, "Customer deleted! ❌");
                    clearForm();
                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(this, "Delete failed.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnBack.addActionListener(e -> dispose());
        setVisible(true);
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Customer> list = CustomerDAO.getAllCustomers();
        for (Customer c : list) {
            tableModel.addRow(new Object[]{c.getCustomerId(), c.getName(), c.getEmail(), c.getPhone(), c.getPassword()});
        }
    }

    private boolean validateForm() {
        if (txtName.getText().trim().isEmpty() || txtEmail.getText().trim().isEmpty() ||
                txtPhone.getText().trim().isEmpty() || txtPassword.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Saare fields bharna zaroori hai!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void clearForm() {
        txtName.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtPassword.setText("");
        selectedCustomerId = -1;
        customerTable.clearSelection();
    }
}