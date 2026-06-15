package view;

import dao.CarDAO;
import model.Car;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ManageCarsFrame extends JFrame {

    private JTextField txtBrand, txtModel, txtNumber, txtPrice;
    private JComboBox<String> comboStatus;
    private JTable carTable;
    private DefaultTableModel tableModel;
    private JButton btnAdd, btnUpdate, btnDelete, btnBack;
    private int selectedCarId = -1; // Isse track hoga ki kaunsi car select hui hai update/delete ke liye

    public ManageCarsFrame() {
        setTitle("Manage Cars - Car Rental System");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 247, 250));

        // ================= HEADER TITLE =================
        JLabel lblHeader = new JLabel("Manage Rental Cars 🚗");
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblHeader.setBounds(40, 20, 400, 40);
        add(lblHeader);

        // ================= LEFT PANEL: FORM =================
        JPanel formPanel = new JPanel();
        formPanel.setBounds(40, 80, 350, 480);
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(230, 235, 240)));
        formPanel.setLayout(null);
        add(formPanel);

        JLabel lblBrand = new JLabel("Brand Name");
        lblBrand.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblBrand.setBounds(25, 20, 100, 25);
        formPanel.add(lblBrand);

        txtBrand = new JTextField();
        txtBrand.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtBrand.setBounds(25, 45, 300, 35);
        formPanel.add(txtBrand);

        JLabel lblModel = new JLabel("Model Name");
        lblModel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblModel.setBounds(25, 95, 100, 25);
        formPanel.add(lblModel);

        txtModel = new JTextField();
        txtModel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtModel.setBounds(25, 120, 300, 35);
        formPanel.add(txtModel);

        JLabel lblNumber = new JLabel("Car Number (Plate)");
        lblNumber.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblNumber.setBounds(25, 170, 150, 25);
        formPanel.add(lblNumber);

        txtNumber = new JTextField();
        txtNumber.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtNumber.setBounds(25, 195, 300, 35);
        formPanel.add(txtNumber);

        JLabel lblPrice = new JLabel("Price Per Day (₹)");
        lblPrice.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblPrice.setBounds(25, 245, 150, 25);
        formPanel.add(lblPrice);

        txtPrice = new JTextField();
        txtPrice.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPrice.setBounds(25, 270, 300, 35);
        formPanel.add(txtPrice);

        JLabel lblStatus = new JLabel("Availability");
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblStatus.setBounds(25, 320, 100, 25);
        formPanel.add(lblStatus);

        comboStatus = new JComboBox<>(new String[]{"Available", "Rented"});
        comboStatus.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboStatus.setBackground(Color.WHITE);
        comboStatus.setBounds(25, 345, 300, 35);
        formPanel.add(comboStatus);

        // Form Buttons
        btnAdd = new JButton("Add Car");
        styleButton(btnAdd, new Color(43, 108, 176));
        btnAdd.setBounds(25, 410, 140, 40);
        formPanel.add(btnAdd);

        btnUpdate = new JButton("Update");
        styleButton(btnUpdate, new Color(49, 151, 149));
        btnUpdate.setBounds(185, 410, 140, 40);
        formPanel.add(btnUpdate);

        // ================= RIGHT PANEL: TABLE =================
        String[] columns = {"ID", "Brand", "Model", "Number", "Price/Day", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Direct table edit disabled
            }
        };

        carTable = new JTable(tableModel);
        carTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        carTable.setRowHeight(30);
        carTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        carTable.getTableHeader().setBackground(new Color(20, 33, 61));
        carTable.getTableHeader().setForeground(Color.WHITE);
        carTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(carTable);
        scrollPane.setBounds(420, 80, 630, 420);
        add(scrollPane);

        // Table Bottom Actions
        btnDelete = new JButton("Delete Selected Car");
        styleButton(btnDelete, new Color(229, 62, 62));
        btnDelete.setBounds(420, 520, 180, 40);
        add(btnDelete);

        btnBack = new JButton("Back to Dashboard");
        styleButton(btnBack, new Color(74, 85, 104));
        btnBack.setBounds(870, 520, 180, 40);
        add(btnBack);

        // ================= CORE BUSINESS LOGIC (DATABASE CONNECTED) =================

        // 1. App khulte hi Table populate karo
        refreshTable();

        // 2. ADD CAR ACTION
        btnAdd.addActionListener(e -> {
            if (validateForm()) {
                Car car = new Car();
                car.setBrand(txtBrand.getText().trim());
                car.setModel(txtModel.getText().trim());
                car.setNumber(txtNumber.getText().trim());
                car.setPricePerDay(Double.parseDouble(txtPrice.getText().trim()));
                car.setAvailable(comboStatus.getSelectedIndex() == 0);

                if (CarDAO.addCar(car)) {
                    JOptionPane.showMessageDialog(this, "Car added successfully! 🎉");
                    clearForm();
                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add car.", "Database Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // 3. TABLE SELECTION (Row click karne par data forms me fill hoga)
        carTable.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = carTable.getSelectedRow();
            if (selectedRow != -1) {
                selectedCarId = (int) tableModel.getValueAt(selectedRow, 0);
                txtBrand.setText((String) tableModel.getValueAt(selectedRow, 1));
                txtModel.setText((String) tableModel.getValueAt(selectedRow, 2));
                txtNumber.setText((String) tableModel.getValueAt(selectedRow, 3));
                txtPrice.setText(tableModel.getValueAt(selectedRow, 4).toString());
                String status = (String) tableModel.getValueAt(selectedRow, 5);
                comboStatus.setSelectedIndex(status.equals("Available") ? 0 : 1);
            }
        });

        // 4. UPDATE CAR ACTION
        btnUpdate.addActionListener(e -> {
            if (selectedCarId == -1) {
                JOptionPane.showMessageDialog(this, "Table se koi ek car select karo pehle!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (validateForm()) {
                Car car = new Car(
                        selectedCarId,
                        txtBrand.getText().trim(),
                        txtModel.getText().trim(),
                        txtNumber.getText().trim(),
                        Double.parseDouble(txtPrice.getText().trim()),
                        comboStatus.getSelectedIndex() == 0
                );

                if (CarDAO.updateCar(car)) {
                    JOptionPane.showMessageDialog(this, "Car data updated successfully! 🛠️");
                    clearForm();
                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update car data.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // 5. DELETE CAR ACTION
        btnDelete.addActionListener(e -> {
            if (selectedCarId == -1) {
                JOptionPane.showMessageDialog(this, "Table se delete karne ke liye car select karo!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this, "Kya aap sach me ye car delete karna chahte hain?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (CarDAO.deleteCar(selectedCarId)) {
                    JOptionPane.showMessageDialog(this, "Car deleted successfully! ❌");
                    clearForm();
                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete car from database.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // 6. BACK BUTTON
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
        List<Car> carList = CarDAO.getAllCars();
        for (Car c : carList) {
            tableModel.addRow(new Object[]{
                    c.getCarId(),
                    c.getBrand(),
                    c.getModel(),
                    c.getNumber(),
                    c.getPricePerDay(),
                    c.isAvailable() ? "Available" : "Rented"
            });
        }
    }

    private boolean validateForm() {
        if (txtBrand.getText().trim().isEmpty() || txtModel.getText().trim().isEmpty() ||
            txtNumber.getText().trim().isEmpty() || txtPrice.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Saare fields bharna zaroori hai!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        try {
            Double.parseDouble(txtPrice.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Price ek valid number hona chahiye!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void clearForm() {
        txtBrand.setText("");
        txtModel.setText("");
        txtNumber.setText("");
        txtPrice.setText("");
        comboStatus.setSelectedIndex(0);
        selectedCarId = -1;
        carTable.clearSelection();
    }
}