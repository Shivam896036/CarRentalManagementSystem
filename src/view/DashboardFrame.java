package view;

import javax.swing.*;
import java.awt.*;
import dao.DashboardDAO;
import view.ManageBookingsFrame;

public class DashboardFrame extends JFrame {

    JPanel sidebar, topbar, contentPanel;

    JButton btnDashboard, btnCars, btnCustomers,
            btnBookings, btnPayments, btnLogout;

    JLabel title;

    public DashboardFrame() {

        setTitle("Car Rental System Dashboard");

        // ================= FULL SCREEN =================
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Screen Size
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int width = screen.width;
        int height = screen.height;

        // ================= SIDEBAR =================

        sidebar = new JPanel();
        sidebar.setBounds(0, 0, 250, height);
        sidebar.setBackground(new Color(20, 33, 61));
        sidebar.setLayout(null);

        JLabel logo = new JLabel("CAR RENTAL");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        logo.setBounds(35, 40, 220, 40);
        sidebar.add(logo);

        JLabel subLogo = new JLabel("Management System");
        subLogo.setForeground(Color.LIGHT_GRAY);
        subLogo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subLogo.setBounds(38, 75, 200, 20);
        sidebar.add(subLogo);

        // Menu Buttons
        btnDashboard = createMenuButton("Dashboard", 140);
        btnCars = createMenuButton("Manage Cars", 210);
        btnCustomers = createMenuButton("Customers", 280);
        btnBookings = createMenuButton("Bookings", 350);
        btnPayments = createMenuButton("Payments", 420);
        btnLogout = createMenuButton("Logout", 520);

        sidebar.add(btnDashboard);
        sidebar.add(btnCars);
        sidebar.add(btnCustomers);
        sidebar.add(btnBookings);
        sidebar.add(btnPayments);
        sidebar.add(btnLogout);

        // ================= TOP BAR =================

        topbar = new JPanel();
        topbar.setBounds(250, 0, width - 250, 70);
        topbar.setBackground(Color.WHITE);
        topbar.setLayout(null);

        title = new JLabel("Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setBounds(30, 15, 300, 40);

        topbar.add(title);

        // ================= CONTENT PANEL =================

        contentPanel = new JPanel();
        contentPanel.setBounds(250, 70, width - 250, height - 70);
        contentPanel.setBackground(new Color(245, 247, 250));
        contentPanel.setLayout(null);

        // Welcome Text
        JLabel welcome = new JLabel("Welcome Admin 👋");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 36));
        welcome.setBounds(40, 30, 400, 50);
        contentPanel.add(welcome);

        JLabel subText = new JLabel("Manage your car rental business easily");
        subText.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subText.setForeground(Color.GRAY);
        subText.setBounds(42, 80, 400, 30);
        contentPanel.add(subText);

        // ================= DATABASE LIVE CARDS =================

        String carsCount = "0",
                customersCount = "0",
                bookingsCount = "0",
                totalRevenue = "₹0.00";

        try {
            carsCount = String.valueOf(DashboardDAO.getTotalCarsCount());
            customersCount = String.valueOf(DashboardDAO.getTotalCustomersCount());
            bookingsCount = String.valueOf(DashboardDAO.getTotalBookingsCount());
            totalRevenue = "₹" + String.format("%.2f", DashboardDAO.getTotalRevenue());

        } catch (Exception e) {
            System.out.println("Database fetch error");
        }

        JPanel card1 = createCard("Total Cars", carsCount);
        card1.setBounds(40, 150, 220, 140);
        contentPanel.add(card1);

        JPanel card2 = createCard("Customers", customersCount);
        card2.setBounds(300, 150, 220, 140);
        contentPanel.add(card2);

        JPanel card3 = createCard("Bookings", bookingsCount);
        card3.setBounds(560, 150, 220, 140);
        contentPanel.add(card3);

        JPanel card4 = createCard("Revenue", totalRevenue);
        card4.setBounds(820, 150, 220, 140);
        contentPanel.add(card4);

        // ================= OVERVIEW PANEL =================

        JPanel infoPanel = new JPanel();
        infoPanel.setBounds(40, 340, 700, 220);
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setLayout(null);
        infoPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));

        JLabel infoTitle = new JLabel("Today's Overview");
        infoTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        infoTitle.setBounds(25, 20, 300, 40);

        JLabel infoText = new JLabel(
                "<html>"
                + "• 12 Cars Rented Today<br><br>"
                + "• 5 New Customers Added<br><br>"
                + "• Revenue Increased by 15%"
                + "</html>");

        infoText.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        infoText.setBounds(25, 70, 500, 100);

        infoPanel.add(infoTitle);
        infoPanel.add(infoText);

        contentPanel.add(infoPanel);

        // ================= ACTIONS =================

        btnDashboard.addActionListener(e -> {
            title.setText("Dashboard");
        });

        btnCars.addActionListener(e -> {
            title.setText("Manage Cars");
            new ManageCarsFrame();
        });

        btnCustomers.addActionListener(e -> {
            title.setText("Customers");
            new ManageCustomersFrame();
        });

    btnBookings.addActionListener(e -> {

    title.setText("Bookings");

    new ManageBookingsFrame();
});

        btnPayments.addActionListener(e -> {
            title.setText("Payments");
        });

        btnLogout.addActionListener(e -> {

            int option = JOptionPane.showConfirmDialog(
                    null,
                    "Aap log out karna chahte hain?",
                    "Logout Confirmation",
                    JOptionPane.YES_NO_OPTION
            );

            if (option == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame();
            }
        });

        // ================= ADD COMPONENTS =================

        add(sidebar);
        add(topbar);
        add(contentPanel);

        setVisible(true);
    }

    // ================= MENU BUTTON =================

    private JButton createMenuButton(String text, int y) {

        JButton btn = new JButton(text);

        btn.setBounds(20, y, 200, 45);
        btn.setFocusPainted(false);

        btn.setBackground(new Color(41, 53, 86));
        btn.setForeground(Color.WHITE);

        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBorder(BorderFactory.createEmptyBorder());

        return btn;
    }

    // ================= CARD METHOD =================

    private JPanel createCard(String title, String value) {

        JPanel panel = new JPanel();

        panel.setBackground(Color.WHITE);
        panel.setLayout(null);

        panel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 220, 220)));

        JLabel lblTitle = new JLabel(title);

        lblTitle.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblTitle.setForeground(Color.GRAY);
        lblTitle.setBounds(20, 20, 180, 30);

        JLabel lblValue = new JLabel(value);

        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblValue.setBounds(20, 60, 180, 40);

        panel.add(lblTitle);
        panel.add(lblValue);

        return panel;
    }
}