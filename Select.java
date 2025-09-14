//import javax.swing.*;
//import java.awt.*;
//
//class choose extends JFrame
//{
//    choose()
//    {
//        JLabel title = new JLabel("Choose Login", JLabel.CENTER);
//        title.setFont(new Font("calibri", Font.BOLD, 45));
//        title.setBounds(500, 100, 500, 80);
//
////
//        JButton a1 = new JButton("New Login");
//        JButton t1 = new JButton("Existing Login");
//
//
//        a1.setFont(new Font("Arial", Font.PLAIN, 16));
//        t1.setFont(new Font("Arial", Font.PLAIN, 16));
//
//
//        Container c = getContentPane();
//        c.setLayout(null);
//
//
//        a1.setBounds(650, 300, 200, 50);
//        t1.setBounds(650, 400, 200, 50);
//
//
//        c.add(title);
//        c.add(a1);
//        c.add(t1);
//
//        a1.addActionListener(
//                a->{
//                        new SignUp();
//                        dispose();
//                }
//        );
//
//        t1.addActionListener(
//                a->{
//                        new first();
//                        dispose();
//                }
//        );
//
//        setVisible(true);
//        setSize(2000,850);
//        setLocationRelativeTo(null);
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
//        setTitle("Select");
//    }
//}
//class Select
//{
//    public static void main(String[] args) {
//        new choose();
//    }
//}