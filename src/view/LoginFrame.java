
package view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import model.UserManager;
public class LoginFrame extends JFrame {
    private UserManager userManager = new UserManager();
    public LoginFrame() {
        

        setTitle("ShelfSync - Login");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Background panel
        BackgroundPanel background = new BackgroundPanel("/resources/library-background.jpg");
        background.setLayout(new BorderLayout());

        // Left side - Application branding
        JPanel branding = new JPanel();
        branding.setOpaque(false);
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Shelf~Sync");
        title.setFont(new Font("Serif", Font.BOLD, 48));
        title.setForeground(new Color(214, 173, 96));

        JLabel subtitle = new JLabel("~ Every book, borrower, and due date—always in sync. ~");
        subtitle.setFont(new Font("Serif", Font.ITALIC, 21));
        subtitle.setForeground(Color.WHITE);

        branding.add(title);
        branding.add(Box.createVerticalStrut(12));
        branding.add(subtitle);

        branding.setBorder(new EmptyBorder(120, 65, 0, 0));

        // Right side - Login panel
        JPanel loginPanel = new JPanel();
        loginPanel.setBackground(new Color(20, 32, 48));
        loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.Y_AXIS));

        loginPanel.setPreferredSize(new Dimension(390, 610));
        loginPanel.setBorder(new EmptyBorder(50, 32, 10, 42));

        // Heading
        JLabel welcome = new JLabel("Welcome Back");
        welcome.setFont(new Font("Serif", Font.BOLD, 29));
        welcome.setForeground(new Color(245, 235, 215));
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel("Sign in to your account");
        description.setFont(new Font("SansSerif", Font.PLAIN, 13));
        description.setForeground(Color.LIGHT_GRAY);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Username
        JLabel usernameLabel = createLabel("USERNAME");

        JTextField usernameField = new JTextField();
        styleField(usernameField);

        // Password
        JLabel passwordLabel = createLabel("PASSWORD");

        JPasswordField passwordField = new JPasswordField();
        styleField(passwordField);

        // Login button
        JButton loginButton = new JButton("LOGIN");

        loginButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        loginButton.setForeground(new Color(20, 28, 40));
        loginButton.setBackground(new Color(214, 173, 96));
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        loginButton.addActionListener(e -> {

        //This is to check the Credentials 
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter your username and password."
            );
        }

        else if (userManager.loginUser(username, password)) {

            JOptionPane.showMessageDialog(
                this,
                "Login successful! Welcome to ShelfSync."
            );
           
            new LibrarianDashboard();
            dispose();

        }

        else {
            JOptionPane.showMessageDialog(
                this,
                "Invalid username or password.",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
            );
         }

         });

        // Signup text
        JLabel signupText = new JLabel("Don't have an account? Sign up");

        signupText.setFont(new Font("SansSerif", Font.PLAIN, 12));
        signupText.setForeground(new Color(214, 173, 96));
        signupText.setAlignmentX(Component.LEFT_ALIGNMENT);
        signupText.setCursor(new Cursor(Cursor.HAND_CURSOR));

        signupText.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {

                new SignupFrame();
                dispose();

            }
        });

        // Add components to login panel
        loginPanel.add(welcome);
        loginPanel.add(Box.createVerticalStrut(6));
        loginPanel.add(description);

        loginPanel.add(Box.createVerticalStrut(35));

        loginPanel.add(usernameLabel);
        loginPanel.add(Box.createVerticalStrut(8));
        loginPanel.add(usernameField);

        loginPanel.add(Box.createVerticalStrut(20));

        loginPanel.add(passwordLabel);
        loginPanel.add(Box.createVerticalStrut(8));
        loginPanel.add(passwordField);

        loginPanel.add(Box.createVerticalStrut(30));

        loginPanel.add(loginButton);

        loginPanel.add(Box.createVerticalStrut(25));

        loginPanel.add(signupText);

        // Position login panel on the right
        JPanel cardContainer = new JPanel(new GridBagLayout());
        cardContainer.setOpaque(false);
        cardContainer.add(loginPanel);

        cardContainer.setBorder(new EmptyBorder(0, 0, 0, 75));

        // Combine both sides
        JPanel content = new JPanel(new BorderLayout());
        content.setOpaque(false);

        content.add(branding, BorderLayout.WEST);
        content.add(cardContainer, BorderLayout.EAST);

        background.add(content, BorderLayout.CENTER);

        add(background);

        setVisible(true);
    }

    // Create labels
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 11));
        label.setForeground(new Color(214, 173, 96));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // Style input fields
    private void styleField(JTextField field) {

        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setForeground(Color.WHITE);
        field.setBackground(new Color(30, 43, 61));
        field.setCaretColor(Color.WHITE);

        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginFrame();
        });
    }
}
