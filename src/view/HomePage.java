package view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class HomePage extends JFrame {

    JButton enterSystemBtn;

    public HomePage() {
        setTitle("Car Rental System");
        
        // ================= FULL SCREEN CONFIGURATION =================
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Window ko full screen (maximize) karega
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false); // User screen size manually choti na kar sake

        // Screen ki width aur height nikalne ke liye
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        // Gradient Background ke liye Custom Panel
        JPanel mainPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(10, 25, 47),
                        getWidth(), getHeight(),
                        new Color(32, 58, 67)
                );

                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Decorative Circles (Full screen ke hisab se relative positioned)
                g2.setColor(new Color(255, 255, 255, 25));
                g2.fillOval(100, 100, 300, 300);

                g2.setColor(new Color(255, 255, 255, 15));
                g2.fillOval(screenWidth - 400, screenHeight - 450, 350, 350);
            }
        };

        mainPanel.setLayout(null);

        // ================= DYNAMIC POSITIONING OF COMPONENTS =================
        
        // TITLE (Centered horizontally based on screen width)
        JLabel title = new JLabel("CAR RENTAL SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 54));
        title.setForeground(Color.WHITE);
        title.setBounds(0, (int)(screenHeight * 0.12), screenWidth, 70);
        mainPanel.add(title);

        // SUBTITLE
        JLabel subtitle = new JLabel("Drive Your Dream Car Anytime, Anywhere", SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 24));
        subtitle.setForeground(new Color(220, 220, 220));
        subtitle.setBounds(0, (int)(screenHeight * 0.20), screenWidth, 40);
        mainPanel.add(subtitle);

        // CENTER WELCOME CARD (Dynamically Centered)
        int cardWidth = 650;
        int cardHeight = 350;
        int cardX = (screenWidth - cardWidth) / 2;
        int cardY = (screenHeight - cardHeight) / 2;

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBounds(cardX, cardY, cardWidth, cardHeight);
        card.setBackground(new Color(255, 255, 255, 35));
        card.setBorder(new LineBorder(new Color(255, 255, 255, 80), 2, true));
        mainPanel.add(card);

        // CARD ELEMENTS (Relative to Card Panel)
        JLabel welcome = new JLabel("Welcome", SwingConstants.CENTER);
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("Arial", Font.BOLD, 38));
        welcome.setBounds(0, 45, cardWidth, 50);
        card.add(welcome);

        JLabel choose = new JLabel("Click below to access the Portal", SwingConstants.CENTER);
        choose.setForeground(Color.WHITE);
        choose.setFont(new Font("Arial", Font.PLAIN, 22));
        choose.setBounds(0, 110, cardWidth, 30);
        card.add(choose);

        // SINGLE COMBINED LOGIN BUTTON
        enterSystemBtn = new JButton("CONTINUE TO LOGIN");
        enterSystemBtn.setBounds((cardWidth - 380) / 2, 190, 380, 70);
        styleButton(enterSystemBtn, new Color(37, 99, 235));
        card.add(enterSystemBtn);

        // FOOTER (Always at the bottom center of the screen)
        JLabel footer = new JLabel("© 2026 Car Rental System | Developed in Java Swing", SwingConstants.CENTER);
        footer.setForeground(new Color(200, 200, 200));
        footer.setFont(new Font("Arial", Font.PLAIN, 16));
        footer.setBounds(0, screenHeight - 100, screenWidth, 30);
        mainPanel.add(footer);

        // ACTION - Opens the Common LoginFrame
        enterSystemBtn.addActionListener(e -> {
            dispose();
            new LoginFrame(); // Yeh hamara naya common login frame kholega
        });

        add(mainPanel);
        setVisible(true);
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 22));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(10, 20, 10, 20));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.brighter());
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
    }
      
    public static void main(String[] args) {
        new HomePage();
    }
}