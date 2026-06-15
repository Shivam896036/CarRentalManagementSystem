package view;

import dao.BookingDAO;
import model.Booking;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;

public class BookingFrame extends JFrame {

    private int carId;
    private int customerId;

    private JTextField txtCarId, txtCustomerId;
    
    // DATE CHOOSE KARNE KE LIYE DROPDOWNS (No External Jar Needed, Fully Safe & Interactive)
    private JComboBox<Integer> startYear, startMonth, startDay;
    private JComboBox<Integer> endYear, endMonth, endDay;
    
    private JButton btnConfirm, btnBack;

    public BookingFrame(int carId, int customerId) {
        this.carId = carId;
        this.customerId = customerId;

        setTitle("Car Booking Center - Car Rental System");
        
        // UI ko standard aur full layout responsive banaya hai
        setSize(550, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(245, 247, 250));

        // ================= TITLE =================
        JLabel title = new JLabel("Book Your Ride 🚗");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBounds(160, 20, 300, 35);
        add(title);

        // ================= CAR ID =================
        JLabel lblCar = new JLabel("Selected Car ID");
        lblCar.setBounds(50, 90, 150, 25);
        lblCar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(lblCar);

        txtCarId = new JTextField(String.valueOf(carId));
        txtCarId.setBounds(230, 90, 240, 35);
        txtCarId.setEditable(false);
        txtCarId.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(txtCarId);

        // ================= CUSTOMER ID =================
        JLabel lblCustomer = new JLabel("Your Customer ID");
        lblCustomer.setBounds(50, 145, 150, 25);
        lblCustomer.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(lblCustomer);

        txtCustomerId = new JTextField(String.valueOf(customerId));
        txtCustomerId.setBounds(230, 145, 240, 35);
        txtCustomerId.setEditable(false);
        txtCustomerId.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(txtCustomerId);

        // ================= PICKUP DATE (CALENDAR DROPDOWNS) =================
        JLabel lblStart = new JLabel("Pickup Date");
        lblStart.setBounds(50, 210, 150, 25);
        lblStart.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(lblStart);

        // Current date nikalne ke liye taaki dropdowns me default set ho sake
        Calendar cal = Calendar.getInstance();
        int currentYear = cal.get(Calendar.YEAR);
        int currentMonth = cal.get(Calendar.MONTH) + 1; // 1-12
        int currentDay = cal.get(Calendar.DAY_OF_MONTH);

        // Start Date Dropdowns Setup
        startYear = createYearDropdown(currentYear);
        startYear.setBounds(230, 210, 80, 35);
        startMonth = createMonthDropdown();
        startMonth.setSelectedItem(currentMonth);
        startMonth.setBounds(320, 210, 65, 35);
        startDay = createDayDropdown();
        startDay.setSelectedItem(currentDay);
        startDay.setBounds(395, 210, 65, 35);

        add(startYear);
        add(startMonth);
        add(startDay);

        // ================= RETURN DATE (CALENDAR DROPDOWNS) =================
        JLabel lblEnd = new JLabel("Return Date");
        lblEnd.setBounds(50, 275, 150, 25);
        lblEnd.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(lblEnd);

        // End Date Dropdowns Setup
        endYear = createYearDropdown(currentYear);
        endYear.setBounds(230, 275, 80, 35);
        endMonth = createMonthDropdown();
        endMonth.setSelectedItem(currentMonth);
        endMonth.setBounds(320, 275, 65, 35);
        endDay = createDayDropdown();
        endDay.setSelectedItem(currentDay);
        endDay.setBounds(395, 275, 65, 35);

        add(endYear);
        add(endMonth);
        add(endDay);

        // ================= BUTTONS =================
        btnConfirm = new JButton("Confirm Booking");
        btnConfirm.setBounds(50, 370, 190, 45);
        style(btnConfirm, new Color(49, 151, 149));
        add(btnConfirm);

        btnBack = new JButton("Cancel");
        btnBack.setBounds(270, 370, 190, 45);
        style(btnBack, new Color(229, 62, 62)); // Red color for danger/cancel
        add(btnBack);

        // ================= CONFIRM ACTION LOGIC =================
        btnConfirm.addActionListener(e -> {
            try {
                // Dropdowns se select ki hui dates ko string format me bind karna
                String startDateStr = startYear.getSelectedItem() + "-" + 
                                     String.format("%02d", startMonth.getSelectedItem()) + "-" + 
                                     String.format("%02d", startDay.getSelectedItem());
                
                String endDateStr = endYear.getSelectedItem() + "-" + 
                                   String.format("%02d", endMonth.getSelectedItem()) + "-" + 
                                   String.format("%02d", endDay.getSelectedItem());

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                sdf.setLenient(false);

                Date startDate = sdf.parse(startDateStr);
                Date endDate = sdf.parse(endDateStr);

                // Date Validations
                if (endDate.before(startDate)) {
                    JOptionPane.showMessageDialog(this, "Return Date humesha Pickup Date ke baad ki honi chahiye!", "Date Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Fixed flat charge standard input placeholder
                double totalAmount = 5000; 

                // Creating dynamic Booking payload
                Booking booking = new Booking(0, carId, customerId, startDate, endDate, totalAmount, "Approved");

                // SQL Insertion process
                boolean status = BookingDAO.addBooking(booking);

                if (status) {
                    JOptionPane.showMessageDialog(this, "Booking Successful! Gaadi aapki hui 🎉");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Booking Failed! Database check kijiye.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Chuni gayi date valid nahi hai!", "Format Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // BACK BUTTON ACTION
        btnBack.addActionListener(e -> dispose());

        setVisible(true);
    }

    // Dropdown UI Helpers
    private JComboBox<Integer> createYearDropdown(int currentYear) {
        JComboBox<Integer> combo = new JComboBox<>();
        for (int i = currentYear; i <= currentYear + 5; i++) {
            combo.addItem(i);
        }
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

    private void style(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}