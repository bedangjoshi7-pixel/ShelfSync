package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import controller.SignupController;

public class SignupFrame extends JFrame {

    private JTextField nameField;
    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private SignupController signupController = new SignupController();

    public SignupFrame() {

        setTitle("ShelfSync - Sign Up");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main background
        BackgroundPanel background = new BackgroundPanel("/resources/signup-background.jpg");
        background.setLayout(new GridLayout(1, 2));

        // LEFT SIDE
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setOpaque(false);
        leftPanel.setBorder(new EmptyBorder(180, 65, 100, 50));

        JLabel title = new JLabel("Shelf~Sync");
        title.setFont(new Font("Serif", Font.BOLD, 52));
        title.setForeground(new Color(230, 190, 110));

        JLabel welcome = new JLabel("~ Your Library, In Sync. ~");
        welcome.setFont(new Font("Serif", Font.BOLD, 27));
        welcome.setForeground(Color.WHITE);

        JLabel description = new JLabel(
            "<html><div style='width:350px;'>"
            + "ShelfSync  is  a  library  management  system  designed "
            + "to  make  managing  books , tracking  their  availability,  "
            + "and  finding  their  shelf  locations  easier  and  more  organized. "
            + "</div></html>"
        );

        description.setFont(new Font("Arial", Font.PLAIN, 16));
        description.setForeground(Color.WHITE);

        leftPanel.add(title);
        leftPanel.add(Box.createVerticalStrut(25));
        leftPanel.add(welcome);
        leftPanel.add(Box.createVerticalStrut(18));
        leftPanel.add(description);

        // RIGHT SIDE
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setOpaque(false);
        rightPanel.setBorder(new EmptyBorder(90, 65, 50, 65));

        JLabel signupTitle = new JLabel("Create Account");
        signupTitle.setFont(new Font("Arial", Font.BOLD, 32));
        signupTitle.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Join ShelfSync today.");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(Color.LIGHT_GRAY);

        // Name
        JLabel nameLabel = createLabel("Full Name");
        nameField = createField();

        // Username
        JLabel usernameLabel = createLabel("Username");
        usernameField = createField();

        // Email
        JLabel emailLabel = createLabel("Email Address");
        emailField = createField();

        // Password
        JLabel passwordLabel = createLabel("Password");
        passwordField = new JPasswordField();
        styleField(passwordField);

        // Confirm Password
        JLabel confirmLabel = createLabel("Confirm Password");
        confirmPasswordField = new JPasswordField();
        styleField(confirmPasswordField);

        // Signup button
        JButton signupButton = new JButton("Create Account");
        signupButton.setFont(new Font("Arial", Font.BOLD, 15));
        signupButton.setForeground(Color.BLACK);
        signupButton.setBackground(new Color(230, 190, 110));
        signupButton.setFocusPainted(false);
        signupButton.setBorderPainted(false);
        signupButton.setMaximumSize(new Dimension(400, 45));
        signupButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        signupButton.addActionListener(e -> {

        String name = nameField.getText();
        String username = usernameField.getText();
        String email = emailField.getText();

        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        String result = signupController.signup(
            name, username, email, password, confirmPassword
        );

        if (result.equals("SUCCESS")) {

            JOptionPane.showMessageDialog(
                this,
                "Account created successfully!"
            );

            new LoginFrame();
            dispose();

        } else {

            JOptionPane.showMessageDialog(
                this,
                result,
                "Sign Up Failed",
                JOptionPane.WARNING_MESSAGE
            );
        }
    });

        // Login link
        JLabel loginText = new JLabel("Already have an account? Login");
        loginText.setFont(new Font("Arial", Font.PLAIN, 14));
        loginText.setForeground(Color.WHITE);
        loginText.setAlignmentX(Component.LEFT_ALIGNMENT);

            loginText.setCursor(new Cursor(Cursor.HAND_CURSOR));

             loginText.addMouseListener(new java.awt.event.MouseAdapter() {

             @Override
             public void mouseClicked(java.awt.event.MouseEvent e) {

            new LoginFrame();
            dispose();

        }
                });

        // Add components
        rightPanel.add(signupTitle);
        rightPanel.add(Box.createVerticalStrut(8));
        rightPanel.add(subtitle);
        rightPanel.add(Box.createVerticalStrut(25));

        rightPanel.add(nameLabel);
        rightPanel.add(Box.createVerticalStrut(5));
        rightPanel.add(nameField);
        rightPanel.add(Box.createVerticalStrut(13));

        rightPanel.add(usernameLabel);
        rightPanel.add(Box.createVerticalStrut(5));
        rightPanel.add(usernameField);
        rightPanel.add(Box.createVerticalStrut(13));

        rightPanel.add(emailLabel);
        rightPanel.add(Box.createVerticalStrut(5));
        rightPanel.add(emailField);
        rightPanel.add(Box.createVerticalStrut(13));

        rightPanel.add(passwordLabel);
        rightPanel.add(Box.createVerticalStrut(5));
        rightPanel.add(passwordField);
        rightPanel.add(Box.createVerticalStrut(13));

        rightPanel.add(confirmLabel);
        rightPanel.add(Box.createVerticalStrut(5));
        rightPanel.add(confirmPasswordField);
        rightPanel.add(Box.createVerticalStrut(22));

        rightPanel.add(signupButton);
        rightPanel.add(Box.createVerticalStrut(18));
        rightPanel.add(loginText);

        background.add(leftPanel);
        background.add(rightPanel);

        add(background);

        setVisible(true);
    }

    // Creates labels
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(Color.WHITE);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    // Creates text fields
    private JTextField createField() {
        JTextField field = new JTextField();
        styleField(field);
        return field;
    }

    // Common text field styling
    private void styleField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setForeground(Color.WHITE);
        field.setBackground(new Color(20, 30, 45));
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 150, 100)),
            new EmptyBorder(8, 10, 8, 10)
        ));
        field.setMaximumSize(new Dimension(400, 40));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(()-> { 
            SignupFrame sf = new SignupFrame();
            sf.setVisible(true);
        });
        
    }
}
