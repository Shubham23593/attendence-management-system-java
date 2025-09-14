import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class Alogin extends JFrame {
    Alogin() {
        setTitle("Attendance Management System - Admin Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 850);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        getContentPane().setBackground(Color.white);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;

        // ✅ Load image from URL
        JLabel image = null;
        try {
            String imgUrl = "https://img.freepik.com/free-vector/flat-design-illustration-customer-support_23-2148887720.jpg?semt=ais_hybrid&w=740&q=80"; // 🔁 Replace this with your actual image URL
            ImageIcon icon = new ImageIcon(new java.net.URL(imgUrl));
            Image img = icon.getImage().getScaledInstance(500, 400, Image.SCALE_SMOOTH);
            image = new JLabel(new ImageIcon(img));
        } catch (Exception e) {
            image = new JLabel("Image Load Failed");
            image.setFont(new Font("SansSerif", Font.BOLD, 20));
        }

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.weightx = 0.5;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        add(image, gbc);

        JPanel rightSidePanel = new JPanel(new GridBagLayout());
        rightSidePanel.setBackground(Color.WHITE);
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.weightx = 0.5;
        gbc.anchor = GridBagConstraints.WEST;
        add(rightSidePanel, gbc);

        GridBagConstraints gbcRight = new GridBagConstraints();
        gbcRight.gridx = 0;
        gbcRight.gridy = 0;
        gbcRight.insets = new Insets(10, 10, 10, 10);
        gbcRight.anchor = GridBagConstraints.NORTH;

        JLabel title = new JLabel("Admin Login");
        title.setFont(new Font("SansSerif", Font.BOLD, 40));
        title.setForeground(new Color(23, 27, 99));
        rightSidePanel.add(title, gbcRight);

        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(new GridBagLayout());
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
        loginPanel.setPreferredSize(new Dimension(500, 250));

        gbcRight.gridy = 1;
        gbcRight.anchor = GridBagConstraints.CENTER;
        rightSidePanel.add(loginPanel, gbcRight);

        GridBagConstraints gbcLogin = new GridBagConstraints();
        gbcLogin.insets = new Insets(10, 20, 10, 20);

        Font labelFont = new Font("SansSerif", Font.PLAIN, 20);

        JLabel l1 = new JLabel("Username");
        l1.setFont(labelFont);
        gbcLogin.gridx = 0;
        gbcLogin.gridy = 0;
        gbcLogin.anchor = GridBagConstraints.EAST;
        loginPanel.add(l1, gbcLogin);

        JTextField t1 = new JTextField(15);
        t1.setFont(labelFont);
        gbcLogin.gridx = 1;
        gbcLogin.gridy = 0;
        gbcLogin.anchor = GridBagConstraints.WEST;
        gbcLogin.weightx = 1.0;
        loginPanel.add(t1, gbcLogin);

        JLabel l2 = new JLabel("Password");
        l2.setFont(labelFont);
        gbcLogin.gridx = 0;
        gbcLogin.gridy = 1;
        gbcLogin.anchor = GridBagConstraints.EAST;
        loginPanel.add(l2, gbcLogin);

        JPasswordField p1 = new JPasswordField(15);
        p1.setFont(labelFont);
        gbcLogin.gridx = 1;
        gbcLogin.gridy = 1;
        gbcLogin.anchor = GridBagConstraints.WEST;
        gbcLogin.weightx = 1.0;
        loginPanel.add(p1, gbcLogin);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 40, 0));
        buttonPanel.setBackground(Color.WHITE);

        JButton b1 = new JButton("Login");
        b1.setFont(labelFont);
        b1.setPreferredSize(new Dimension(180, 45));
        b1.setBackground(new Color(23, 27, 99));
        b1.setForeground(Color.WHITE);
        b1.setFocusPainted(false);
        addHoverEffect(b1, new Color(23, 27, 99), new Color(100, 120, 180));
        buttonPanel.add(b1);

        JButton b2 = new JButton("Back");
        b2.setFont(labelFont);
        b2.setPreferredSize(new Dimension(180, 45));
        b2.setBackground(new Color(100, 100, 100));
        b2.setForeground(Color.WHITE);
        b2.setFocusPainted(false);
        addHoverEffect(b2, new Color(100, 100, 100), new Color(150, 150, 150));
        buttonPanel.add(b2);

        gbcLogin.gridx = 0;
        gbcLogin.gridy = 2;
        gbcLogin.gridwidth = 2;
        gbcLogin.anchor = GridBagConstraints.CENTER;
        gbcLogin.insets = new Insets(30, 20, 10, 20);
        loginPanel.add(buttonPanel, gbcLogin);

        b1.addActionListener(e -> {
            String s1 = t1.getText().toLowerCase();
            String s2 = new String(p1.getPassword());

            if (s1.equals("admin") && s2.equals("password")) {
                JOptionPane.showMessageDialog(null, "Login Successful");
                // new Adashboard();
                dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Enter valid username and password");
            }
        });

        b2.addActionListener(e -> {
             new LoginPage();
            dispose();
        });

        setVisible(true);
    }

    private void addHoverEffect(JButton button, Color originalColor, Color hoverColor) {
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(originalColor);
            }
        });
    }

    public static void main(String[] args) {
        new Alogin();
    }
}
