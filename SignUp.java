//import javax.swing.*;
//import java.awt.*;
//import javax.swing.BorderFactory;
//import javax.swing.border.*;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//
//class SignUp extends JFrame{
//
//    SignUp()
//    {
//        Font f = new Font("Calibri", Font.PLAIN, 26);
//
//        JPanel p = new JPanel();
//        p.setBounds(420,80,640,600);
//        p.setBackground(Color.WHITE);
//        p.setLayout(null);
//
////        Border blackline = BorderFactory.createLineBorder(Color.BLACK,8);
//        p.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
//
//
//        JLabel title = new JLabel("Sign Up");
//        title.setFont(new Font("SansSerif", Font.BOLD, 40));
//        title.setBounds(240, 30, 400, 50);
//        title.setForeground(new Color(23, 27, 99));
//        p.add(title);
//
//        JLabel l1 = new JLabel("Username");
//        JTextField t1 = new JTextField(20);
//        l1.setFont(f);
//        t1.setFont(f);
//        l1.setBounds(100,150,200,30);
//        t1.setBounds(320,150,200,30);
//        p.add(l1);
//        p.add(t1);
//
//        JLabel l2 = new JLabel("Password");
//        JTextField t2 = new JTextField(20);
//        l2.setFont(f);
//        t2.setFont(f);
//        l2.setBounds(100,200,200,30);
//        t2.setBounds(320,200,200,30);
//        p.add(l2);
//        p.add(t2);
//
//        JLabel l3 = new JLabel("Confirm Password");
//        JTextField t3 = new JTextField(20);
//        l3.setFont(f);
//        t3.setFont(f);
//        l3.setBounds(100,250,200,30);
//        t3.setBounds(320,250,200,30);
//        p.add(l3);
//        p.add(t3);
//
//        JLabel l4 = new JLabel("Phone Number");
//        JTextField t4 = new JTextField(20);
//        l4.setFont(f);
//        t4.setFont(f);
//        l4.setBounds(100,300,200,30);
//        t4.setBounds(320,300,200,30);
//        p.add(l4);
//        p.add(t4);
//
//        JLabel l5 = new JLabel("Email Id");
//        JTextField t5 = new JTextField(20);
//        l5.setFont(f);
//        t5.setFont(f);
//        l5.setBounds(100,350,200,30);
//        t5.setBounds(320,350,200,30);
//        p.add(l5);
//        p.add(t5);
//
//        JLabel l6 = new JLabel("Gender");
//        JComboBox<String> box = new JComboBox<>(new String[]{"Male", "Female"});
//        l6.setFont(f);
//        box.setFont(f);
//        l6.setBounds(100,400,200,30);
//        box.setBounds(320,400,200,30);
//        p.add(l6);
//        p.add(box);
//
//        JButton b1 = new JButton("Back");
//        b1.setBounds(120,500,100,40);
//        b1.setFont(f);
//        b1.setForeground(Color.WHITE);
//        b1.setBackground(new Color(35, 41, 96));
//        p.add(b1);
//
//        JButton b2 = new JButton("Next");
//        b2.setBounds(420,500,100,40);
//        b2.setFont(f);
//        b2.setForeground(Color.WHITE);
//        b2.setBackground(new Color(35, 41, 96));
//        p.add(b2);
//
////        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("photos/back.jpeg"));
////        JLabel image = new JLabel(i1);
////        image.setBounds(0,0,1600,1600);
//
//        Container c = getContentPane();
//        c.setLayout(null);
//        c.add(p);
////        c.add(image);
//        c.setBackground(new Color(183, 223, 250));
//
//        b1.addActionListener(
//                a->{
//                    new first();
//                    dispose();
//                }
//        );
//
//        b2.addActionListener(
//                a-> {
////
//                    String s1 = t4.getText().trim();
//                    String email = t5.getText().trim();
//
//                    if (t2.getText().equals(t3.getText()) && s1.matches("\\d{10}") && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
//                        String url = "jdbc:mysql://localhost:3306/attendence";
//                        try (Connection con = DriverManager.getConnection(url, "root", "Omk@r9090")) {
//                            String sql = "INSERT INTO teacher(username, password, phoneno, emailid, gender) VALUES(?, ?, ?, ?, ?)";
//                            try (PreparedStatement pst = con.prepareStatement(sql)) {
//                                pst.setString(1, t1.getText());
//                                pst.setString(2, t2.getText());
//                                pst.setString(3, t4.getText());
//                                pst.setString(4, t5.getText());
//                                pst.setString(5, box.getSelectedItem().toString());
//
//                                pst.executeUpdate();
//                                JOptionPane.showMessageDialog(null, "Sign up is successful");
//                                new first();
//                                  dispose();
//                            }
//                        } catch (Exception e) {
//                            JOptionPane.showMessageDialog(null, e.getMessage());
//                        }
//                    } else {
//                        if (!t2.getText().equals(t3.getText())) {
//                            JOptionPane.showMessageDialog(null, "Password is not matching");
//                        } else if (!s1.matches("\\d{10}")) {
//                            JOptionPane.showMessageDialog(null, "Phone number should contain 10 digits");
//                        } else if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
//                            JOptionPane.showMessageDialog(null, "Invalid Email ID! Please include '@' in the email address.");
//                        }
//                    }
//                }
//        );
//
//
//        setVisible(true);
//        setSize(2000,850);
//        setLocationRelativeTo(null);
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
//        setTitle("Attendance Management System");
//    }
//
//    public static void main(String[] args) {
//        new SignUp();
//    }
//}

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.border.*;
import java.sql.*;

class SignUp extends JFrame {

    JPanel p;

    SignUp() {
        Font f = new Font("Calibri", Font.PLAIN, 26);

        p = new JPanel();
        p.setLayout(null);
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
        getContentPane().add(p);
        getContentPane().setBackground(new Color(183, 223, 250));
        setLayout(null);

        JLabel title = new JLabel("Sign Up");
        title.setFont(new Font("SansSerif", Font.BOLD, 40));
        title.setForeground(new Color(23, 27, 99));
        title.setBounds(240, 30, 400, 50);
        p.add(title);

        Font labelFont = f;
        int labelX = 100, inputX = 320, width = 200, height = 30, yGap = 50, startY = 150;

        JLabel l1 = new JLabel("Username");
        JTextField t1 = new JTextField(20);
        JLabel l2 = new JLabel("Password");
        JTextField t2 = new JTextField(20);
        JLabel l3 = new JLabel("Confirm Password");
        JTextField t3 = new JTextField(20);
        JLabel l4 = new JLabel("Phone Number");
        JTextField t4 = new JTextField(20);
        JLabel l5 = new JLabel("Email Id");
        JTextField t5 = new JTextField(20);
        JLabel l6 = new JLabel("Gender");
        JComboBox<String> box = new JComboBox<>(new String[]{"Male", "Female"});

        JLabel[] labels = {l1, l2, l3, l4, l5, l6};
        Component[] fields = {t1, t2, t3, t4, t5, box};

        for (int i = 0; i < labels.length; i++) {
            labels[i].setFont(labelFont);
            labels[i].setBounds(labelX, startY + i * yGap, width, height);
            p.add(labels[i]);

            fields[i].setFont(labelFont);
            fields[i].setBounds(inputX, startY + i * yGap, width, height);
            p.add(fields[i]);
        }

        JButton b1 = new JButton("Back");
        JButton b2 = new JButton("Next");

        b1.setBounds(120, 500, 100, 40);
        b2.setBounds(420, 500, 100, 40);
        b1.setFont(f);
        b2.setFont(f);
        b1.setForeground(Color.WHITE);
        b2.setForeground(Color.WHITE);
        b1.setBackground(new Color(35, 41, 96));
        b2.setBackground(new Color(35, 41, 96));
        p.add(b1);
        p.add(b2);

        b1.addActionListener(e -> {
            new first();
            dispose();
        });

        b2.addActionListener(e -> {
            String s1 = t4.getText().trim();
            String email = t5.getText().trim();

            if (t2.getText().equals(t3.getText()) && s1.matches("\\d{10}") &&
                    email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/attendence", "root", "$hubham2005Dec12")) {
                    String sql = "INSERT INTO teacher(username, password, phoneno, email, gender) VALUES(?, ?, ?, ?, ?)";
                    try (PreparedStatement pst = con.prepareStatement(sql)) {
                        pst.setString(1, t1.getText());
                        pst.setString(2, t2.getText());
                        pst.setString(3, t4.getText());
                        pst.setString(4, t5.getText());
                        pst.setString(5, box.getSelectedItem().toString());

                        pst.executeUpdate();
                        JOptionPane.showMessageDialog(null, "Sign up is successful");
                        new first();
                        dispose();
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            } else {
                if (!t2.getText().equals(t3.getText())) {
                    JOptionPane.showMessageDialog(null, "Password is not matching");
                } else if (!s1.matches("\\d{10}")) {
                    JOptionPane.showMessageDialog(null, "Phone number should contain 10 digits");
                } else if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                    JOptionPane.showMessageDialog(null, "Invalid Email ID! Please include '@' in the email address.");
                }
            }
        });

        // Window Resize Responsiveness
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                Dimension d = getSize();
                int pw = 640, ph = 600;
                p.setBounds((d.width - pw) / 2, (d.height - ph) / 2, pw, ph);
            }
        });

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1000, 700));
        setTitle("Attendance Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SignUp();
    }
}