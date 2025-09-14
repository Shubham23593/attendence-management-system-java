import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;

class LoginPage extends JFrame {

    LoginPage() {
        Font titleFont = new Font("Segoe UI", Font.BOLD, 40);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 20);

        // Gradient Background
        JPanel backgroundPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(48, 85, 161), 0, getHeight(), new Color(173, 208, 255));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        setContentPane(backgroundPanel);

        // Title
        JLabel title = new JLabel("Attendance Management System", JLabel.CENTER);
        title.setFont(titleFont);
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 30, 0));
        backgroundPanel.add(title, BorderLayout.NORTH);

        // Center layout (image + login panel)
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 40, 0));
        centerPanel.setOpaque(false);
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);

        // Image Panel
        JPanel imgPanel = new JPanel(new BorderLayout());
        imgPanel.setOpaque(false);
        try {
            URL url = new URL("https://media.istockphoto.com/id/1351249861/vector/office-software-attendance-management-business-concept-infographics-for-web-banner-calendar.jpg?s=612x612&w=0&k=20&c=z9PgaX2Z1ArGDXZmwLkxWCxI8LAgd109trO85bB9aLI=");
            ImageIcon imgIcon = new ImageIcon(url);
            JLabel imgLabel = new JLabel(imgIcon, JLabel.CENTER);
            imgLabel.setBorder(BorderFactory.createLineBorder(new Color(66, 104, 156), 3)); // ✅ Changed color here
            imgPanel.add(imgLabel, BorderLayout.CENTER);
        } catch (Exception e) {
            System.out.println("Image loading failed: " + e.getMessage());
        }
        centerPanel.add(imgPanel);

        // Login Panel
        JPanel loginWrapper = new JPanel(new GridBagLayout());
        loginWrapper.setOpaque(false);

        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setPreferredSize(new Dimension(350, 300));
        loginPanel.setBackground(new Color(255, 255, 255, 220));
        loginPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(66, 104, 156), 3, true),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 0, 15, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        JButton adminLogin = createModernButton("Admin Login", buttonFont);
        loginPanel.add(adminLogin, gbc);

        gbc.gridy++;
        JButton userLogin = createModernButton("User Login", buttonFont);
        loginPanel.add(userLogin, gbc);

        loginWrapper.add(loginPanel);
        centerPanel.add(loginWrapper);

        // Action listeners
        adminLogin.addActionListener(e -> {
            new Alogin();
            dispose();
        });
        userLogin.addActionListener(e -> {
            new first();
            dispose();
        });

        // Frame Settings
        setTitle("Attendance Management System");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private JButton createModernButton(String text, Font font) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setFocusPainted(false);
        button.setBackground(new Color(74, 98, 138));
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(220, 45));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createLineBorder(new Color(50, 70, 120), 2, true));

        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(55, 80, 130));
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(74, 98, 138));
            }
        });

        return button;
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}
