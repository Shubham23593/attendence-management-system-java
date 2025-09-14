//import java.awt.*;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import javax.swing.*;
//import javax.swing.border.BevelBorder;
//import javax.swing.border.SoftBevelBorder;
//
//class Setting extends JFrame
//{
//    Setting(String username)
//    {
//        Font f = new Font("Calibri", Font.PLAIN, 26);
//
//        JPanel p = new JPanel();
//        p.setBounds(300,80,670,600);
//        p.setBackground(new Color(255, 255, 255));
//        p.setLayout(null);
//
//        p.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
//
//
//        JLabel title = new JLabel("Profile Settings");
//        title.setFont(new Font("SansSerif", Font.BOLD, 40));
//        title.setBounds(180, 30, 400, 50);
//        title.setForeground(new Color(23, 27, 99));
//        p.add(title);
//
//        JLabel l1 = new JLabel("Select to Update");
//        JComboBox<String> box = new JComboBox<>(new String[]{"Username","Password", "PhoneNo", "Email"});
//        l1.setFont(f);
//        box.setFont(f);
//        l1.setBounds(100,150,400,30);
//        box.setBounds(350,150,200,30);
//        p.add(l1);
//        p.add(box);
//
//        JLabel l2 = new JLabel("Enter new value");
//        JTextField t2 = new JTextField();
//        l2.setFont(f);
//        t2.setFont(f);
//        l2.setBounds(100,300,400,30);
//        t2.setBounds(350,300,200,30);
//        p.add(l2);
//        p.add(t2);
//
//        JButton b1 = new JButton("Back");
//        b1.setFont(f);
//        b1.setBounds(90,450,150,40);
//        b1.setForeground(Color.WHITE);
//        b1.setBackground(new Color(35, 41, 96));
//        p.add(b1);
//
//        JButton b2 = new JButton("Update");
//        b2.setFont(f);
//        b2.setBounds(440,450,150,40);
//        b2.setForeground(Color.WHITE);
//        b2.setBackground(new Color(35, 41, 96));
//        p.add(b2);
//
//        Container c = getContentPane();
//        c.setLayout(null);
//        c.add(p);
//        c.setBackground(new Color(183, 223, 250));
//
//
//        b2.addActionListener(
//                a->
//                {
//                    String s1= box.getSelectedItem().toString().toLowerCase();
//                    String s2=t2.getText();
//
//                    if(s2.isEmpty())
//                    {
//                        JOptionPane.showMessageDialog(null,"Cannot enter value");
//                        return;
//                    }
//
//                    //database
//                    String url="jdbc:mysql://localhost:3306/attendence";
//                    try(Connection con= DriverManager.getConnection(url,"root","Sid@53da$e"))
//                    {
//                        String sql="update teacher set "+s1+"=? where username=?";
//                        try(PreparedStatement pst= con.prepareStatement(sql))
//                        {
//                            pst.setString(1,s2);
//                            pst.setString(2,username);
//                            pst.executeUpdate();
//
//                            JOptionPane.showMessageDialog(null,"Successfully updated");
//                            t2.setText("");
//
//                        }
//                    }catch(Exception e)
//                    {
//                        JOptionPane.showMessageDialog(null,e.getMessage());
//                        return;
//                    }
//
//                    if(s1.equals("username"))
//                    {
//                        dispose();
//                        new Setting(s2);
//                        //String url = "jdbc:mysql://localhost:3306/batch2";
//                        try(Connection con = DriverManager.getConnection(url,"root","Sid@53da$e"))
//                        {
//                            String sql = "update teacher set username = ? where username = ?";
//                            try(PreparedStatement pst = con.prepareStatement(sql))
//                            {
//                                pst.setString(1,s2);
//                                pst.setString(2,username);
//                                pst.executeUpdate();
//                            }
//                            catch(Exception e)
//                            {
//                                System.out.println(e.getMessage());
//                            }
//                        } catch (Exception e) {
//                            JOptionPane.showMessageDialog(null, e.getMessage());
//                        }
//
//                    }
//                }
//        );
//
//        b1.addActionListener(
//                a->{
//                    new Menu(username);
//                    dispose();
//                }
//        );
//
//        setVisible(true);
//        setSize(2000,850);
//        setLocationRelativeTo(null);
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
//        setTitle("Profile Setting");
//    }
//
//}
//class Profile
//{
//    public static void main(String[] args)
//    {
//        Setting s1 = new Setting("username");
//    }
//}

import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class Setting extends JFrame {

    Setting(String username) {
        Font f = new Font("Calibri", Font.PLAIN, 26);
        Font buttonFont = new Font("Calibri", Font.PLAIN, 26);

        setTitle("Profile Setting");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(183, 223, 250));
        add(mainPanel);

        JPanel formPanel = new JPanel(new GridLayout(5, 1, 10, 20));
        formPanel.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));
        formPanel.setBackground(Color.WHITE);
        formPanel.setPreferredSize(new Dimension(650, 400));

        JLabel title = new JLabel("Profile Settings", JLabel.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 40));
        title.setForeground(new Color(23, 27, 99));

        JPanel row1 = new JPanel(new GridLayout(1, 2, 20, 0));
        row1.setBackground(Color.WHITE);
        JLabel l1 = new JLabel("Select to Update");
        l1.setFont(f);
        JComboBox<String> box = new JComboBox<>(new String[]{"Username", "Password", "PhoneNo", "Email"});
        box.setFont(f);
        row1.add(l1);
        row1.add(box);

        JPanel row2 = new JPanel(new GridLayout(1, 2, 20, 0));
        row2.setBackground(Color.WHITE);
        JLabel l2 = new JLabel("Enter new value");
        l2.setFont(f);
        JTextField t2 = new JTextField();
        t2.setFont(f);
        row2.add(l2);
        row2.add(t2);

        JPanel row3 = new JPanel();
        row3.setBackground(Color.WHITE);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 40, 0));
        buttonPanel.setBackground(Color.WHITE);

        JButton b1 = new JButton("Back");
        b1.setFont(buttonFont);
        b1.setForeground(Color.WHITE);
        b1.setBackground(new Color(35, 41, 96));
        addHoverEffect(b1);

        JButton b2 = new JButton("Update");
        b2.setFont(buttonFont);
        b2.setForeground(Color.WHITE);
        b2.setBackground(new Color(35, 41, 96));
        addHoverEffect(b2);

        buttonPanel.add(b1);
        buttonPanel.add(b2);

        formPanel.add(title);
        formPanel.add(row1);
        formPanel.add(row2);
        formPanel.add(row3);
        formPanel.add(buttonPanel);

        mainPanel.add(formPanel, new GridBagConstraints());

        b2.addActionListener(a -> {
            String selectedOption = box.getSelectedItem().toString().toLowerCase();
            String newValue = t2.getText();

            if (newValue.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Cannot enter value");
                return;
            }

            String url = "jdbc:mysql://localhost:3306/attendence";

            try (Connection con = DriverManager.getConnection(url, "root", "$hubham2005Dec12")) {
                String sql = "update teacher set " + selectedOption + "=? where username=?";
                try (PreparedStatement pst = con.prepareStatement(sql)) {
                    pst.setString(1, newValue);
                    pst.setString(2, username);
                    pst.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Successfully updated");
                    t2.setText("");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
                return;
            }

            if (selectedOption.equals("username")) {
                dispose();
                new Setting(newValue);
            }
        });

        b1.addActionListener(a -> {
            new Menu(username);
            dispose();
        });

        setVisible(true);
    }

    void addHoverEffect(JButton button) {
        Border originalBorder = button.getBorder();
        Font originalFont = button.getFont();

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(100, 120, 180));
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                button.setBorder(BorderFactory.createRaisedBevelBorder());
                button.setFont(new Font("Calibri", Font.BOLD, 22));
                button.setForeground(Color.YELLOW);
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(35, 41, 96));
                button.setBorder(originalBorder);
                button.setFont(originalFont);
                button.setForeground(Color.WHITE);
            }
        });
    }

    public static void main(String[] args) {
        new Setting("username");
    }
}