package view;

import dao.BookingDAO;
import model.Booking;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;
import java.util.List;

public class ManageBookingsFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private JTextField txtBookingId, txtCarId, txtCustomerId, txtTotalAmount, txtStatus;
    
    // DATE CALENDAR DROPDOWNS
    private JComboBox<Integer> pickupYear, pickupMonth, pickupDay;
    private JComboBox<Integer> returnYear, returnMonth, returnDay;

    private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnBack;

    public ManageBookingsFrame() {
        setTitle("Manage Bookings - Admin Panel");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full Screen
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= TOP PANEL =================
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(30, 41, 59));
        topPanel.setPreferredSize(new Dimension(1200, 80));
        topPanel.setLayout(null);

        JLabel title = new JLabel("Booking Management Dashboard 📑");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setBounds(40, 20, 500, 40);
        topPanel.add(title);
        add(topPanel, BorderLayout.NORTH);

        // ================= CENTER PANEL =================
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        centerPanel.setBackground(new Color(241, 245, 249));

        // --- LEFT: FORM INPUTS ---
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 2), 
                " Booking Details Form ", 0, 0, 
                new Font("Segoe UI", Font.BOLD, 16), new Color(71, 85, 105)));
        formPanel.setLayout(null);

        int lblX = 40, txtX = 220, width = 280, height = 35, gap = 50;
        int currentY = 40;

        // Booking ID
        JLabel lblId = new JLabel("Booking ID:");
        lblId.setBounds(lblX, currentY, 150, 25);
        lblId.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(lblId);

        txtBookingId = new JTextField();
        txtBookingId.setBounds(txtX, currentY, width, height);
        txtBookingId.setEditable(false);
        txtBookingId.setBackground(new Color(241, 245, 249));
        formPanel.add(txtBookingId);

        // Car ID
        currentY += gap;
        JLabel lblCar = new JLabel("Car ID:");
        lblCar.setBounds(lblX, currentY, 150, 25);
        lblCar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(lblCar);

        txtCarId = new JTextField();
        txtCarId.setBounds(txtX, currentY, width, height);
        formPanel.add(txtCarId);

        // Customer ID
        currentY += gap;
        JLabel lblCust = new JLabel("Customer ID:");
        lblCust.setBounds(lblX, currentY, 150, 25);
        lblCust.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(lblCust);

        txtCustomerId = new JTextField();
        txtCustomerId.setBounds(txtX, currentY, width, height);
        formPanel.add(txtCustomerId);

        // PICKUP DATE
        currentY += gap;
        JLabel lblPickup = new JLabel("Pickup Date:");
        lblPickup.setBounds(lblX, currentY, 150, 25);
        lblPickup.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(lblPickup);

        Calendar cal = Calendar.getInstance();
        int curYear = cal.get(Calendar.YEAR);

        pickupYear = createYearDropdown(curYear);
        pickupYear.setBounds(txtX, currentY, 90, height);
        pickupMonth = createMonthDropdown();
        pickupMonth.setBounds(txtX + 95, currentY, 80, height);
        pickupDay = createDayDropdown();
        pickupDay.setBounds(txtX + 180, currentY, 100, height);

        formPanel.add(pickupYear);
        formPanel.add(pickupMonth);
        formPanel.add(pickupDay);

        // RETURN DATE
        currentY += gap;
        JLabel lblReturn = new JLabel("Return Date:");
        lblReturn.setBounds(lblX, currentY, 150, 25);
        lblReturn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(lblReturn);

        returnYear = createYearDropdown(curYear);
        returnYear.setBounds(txtX, currentY, 90, height);
        returnMonth = createMonthDropdown();
        returnMonth.setBounds(txtX + 95, currentY, 80, height);
        returnDay = createDayDropdown();
        returnDay.setBounds(txtX + 180, currentY, 100, height);

        formPanel.add(returnYear);
        formPanel.add(returnMonth);
        formPanel.add(returnDay);

        // Total Amount
        currentY += gap;
        JLabel lblAmount = new JLabel("Total Amount (₹):");
        lblAmount.setBounds(lblX, currentY, 150, 25);
        lblAmount.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(lblAmount);

        txtTotalAmount = new JTextField();
        txtTotalAmount.setBounds(txtX, currentY, width, height);
        formPanel.add(txtTotalAmount);

        // Status
        currentY += gap;
        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setBounds(lblX, currentY, 150, 25);
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(lblStatus);

        txtStatus = new JTextField();
        txtStatus.setBounds(txtX, currentY, width, height);
        formPanel.add(txtStatus);

        // --- BUTTONS ---
        int btnY = currentY + 60;
        btnAdd = new JButton("Add");
        btnAdd.setBounds(40, btnY, 100, 40);
        styleButton(btnAdd, new Color(34, 197, 94));
        formPanel.add(btnAdd);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(155, btnY, 100, 40);
        styleButton(btnUpdate, new Color(59, 130, 246));
        formPanel.add(btnUpdate);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(270, btnY, 100, 40);
        styleButton(btnDelete, new Color(239, 68, 68));
        formPanel.add(btnDelete);

        btnClear = new JButton("Clear");
        btnClear.setBounds(385, btnY, 100, 40);
        styleButton(btnClear, new Color(100, 116, 139));
        formPanel.add(btnClear);

        centerPanel.add(formPanel);

        // --- RIGHT: TABLE VIEW ---
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 2), 
                " Live Booking Records Database ", 0, 0, 
                new Font("Segoe UI", Font.BOLD, 16), new Color(71, 85, 105)));

        model = new DefaultTableModel(new String[]{
            "Booking ID", "Car ID", "Customer ID", "Pickup Date", "Return Date", "Amount", "Status"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        JScrollPane scroll = new JScrollPane(table);
        tablePanel.add(scroll, BorderLayout.CENTER);
        
        centerPanel.add(tablePanel);
        add(centerPanel, BorderLayout.CENTER);

        // ================= BOTTOM PANEL =================
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setPreferredSize(new Dimension(1200, 70));

        btnBack = new JButton("← Back to Dashboard");
        styleButton(btnBack, new Color(15, 23, 42));
        btnBack.setPreferredSize(new Dimension(200, 40));
        bottomPanel.add(btnBack);
        add(bottomPanel, BorderLayout.SOUTH);

        // ================= TABLE CLICK ACTION =================
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                txtBookingId.setText(model.getValueAt(row, 0).toString());
                txtCarId.setText(model.getValueAt(row, 1).toString());
                txtCustomerId.setText(model.getValueAt(row, 2).toString());
                txtTotalAmount.setText(model.getValueAt(row, 5).toString());
                txtStatus.setText(model.getValueAt(row, 6).toString());

                try {
                    String pickStr = model.getValueAt(row, 3).toString();
                    String retStr = model.getValueAt(row, 4).toString();
                    
                    String[] pParts = pickStr.split("-");
                    String[] rParts = retStr.split("-");

                    pickupYear.setSelectedItem(Integer.parseInt(pParts[0]));
                    pickupMonth.setSelectedItem(Integer.parseInt(pParts[1]));
                    pickupDay.setSelectedItem(Integer.parseInt(pParts[2]));

                    returnYear.setSelectedItem(Integer.parseInt(rParts[0]));
                    returnMonth.setSelectedItem(Integer.parseInt(rParts[1]));
                    returnDay.setSelectedItem(Integer.parseInt(rParts[2]));
                } catch (Exception ex) {
                    // Ignore parsing error
                }
            }
        });

        // ================= BUTTON LOGICS =================
        loadTableData();

        // ADD BUTTON
        btnAdd.addActionListener(e -> {
            try {
                int cid = Integer.parseInt(txtCarId.getText().trim());
                int custId = Integer.parseInt(txtCustomerId.getText().trim());
                double amt = Double.parseDouble(txtTotalAmount.getText().trim());
                String stat = txtStatus.getText().trim();

                String pDate = pickupYear.getSelectedItem() + "-" + String.format("%02d", pickupMonth.getSelectedItem()) + "-" + String.format("%02d", pickupDay.getSelectedItem());
                String rDate = returnYear.getSelectedItem() + "-" + String.format("%02d", returnMonth.getSelectedItem()) + "-" + String.format("%02d", returnDay.getSelectedItem());

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Booking b = new Booking(0, cid, custId, sdf.parse(pDate), sdf.parse(rDate), amt, stat);

                if (BookingDAO.addBooking(b)) {
                    JOptionPane.showMessageDialog(this, "Booking Added successfully! 🎉");
                    loadTableData();
                    clearForm();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Fields bharna zaroori hai ya details galat hain!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // UPDATE BUTTON
        btnUpdate.addActionListener(e -> {
            try {
                if(txtBookingId.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Pehle table se koi record select karo!", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int bid = Integer.parseInt(txtBookingId.getText().trim());
                int cid = Integer.parseInt(txtCarId.getText().trim());
                int custId = Integer.parseInt(txtCustomerId.getText().trim());
                double amt = Double.parseDouble(txtTotalAmount.getText().trim());
                String stat = txtStatus.getText().trim();

                String pDate = pickupYear.getSelectedItem() + "-" + String.format("%02d", pickupMonth.getSelectedItem()) + "-" + String.format("%02d", pickupDay.getSelectedItem());
                String rDate = returnYear.getSelectedItem() + "-" + String.format("%02d", returnMonth.getSelectedItem()) + "-" + String.format("%02d", returnDay.getSelectedItem());

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Booking b = new Booking(bid, cid, custId, sdf.parse(pDate), sdf.parse(rDate), amt, stat);

                if (BookingDAO.updateBooking(b)) {
                    JOptionPane.showMessageDialog(this, "Booking updated! 🛠️");
                    loadTableData();
                    clearForm();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Data check kijiye!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // DELETE BUTTON
        btnDelete.addActionListener(e -> {
            if (txtBookingId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pehle select kijiye!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int bid = Integer.parseInt(txtBookingId.getText().trim());
            int confirm = JOptionPane.showConfirmDialog(this, "Kya aap ye booking hatana chahte hain?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (BookingDAO.deleteBooking(bid)) {
                    JOptionPane.showMessageDialog(this, "Booking deleted successfully! ❌");
                    loadTableData();
                    clearForm();
                }
            }
        });

        btnClear.addActionListener(e -> clearForm());
        btnBack.addActionListener(e -> dispose());

        setVisible(true);
    }

    private void loadTableData() {
        model.setRowCount(0);
        List<Booking> list = BookingDAO.getAllBookings();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (Booking b : list) {
            model.addRow(new Object[]{
                b.getBookingId(), b.getCarId(), b.getCustomerId(),
                sdf.format(b.getStartDate()), sdf.format(b.getEndDate()),
                b.getTotalCost(), b.getStatus()
            });
        }
    }

    private void clearForm() {
        txtBookingId.setText("");
        txtCarId.setText("");
        txtCustomerId.setText("");
        txtTotalAmount.setText("");
        txtStatus.setText("");
        Calendar cal = Calendar.getInstance();
        pickupYear.setSelectedItem(cal.get(Calendar.YEAR));
        pickupMonth.setSelectedItem(cal.get(Calendar.MONTH) + 1);
        pickupDay.setSelectedItem(cal.get(Calendar.DAY_OF_MONTH));
        returnYear.setSelectedItem(cal.get(Calendar.YEAR));
        returnMonth.setSelectedItem(cal.get(Calendar.MONTH) + 1);
        returnDay.setSelectedItem(cal.get(Calendar.DAY_OF_MONTH));
        table.clearSelection();
    }

    private JComboBox<Integer> createYearDropdown(int currentYear) {
        JComboBox<Integer> combo = new JComboBox<>();
        for (int i = currentYear - 2; i <= currentYear + 5; i++) {
            combo.addItem(i);
        }
        combo.setSelectedItem(currentYear);
        combo.setBackground(Color.WHITE);
        return combo;
    }

    private JComboBox<Integer> createMonthDropdown() {
        JComboBox<Integer> combo = new JComboBox<>();
        for (int i = 1; i <= 12; i++) {
            combo.addItem(i);
        }
        combo.setBackground(Color.WHITE);
        return combo;
    }

    private JComboBox<Integer> createDayDropdown() {
        JComboBox<Integer> combo = new JComboBox<>();
        for (int i = 1; i <= 31; i++) {
            combo.addItem(i);
        }
        combo.setBackground(Color.WHITE);
        return combo;
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}