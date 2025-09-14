import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

class Forget extends JFrame {

    Forget() {
        Font f = new Font("Calibri", Font.PLAIN, 26);

        JPanel p = new JPanel();
        p.setBackground(new Color(183, 223, 250));
        p.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);  // Padding around components

        // Title
        JLabel title = new JLabel("Forget Password");
        title.setFont(new Font("Calibri", Font.BOLD, 45));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        p.add(title, gbc);

        // Username Label
        JLabel l1 = new JLabel("Username");
        l1.setFont(f);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        p.add(l1, gbc);

        // Username TextField
        JTextField t1 = new JTextField(20);
        t1.setFont(f);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        p.add(t1, gbc);

        // New Password Label
        JLabel l2 = new JLabel("New Password");
        l2.setFont(f);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        p.add(l2, gbc);

        // New Password TextField
        JTextField t2 = new JTextField(20);
        t2.setFont(f);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        p.add(t2, gbc);

        // Reset fill and weightx for buttons
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;

        // Back Button
        JButton b1 = new JButton("Back");
        b1.setFont(f);
        b1.setForeground(Color.WHITE);
        b1.setBackground(new Color(35, 41, 96));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.EAST;
        p.add(b1, gbc);

        // Next Button
        JButton b2 = new JButton("Next");
        b2.setFont(f);
        b2.setForeground(Color.WHITE);
        b2.setBackground(new Color(35, 41, 96));
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.WEST;
        p.add(b2, gbc);

        // ===================== Image Panel (using URL) =========================
        JLabel image = null;
        try {
            URL imgURL = new URL("https://t3.ftcdn.net/jpg/04/92/75/18/360_F_492751838_Ybun2zwpQC8AZv11AwZLdXJk4cUrTt5z.jpg"); // 🔁 Replace with your own image link if needed
            ImageIcon i1 = new ImageIcon(imgURL);
            image = new JLabel(i1);
        } catch (Exception ex) {
            image = new JLabel("Image not found");
            image.setFont(new Font("Arial", Font.BOLD, 20));
            image.setForeground(Color.RED);
        }

        JPanel imagePanel = new JPanel();
        imagePanel.setBackground(Color.WHITE);
        imagePanel.setLayout(new BorderLayout());
        imagePanel.add(image, BorderLayout.CENTER);

        // ===================== Container Layout =========================
        Container c = getContentPane();
        c.setLayout(new GridLayout(1, 2)); // Divide screen: left form, right image
        c.add(p);
        c.add(imagePanel);
        c.setBackground(Color.WHITE);

        // ===================== Action Listeners =========================
        b1.addActionListener(a -> {
            new first();
            dispose();
        });

        b2.addActionListener(a -> {
            String user = t1.getText();
            String newValue = t2.getText();

            if (user.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Enter username!");
                return;
            }

            String url = "jdbc:mysql://localhost:3306/attendence";
            try (Connection con = DriverManager.getConnection(url, "root", "$hubham2005Dec12")) {
                String sql = "update teacher set password =? where username=?";
                try (PreparedStatement pst = con.prepareStatement(sql)) {
                    pst.setString(1, newValue);
                    pst.setString(2, user);

                    int rows = pst.executeUpdate();
                    if (rows > 0) {
                        JOptionPane.showMessageDialog(null, "Successfully updated");
                    } else {
                        JOptionPane.showMessageDialog(null, "Username not found!");
                    }

                    t1.setText("");
                    t2.setText("");

                    new first();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        });

        // ===================== Frame Settings =========================
        setVisible(true);
        setSize(1200, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Attendance Management System");
    }

    public static void main(String[] args) {
        new Forget();
    }
}
