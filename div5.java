//import javax.swing.*;
//import javax.swing.border.BevelBorder;
//import javax.swing.border.SoftBevelBorder;
//import java.awt.*;
//import java.awt.event.MouseAdapter;
//import java.awt.event.MouseEvent;
//
//class Div5 extends JFrame {
//    Div5(String username) {
//
//        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
//        int width = screenSize.width;
//        int height = screenSize.height;
//
//        JLabel title = new JLabel("Choose Division", JLabel.CENTER);
//        title.setFont(new Font("Arial", Font.BOLD, 40));
//        title.setForeground(new Color(35,41,96));
//        title.setBounds(200,35,600,50);
//
//        JPanel p = new JPanel();
//        int panelWidth = width - 550;
//        int panelHeight = height - 250;
//        p.setBounds(270, 90, panelWidth, panelHeight);
//        p.setBackground(new Color(255, 255, 255));
//        p.setLayout(null);
//        p.setBorder(new SoftBevelBorder(BevelBorder.RAISED));
//
//        JButton A = new JButton("Div A");
//        addHoverEffect(A);
//        JButton B = new JButton("Div B");
//        addHoverEffect(B);
//        JButton C = new JButton("Div C");
//        addHoverEffect(C);
//
//        p.add(title);
//        p.add(A);
//        p.add(B);
//        p.add(C);
//
//
//
//
//        A.setFont(new Font("Arial", Font.BOLD, 20));
//        B.setFont(new Font("Arial", Font.BOLD, 20));
//        C.setFont(new Font("Arial", Font.BOLD, 20));
//
//        A.setBackground(new Color(35, 41, 96));
//        B.setBackground(new Color(35, 41, 96));
//        C.setBackground(new Color(35, 41, 96));
//
//        A.setForeground(Color.WHITE);
//        B.setForeground(Color.WHITE);
//        C.setForeground(Color.WHITE);
//
//        JButton bButton = new JButton("Back");
//        addHoverEffect(bButton);
//        bButton.setFont(new Font("Arial", Font.BOLD, 20));
//        bButton.setBackground(new Color(35, 41, 96));
//        bButton.setForeground(Color.WHITE);
//        p.add(bButton);
//
//        Container c = getContentPane();
//        c.setLayout(null);
//        c.setBackground(new Color(135, 197, 237));
//
////        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
////        setSize(screenSize);
////        setUndecorated(true);
////        setResizable(false);
//
////        int windowWidth = screenSize.width;
////        int windowHeight = screenSize.height;
//
//        A.setBounds(350,150,250,50);
//        B.setBounds(350,250,250,50);
//        C.setBounds(350,350,250,50);
//        bButton.setBounds(80,510,200,50);
//
////        c.add(title);
////        c.add(A);
////        c.add(B);
////        c.add(C);
//        c.add(p);
////        c.add(bButton);
//
//        bButton.addActionListener(
//                a->{
//                    new Student1(username);
//                    dispose();
//                }
//        );
//
//        A.addActionListener(a -> {
//            new Table03(username);
//            dispose();
//        });
//
//        B.addActionListener(
//                a->
//                {
//                    new Table04(username);
//                    dispose();
//                }
//        );
//        C.addActionListener(
//                a->
//                {
//                    new Table05(username);
//                    dispose();
//                }
//        );
//
//        setVisible(true);
//        setSize(2000,850);
//        setLocationRelativeTo(null);
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
//        setTitle("Choose Division");
//    }
//    void addHoverEffect(JButton button)
//    {
//        button.addMouseListener(new MouseAdapter() {
//                                    public void mouseEntered(MouseEvent e)
//                                    {
//                                        button.setBackground(new Color(100, 120, 180));
//                                        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
//                                        button.setBorder(BorderFactory.createRaisedBevelBorder());
//                                        button.setFont(new Font("Calibri", Font.BOLD, 22));
//
//                                        button.setForeground(Color.YELLOW);
//                                    }
//                                    public void mouseExited(MouseEvent e)
//                                    {
//                                        button.setBackground(new Color(35, 41, 96));
//                                        button.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
//                                        button.setFont(new Font("Calibri", Font.PLAIN, 20));
//                                        button.setForeground(Color.WHITE);
//                                    }
//                                }
//        );
//    }
//    public static void main(String[] args) {
//        new Div5("");
//    }
//}
import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class Div5 extends JFrame {

    Div5(String username) {
        // Frame settings
        setTitle("Choose Division");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 850); // Set a fixed size
        setLocationRelativeTo(null); // Center the frame on the screen
        setResizable(true); // Prevents the user from resizing the window

        // Use GridBagLayout for the main content pane to center the white panel
        getContentPane().setLayout(new GridBagLayout());
        getContentPane().setBackground(new Color(135, 197, 237));

        // Main panel (the white card)
        JPanel p = new JPanel();
        p.setBackground(new Color(255, 255, 255));
        p.setLayout(new GridBagLayout());
        p.setBorder(new SoftBevelBorder(BevelBorder.RAISED));
        p.setPreferredSize(new Dimension(800, 600)); // Initial preferred size for the card

        // Add panel p to the center of the frame
        GridBagConstraints gbcFrame = new GridBagConstraints();
        gbcFrame.insets = new Insets(50, 50, 50, 50); // Padding around the card
        getContentPane().add(p, gbcFrame);

        // GridBagConstraints for the panel's components
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("Choose Division", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(new Color(35, 41, 96));
        gbc.gridy = 0;
        gbc.weighty = 0.5; // Distributes space at the top
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 10, 40, 10);
        p.add(title, gbc);

        // Buttons
        Font btnFont = new Font("Arial", Font.BOLD, 20);
        Color btnColor = new Color(35, 41, 96);
        Dimension btnSize = new Dimension(250, 50);

        JButton A = createStyledButton("Div A", btnFont, btnColor, btnSize);
        gbc.gridy = 1;
        gbc.weighty = 0;
        gbc.insets = new Insets(15, 10, 15, 10); // Increased vertical gap
        p.add(A, gbc);

        JButton B = createStyledButton("Div B", btnFont, btnColor, btnSize);
        gbc.gridy = 2;
        p.add(B, gbc);

        JButton C = createStyledButton("Div C", btnFont, btnColor, btnSize);
        gbc.gridy = 3;
        gbc.insets = new Insets(15, 10, 50, 10); // Increased vertical gap
        p.add(C, gbc);

        // Back button
        JButton bButton = createStyledButton("Back", btnFont, btnColor, btnSize);
        gbc.gridy = 4;
        gbc.weighty = 1.0; // Pushes content to the top and this component to the bottom
        gbc.anchor = GridBagConstraints.WEST; // Shifts to the left
        gbc.fill = GridBagConstraints.NONE; // Prevents the button from stretching
        gbc.insets = new Insets(0, 50, 20, 10); // Shifts to the left with a 50px margin
        p.add(bButton, gbc);

        // Action Listeners - Restored to original logic
        bButton.addActionListener(a -> {
            new Student1(username); // Uncomment if Student1 class is available
            dispose();
        });

        A.addActionListener(a -> {
            new Table03(username); // Uncomment if Table03 class is available
            dispose();
        });

        B.addActionListener(a -> {
            new Table04(username); // Uncomment if Table04 class is available
            dispose();
        });

        C.addActionListener(a -> {
            new Table05(username); // Uncomment if Table05 class is available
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

    public static void main(String[] args) {
        new Div5("");
    }
}