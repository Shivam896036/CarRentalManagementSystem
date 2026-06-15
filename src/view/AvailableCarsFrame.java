package view;

import dao.CarDAO;
import model.Car;
import model.LoggedInUser;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class AvailableCarsFrame extends JFrame {

    private JPanel cardsContainer; // Isme saare car boxes load honge
    private JScrollPane scrollPane;
    private JButton btnRefresh, btnBack;

    public AvailableCarsFrame() {
        setTitle("Available Cars - Car Rental System");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen layout
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 247, 250));

        // ================= HEADER PANEL =================
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(20, 33, 61));
        headerPanel.setPreferredSize(new Dimension(1000, 100));
        headerPanel.setLayout(null);

        JLabel title = new JLabel("Available Cars For Rent 🚗");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32)); // Sahi method font set karne ke liye
        title.setForeground(Color.WHITE);
        title.setBounds(50, 25, 500, 50);
        headerPanel.add(title);
        
        add(headerPanel, BorderLayout.NORTH);

        // ================= MAIN CARS CONTAINER (WRAPPER) =================
        JPanel mainContentPanel = new JPanel(new BorderLayout());
        mainContentPanel.setBackground(new Color(245, 247, 250));

        cardsContainer = new JPanel();
        cardsContainer.setBackground(new Color(245, 247, 250));
        cardsContainer.setBorder(new EmptyBorder(30, 50, 30, 50));

        // ScrollPane me wrapper ko daalenge taaki vertical scroll working rahe
        scrollPane = new JScrollPane(mainContentPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Smooth scrolling
        add(scrollPane, BorderLayout.CENTER);

        mainContentPanel.add(cardsContainer, BorderLayout.NORTH);

        // ================= BOTTOM BUTTONS PANEL =================
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setPreferredSize(new Dimension(1000, 80));
        bottomPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 20, 18));

        btnRefresh = new JButton("Refresh List");
        styleBottomButton(btnRefresh, new Color(43, 108, 176));
        bottomPanel.add(btnRefresh);

        btnBack = new JButton("Back");
        styleBottomButton(btnBack, new Color(74, 85, 104));
        bottomPanel.add(btnBack);

        add(bottomPanel, BorderLayout.SOUTH);

        // ================= LOAD DATA =================
        loadCarCards();

        // REFRESH ACTION
        btnRefresh.addActionListener(e -> loadCarCards());
        
        // BACK ACTION (Fixed: Ab ye 1 step piche naye Unified LoginFrame par bhejega)
        btnBack.addActionListener(e -> {
            dispose();          // Current screen close karega
            new LoginFrame();   // Naya login portal open karega
        });

        setVisible(true);
    }

    // ================= LOAD CARS AS GRID BOXES =================
    private void loadCarCards() {
        cardsContainer.removeAll(); // Purane cards clear karo

        List<Car> allCars = CarDAO.getAllCars();
        List<Car> availableCars = new ArrayList<>();

        // Sirf available cars ko filter karo
        for (Car c : allCars) {
            if (c.isAvailable()) {
                availableCars.add(c);
            }
        }

        int totalAvailable = availableCars.size();

        if (totalAvailable == 0) {
            JLabel lblNoCar = new JLabel("Abhi koi bhi car available nahi hai! ❌", SwingConstants.CENTER);
            lblNoCar.setFont(new Font("Segoe UI", Font.BOLD, 20));
            lblNoCar.setForeground(Color.GRAY);
            cardsContainer.setLayout(new BorderLayout());
            cardsContainer.add(lblNoCar, BorderLayout.CENTER);
        } else {
            // DYNAMIC GRID LAYOUT SETUP (1 Row me maximum 4 car boxes dikhenge)
            int columns = 4; 
            int rows = (int) Math.ceil((double) totalAvailable / columns);
            
            cardsContainer.setLayout(new GridLayout(rows, columns, 30, 30));

            // Saari available cars ke boxes banakar grid me add karo
            for (Car car : availableCars) {
                JPanel carCard = createCarCardBox(car);
                cardsContainer.add(carCard);
            }
            
            // Layout alignment bigde nahi isliye empty cells ko handle karne ke liye placeholders
            int totalCells = rows * columns;
            for (int i = totalAvailable; i < totalCells; i++) {
                JPanel dummy = new JPanel();
                dummy.setOpaque(false); // Invisible placeholder box
                cardsContainer.add(dummy);
            }
        }

        cardsContainer.revalidate();
        cardsContainer.repaint();
    }

    // ================= DYNAMIC CARD BOX CREATOR =================
    private JPanel createCarCardBox(Car car) {
        JPanel box = new JPanel();
        box.setPreferredSize(new Dimension(260, 320)); 
        box.setBackground(Color.WHITE);
        box.setLayout(null);

        // Border & Shadow style
        box.setBorder(new LineBorder(new Color(220, 225, 230), 1, true));
        
        box.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                box.setBorder(new LineBorder(new Color(37, 99, 235), 2, true));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                box.setBorder(new LineBorder(new Color(220, 225, 230), 1, true));
            }
        });

        // 1. Car Emoji Icon
        JLabel lblIcon = new JLabel("🚗", SwingConstants.CENTER);
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 45));
        lblIcon.setBounds(0, 15, 260, 50);
        box.add(lblIcon);

        // 2. Car Brand Name
        JLabel lblBrand = new JLabel(car.getBrand().toUpperCase(), SwingConstants.CENTER);
        lblBrand.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblBrand.setForeground(Color.GRAY);
        lblBrand.setBounds(10, 80, 240, 20);
        box.add(lblBrand);

        // 3. Car Model
        JLabel lblModel = new JLabel(car.getModel(), SwingConstants.CENTER);
        lblModel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblModel.setForeground(new Color(15, 23, 42));
        lblModel.setBounds(10, 100, 240, 30);
        box.add(lblModel);

        // 4. Car Plate Number
        JLabel lblNumber = new JLabel("🔢 " + car.getNumber(), SwingConstants.CENTER);
        lblNumber.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblNumber.setForeground(new Color(100, 110, 120));
        lblNumber.setBounds(10, 135, 240, 20);
        box.add(lblNumber);

        JSeparator line = new JSeparator();
        line.setBounds(25, 170, 210, 2);
        line.setForeground(new Color(240, 240, 240));
        box.add(line);

        // 5. Price Display
        JLabel lblPriceTag = new JLabel("Price Per Day", SwingConstants.CENTER);
        lblPriceTag.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblPriceTag.setForeground(Color.GRAY);
        lblPriceTag.setBounds(10, 185, 240, 15);
        box.add(lblPriceTag);

        JLabel lblPrice = new JLabel("₹ " + String.format("%.2f", car.getPricePerDay()), SwingConstants.CENTER);
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblPrice.setForeground(new Color(25, 135, 84)); 
        lblPrice.setBounds(10, 200, 240, 30);
        box.add(lblPrice);

        // 6. BOOK NOW BUTTON IN THE BOX
        JButton btnBookNow = new JButton("Book Now");
        btnBookNow.setBounds(25, 250, 210, 40);
        btnBookNow.setBackground(new Color(37, 99, 235)); 
        btnBookNow.setForeground(Color.WHITE);
        btnBookNow.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnBookNow.setFocusPainted(false);
        btnBookNow.setCursor(new Cursor(Cursor.HAND_CURSOR));
        box.add(btnBookNow);

        // Book Now Action
        btnBookNow.addActionListener(e -> {
            if (LoggedInUser.customerId <= 0) {
                JOptionPane.showMessageDialog(this, "Customer Login Required!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            new BookingFrame(car.getCarId(), LoggedInUser.customerId); // Open booking page directly
        });

        return box;
    }

    private void styleBottomButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setPreferredSize(new Dimension(150, 40));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}