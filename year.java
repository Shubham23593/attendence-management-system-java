//import javax.swing.*;
//import javax.swing.border.BevelBorder;
//import javax.swing.border.SoftBevelBorder;
//import java.awt.*;
//import java.awt.event.MouseAdapter;
//import java.awt.event.MouseEvent;
//
//
//class Student extends JFrame
//{
//   Student(String username)
//   {
//       Font f = new Font("futura", Font.BOLD, 40);
//       Font f2 = new Font("Calibri", Font.PLAIN, 22);
//
//       JPanel p = new JPanel();
//       p.setBounds(440,100,600,600);
//       p.setBackground(new Color(255, 255, 255));
//
//       p.setLayout(null);
//
//
//       p.setBorder(new SoftBevelBorder(BevelBorder.RAISED));
//
//       JLabel j1 = new JLabel("Choose Your Year",JLabel.CENTER);
//       j1.setFont(new Font("SansSerif", Font.BOLD, 40));
//       j1.setForeground(new Color(23, 27, 99));
//       j1.setForeground(Color.BLACK);
//
//       JButton b1 = new JButton("Fe");
//       b1.setFont(f2);
//       addHoverEffect(b1);
//       JButton b2 = new JButton("Se");
//       b2.setFont(f2);
//       addHoverEffect(b2);
//       JButton b3 = new JButton("Te");
//       addHoverEffect(b3);
//       b3.setFont(f2);
//       JButton b4 = new JButton("Be");
//       addHoverEffect(b4);
//       b4.setFont(f2);
//       JButton b5 = new JButton("Back");
//       addHoverEffect(b5);
//       b5.setFont(f2);
//       JButton b6 = new JButton("Next");
//       addHoverEffect(b6);
//       b6.setFont(f2);
//
//       Color c1 = new Color(35, 41, 96);
//
//       b1.setBackground(c1);
//       b1.setForeground(Color.WHITE);
//       b2.setBackground(c1);
//       b2.setForeground(Color.WHITE);
//       b3.setBackground(c1);
//       b3.setForeground(Color.WHITE);
//       b4.setBackground(c1);
//       b4.setForeground(Color.WHITE);
//       b5.setBackground(c1);
//       b5.setForeground(Color.WHITE);
//       b6.setBackground(c1);
//       b6.setForeground(Color.WHITE);
//
//
//       p.add(j1);
//       p.add(b1);
//       p.add(b2);
//       p.add(b3);
//       p.add(b4);
//       p.add(b5);
////       p.add(b6);
//
//
//
//
//       Container c = getContentPane();
//       c.setLayout(null);
//
//       j1.setBounds(30, 50, 600, 80);
//
//       b1.setBounds(50, 200, 200, 50);
//       b2.setBounds(350, 200, 200, 50);
//
//       b3.setBounds(50, 300, 200, 50);
//       b4.setBounds(350, 300, 200, 50);
//
//       b5.setBounds(30,500,100,50);
//       b6.setBounds(480,500,100,50);
//
//       c.add(p);
//       c.setBackground(new Color(183, 223, 250));
//
////       c.add(j1);
////       c.add(b1);
////       c.add(b2);
////       c.add(b3);
////       c.add(b4);
////       c.add(b5);
//
//        b1.addActionListener(
//                a->{
//                    new Div(username);
//                    dispose();
//                }
//        );
//        b2.addActionListener(
//                a->{
//                    new Div1(username);
//                    dispose();
//                }
//        );
//        b3.addActionListener(
//                a->{
//                    new Div2(username);
//                    dispose();
//                }
//        );
//        b4.addActionListener(
//                a->{
//                    new Div3(username);
//                    dispose();
//                }
//        );
//
//        b5.addActionListener(
//                a->{
//                    new Menu(username);
//                    dispose();
//                }
//        );
//
//
//
//
//
//       setVisible(true);
//       setSize(2000,850);
//       setLocationRelativeTo(null);
//       setDefaultCloseOperation(EXIT_ON_CLOSE);
//       setTitle("Choose year");
//   }
//    void addHoverEffect(JButton button) {
//        button.addMouseListener(new MouseAdapter()
//                                {
//                                    public void mouseEntered(MouseEvent e)
//                                    {
//                                        button.setBackground(new Color(100, 120, 180));
//                                        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
//                                        button.setBorder(BorderFactory.createRaisedBevelBorder());
//                                        button.setFont(new Font("Calibri", Font.BOLD, 22));
//
//                                        button.setForeground(Color.YELLOW);
//
//
//                                    }
//
//
//                                    public void mouseExited(MouseEvent e)
//                                    {
//                                        button.setBackground(new Color(35, 41, 96));
//                                        button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
//                                        button.setFont(new Font("Calibri", Font.PLAIN, 26));
//                                        button.setForeground(Color.WHITE);
//                                    }
//                                }
//        );
//    }
//}
//class year
//{
//    public static void main(String[] args) {
//        Student a = new Student("Valaya");
//
//
//    }
//}
//
//

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class Student extends JFrame {

    Student(String username) {
        // Frame settings
        setTitle("Choose year");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 850);
        setLocationRelativeTo(null);
        setResizable(true);

        // Use GridBagLayout for the main content pane to center the white panel
        getContentPane().setLayout(new GridBagLayout());
        getContentPane().setBackground(new Color(183, 223, 250));

        // Main panel (the white card)
        JPanel p = new JPanel();
        p.setBackground(new Color(255, 255, 255));
        p.setLayout(new GridBagLayout());
        p.setBorder(new SoftBevelBorder(BevelBorder.RAISED));
        p.setPreferredSize(new Dimension(800, 600));

        // Add panel p to the center of the frame
        GridBagConstraints gbcFrame = new GridBagConstraints();
        getContentPane().add(p, gbcFrame);

        // GridBagConstraints for the panel's components
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);

        // Title
        JLabel j1 = new JLabel("Choose Your Year", JLabel.CENTER);
        j1.setFont(new Font("SansSerif", Font.BOLD, 40));
        j1.setForeground(Color.BLACK);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2; // Span across two columns
        gbc.weighty = 0.5; // Push to the top
        gbc.anchor = GridBagConstraints.CENTER;
        p.add(j1, gbc);

        // Button styling
        Font btnFont = new Font("Calibri", Font.PLAIN, 22);
        Color btnColor = new Color(35, 41, 96);
        Dimension btnSize = new Dimension(200, 50);

        // Buttons "Fe" and "Se"
        JButton b1 = createStyledButton("Fe", btnFont, btnColor, btnSize);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weighty = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        p.add(b1, gbc);

        JButton b2 = createStyledButton("Se", btnFont, btnColor, btnSize);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        p.add(b2, gbc);

        // Buttons "Te" and "Be"
        JButton b3 = createStyledButton("Te", btnFont, btnColor, btnSize);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        p.add(b3, gbc);

        JButton b4 = createStyledButton("Be", btnFont, btnColor, btnSize);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        p.add(b4, gbc);


        JButton b5 = createStyledButton("Back", btnFont, btnColor, btnSize);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.weighty = 1.0; // Push to the bottom
        gbc.anchor = GridBagConstraints.SOUTH; // Center horizontally at the bottom
        gbc.insets = new Insets(0, 0, 200, 0); // Bottom margin
        p.add(b5, gbc);

        // Action Listeners
        b1.addActionListener(a -> {
            new Div(username);
            dispose();
        });
        b2.addActionListener(a -> {
            new Div1(username);
            dispose();
        });
        b3.addActionListener(a -> {
            new Div2(username);
            dispose();
        });
        b4.addActionListener(a -> {
            new Div3(username);
            dispose();
        });
        b5.addActionListener(a -> {
            new Menu(username);
            dispose();
        });

        setVisible(true);
    }

    private JButton createStyledButton(String text, Font font, Color bgColor, Dimension size) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setPreferredSize(size);
        addHoverEffect(button);
        return button;
    }

    void addHoverEffect(JButton button) {
        // Store original properties for restoration
        Border originalBorder = button.getBorder();
        Color originalBg = button.getBackground();
        Color originalFg = button.getForeground();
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
                button.setBackground(originalBg);
                button.setBorder(originalBorder);
                button.setFont(originalFont);
                button.setForeground(originalFg);
            }
        });
    }
}

class year {
    public static void main(String[] args) {
        new Student("Valaya");
    }
}