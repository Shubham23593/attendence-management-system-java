import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class Div3 extends JFrame {

    Div3(String username) {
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
        JButton bButton = createStyledButton("Back", btnFont, btnColor, btnSize); // Now same size as others
        gbc.gridy = 4;
        gbc.weighty = 1.0; // Pushes content to the top and this component to the bottom
        gbc.anchor = GridBagConstraints.WEST; // Shifts to the left
        gbc.fill = GridBagConstraints.NONE; // Prevents the button from stretching
        gbc.insets = new Insets(0, 50, 20, 10); // Shifts to the left with a 50px margin
        p.add(bButton, gbc);

        // Action Listeners
        bButton.addActionListener(e -> {
            new Student(username); // Uncomment if the Student class is available
            dispose();
        });

        A.addActionListener(e -> {
            handleDivisionSelection("Div A", username);
        });

        B.addActionListener(e -> {
            handleDivisionSelection("Div B", username);
        });

        C.addActionListener(e -> {
            handleDivisionSelection("Div C", username);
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

    private void handleDivisionSelection(String division, String username) {
        String username1 = JOptionPane.showInputDialog(this, "Enter your name:", "Division " + division, JOptionPane.PLAIN_MESSAGE);
        if (username1 != null && !username1.trim().isEmpty()) {
            // Replace the switch statement with your actual Table classes
            switch (division) {
                case "Div A":
                    new Table10(username1, username);
                    break;
                case "Div B":
                    new Table11(username1, username);
                    break;
                case "Div C":
                    new Table12(username1, username);
                    break;
            }

            // For demonstration, a message dialog is shown
            JOptionPane.showMessageDialog(this, "Hello, " + username1 + "! Proceeding to " + division + " screen.", "Success", JOptionPane.INFORMATION_MESSAGE);

            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Username cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
        }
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
        new Div3("omkar");
    }
}