import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.SoftBevelBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import javax.swing.border.Border;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.CallableStatement;

class Menu extends JFrame {
    Menu(String username) {
        String teacher = username;
        Font f2 = new Font("Calibri", Font.PLAIN, 20);

        // Frame setup
        setTitle("Home");
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Container c = getContentPane();
        c.setLayout(new BorderLayout());
        c.setBackground(new Color(183, 223, 250));

        // Welcome title at the top of the window
        JLabel title = new JLabel("Welcome " + username, JLabel.CENTER);
        title.setFont(new Font("Georgia", Font.BOLD, 50));
        title.setForeground(new Color(0x100909));
        title.setBorder(BorderFactory.createEmptyBorder(60, 0, 20, 0));
        c.add(title, BorderLayout.NORTH);

        // A container panel to hold and center the main content panel
        JPanel centerContainer = new JPanel(new GridBagLayout());
        centerContainer.setBackground(new Color(183, 223, 250));
        c.add(centerContainer, BorderLayout.CENTER);

        // Main content panel
        JPanel p = new JPanel();
        p.setBackground(new Color(255, 255, 255));
        p.setLayout(new BorderLayout());
        p.setBorder(new SoftBevelBorder(BevelBorder.RAISED));
        p.setPreferredSize(new Dimension(800, 450));

        centerContainer.add(p, new GridBagConstraints());

        // Subtitle inside the panel
        JLabel subtitle = new JLabel("Main Menu", JLabel.CENTER);
        subtitle.setFont(new Font("Arial", Font.BOLD, 40));
        subtitle.setForeground(new Color(35, 41, 96));
        subtitle.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        p.add(subtitle, BorderLayout.NORTH);

        // Panel to hold the main 6 buttons in a grid
        JPanel mainButtonsPanel = new JPanel();
        mainButtonsPanel.setBackground(Color.WHITE);
        mainButtonsPanel.setLayout(new GridLayout(3, 2, 20, 20));

        JButton[] buttons = {
                new JButton("Update Students"),
                new JButton("Attendance Sheet"),
                new JButton("Log Out"),
                new JButton("Student Information"),
                new JButton("Delete Account"),
                new JButton("Profile Setting")
        };

        Dimension buttonSize = new Dimension(350, 60);

        for (JButton btn : buttons) {
            btn.setFont(f2);
            btn.setBackground(new Color(35, 41, 96));
            btn.setForeground(Color.WHITE);
            btn.setPreferredSize(buttonSize);
            addHoverEffect(btn);
            mainButtonsPanel.add(btn);
        }

        // Panel to hold the Reset button centered
        JPanel resetButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        resetButtonPanel.setBackground(Color.WHITE);
        JButton resetButton = new JButton("Reset");
        resetButton.setFont(f2);
        resetButton.setBackground(new Color(35, 41, 96));
        resetButton.setForeground(Color.WHITE);
        resetButton.setPreferredSize(buttonSize);
        addHoverEffect(resetButton);
        resetButtonPanel.add(resetButton);

        // Create a final panel to stack the two button panels
        JPanel allButtonsPanel = new JPanel(new BorderLayout(0, 20));
        allButtonsPanel.setBackground(Color.WHITE);
        allButtonsPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        allButtonsPanel.add(mainButtonsPanel, BorderLayout.CENTER);
        allButtonsPanel.add(resetButtonPanel, BorderLayout.SOUTH);

        p.add(allButtonsPanel, BorderLayout.CENTER);

        // Action Listeners for the 6 main buttons
        buttons[0].addActionListener(a -> {
            new info(username);
            dispose();
        });
        buttons[1].addActionListener(a -> {
            new Student(username);
            dispose();
        });
        buttons[2].addActionListener(a -> {
            JOptionPane.showMessageDialog(null, "LogOut Successful");
            dispose();
        });
        buttons[3].addActionListener(a -> {
            new Student1(username);
            dispose();
        });
        buttons[4].addActionListener(a -> {
            String user = teacher;
            String url = "jdbc:mysql://localhost:3306/attendence";
            try (Connection con = DriverManager.getConnection(url, "root", "$hubham2005Dec12")){
                String sql = "DELETE FROM teacher WHERE username = ?";
                try(PreparedStatement pst = con.prepareStatement(sql))
                {
                    pst.setString(1, user);
                    pst.executeUpdate();
                    JOptionPane.showMessageDialog(null,"Account deleted successfully");
                    new LoginPage();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        });
        buttons[5].addActionListener(a -> {
            new Setting(username);
            dispose();
        });

        // Action Listener for the Reset button
        resetButton.addActionListener(a -> {

            int choice = JOptionPane.showConfirmDialog(this,
                    "Do you want to reset full app data?",
                    "confirm",JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/attendence", "root", "$hubham2005Dec12");
                     CallableStatement stmt = con.prepareCall("{CALL clearTables()}")) {

                    stmt.execute();
                    JOptionPane.showMessageDialog(null, "All tables reset successfully!");

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                }
            }

            else{
                JComboBox<String> year = new JComboBox<>(new String[]{"FE", "SE", "TE", "BE"});
                JComboBox<String> div = new JComboBox<>(new String[]{"A", "B", "C", "D"});
                JPanel popup = new JPanel(new GridLayout(2, 2, 10, 10));
                popup.add(new JLabel("Select Year:"));
                popup.add(year);
                popup.add(new JLabel("Select Division:"));
                popup.add(div);
                int result = JOptionPane.showConfirmDialog(null, popup, "Select Year and Division", JOptionPane.OK_CANCEL_OPTION);
                if (result == JOptionPane.OK_OPTION) {
                    String table = (year.getSelectedItem().toString() + div.getSelectedItem().toString()).toLowerCase();
                    try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/attendence", "root", "$hubham2005Dec12");
                         Statement stmt = con.createStatement()) {
                        stmt.executeUpdate("TRUNCATE TABLE " + table);
                        JOptionPane.showMessageDialog(null, "Table '" + table + "' reset successfully!");
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
                    }
                }
            }
        });

        setVisible(true);
    }

    void addHoverEffect(JButton button) {
        button.addMouseListener(new MouseAdapter()
        {
            public void mouseEntered(MouseEvent e)
            {
                button.setBackground(new Color(100, 120, 180));
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                button.setBorder(BorderFactory.createRaisedBevelBorder());
                button.setFont(new Font("Calibri", Font.BOLD, 22));
                button.setForeground(Color.YELLOW);
            }

            public void mouseExited(MouseEvent e)
            {
                button.setBackground(new Color(35, 41, 96));
                button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
                button.setFont(new Font("Calibri", Font.PLAIN, 20));
                button.setForeground(Color.WHITE);
            }
        });
    }

    public static void main(String[] args) {
        new Menu("ADINATH");
    }
}