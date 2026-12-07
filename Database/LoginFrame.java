
package pharmacy;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final Color NAVY = new Color(20, 43, 75);
    private final Color BLUE = new Color(35, 115, 190);
    private final Color BG = new Color(243, 247, 252);

    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(45, 57, 75);
    private final Color MUTED = new Color(120, 135, 155);
    private final Color GREEN = new Color(25, 140, 100);

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox showPassword;

    public LoginFrame() {

        setTitle("Pharma Care - Login");
        setSize(900, 680);
        setMinimumSize(new Dimension(750, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());

        initializeUI();
    }

    private void initializeUI() {

        // MAIN BACKGROUND

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BG);

        // LOGIN CARD

        JPanel card = new JPanel(new BorderLayout(0, 15));

        card.setPreferredSize(new Dimension(450, 570));
        card.setBackground(WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(225, 232, 240), 1, true),
                new EmptyBorder(25, 35, 25, 35)
        ));

        // LOGO PANEL

        JPanel logoPanel = new JPanel();
        logoPanel.setLayout(new BoxLayout(
                logoPanel, BoxLayout.Y_AXIS
        ));

        logoPanel.setBackground(WHITE);

        PharmacyLogo logo = new PharmacyLogo();
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel brandName = new JLabel("PHARMA CARE");

        brandName.setFont(new Font(
                "Segoe UI", Font.BOLD, 25
        ));

        brandName.setForeground(NAVY);
        brandName.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "PHARMACY MANAGEMENT SYSTEM"
        );

        subtitle.setFont(new Font(
                "Segoe UI", Font.PLAIN, 11
        ));

        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        logoPanel.add(logo);
        logoPanel.add(Box.createVerticalStrut(5));
        logoPanel.add(brandName);
        logoPanel.add(Box.createVerticalStrut(3));
        logoPanel.add(subtitle);
        logoPanel.add(Box.createVerticalStrut(18));

        JSeparator separator = new JSeparator();

        separator.setForeground(
                new Color(230, 235, 242)
        );

        logoPanel.add(separator);

        // FORM PANEL

        JPanel formPanel = new JPanel();

        formPanel.setLayout(new BoxLayout(
                formPanel, BoxLayout.Y_AXIS
        ));

        formPanel.setBackground(WHITE);

        JLabel welcomeLabel = new JLabel("Welcome Back");

        welcomeLabel.setFont(new Font(
                "Segoe UI", Font.BOLD, 21
        ));

        welcomeLabel.setForeground(NAVY);
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel instructionLabel = new JLabel(
                "Sign in to access your pharmacy system"
        );

        instructionLabel.setFont(new Font(
                "Segoe UI", Font.PLAIN, 12
        ));

        instructionLabel.setForeground(MUTED);
        instructionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        formPanel.add(welcomeLabel);
        formPanel.add(Box.createVerticalStrut(5));
        formPanel.add(instructionLabel);
        formPanel.add(Box.createVerticalStrut(20));

        // USERNAME

        JLabel userLabel = new JLabel("Username");

        styleLabel(userLabel);

        usernameField = new JTextField();

        styleInput(usernameField);

        formPanel.add(userLabel);
        formPanel.add(Box.createVerticalStrut(7));
        formPanel.add(usernameField);
        formPanel.add(Box.createVerticalStrut(15));

        // PASSWORD

        JLabel passLabel = new JLabel("Password");

        styleLabel(passLabel);

        passwordField = new JPasswordField();

        styleInput(passwordField);

        formPanel.add(passLabel);
        formPanel.add(Box.createVerticalStrut(7));
        formPanel.add(passwordField);
        formPanel.add(Box.createVerticalStrut(8));

        // SHOW PASSWORD

        showPassword = new JCheckBox("Show Password");

        showPassword.setFont(new Font(
                "Segoe UI", Font.PLAIN, 11
        ));

        showPassword.setForeground(MUTED);
        showPassword.setBackground(WHITE);
        showPassword.setFocusPainted(false);
        showPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        char defaultEcho = passwordField.getEchoChar();

        showPassword.addActionListener(e -> {

            if (showPassword.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar(defaultEcho);
            }
        });

        formPanel.add(showPassword);
        formPanel.add(Box.createVerticalStrut(20));

        // BUTTON PANEL

        JPanel buttonPanel = new JPanel(
                new GridLayout(1, 2, 12, 0)
        );

        buttonPanel.setBackground(WHITE);

        buttonPanel.setPreferredSize(
                new Dimension(340, 48)
        );

        buttonPanel.setMinimumSize(
                new Dimension(280, 48)
        );

        buttonPanel.setMaximumSize(
                new Dimension(340, 48)
        );

        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // LOGIN BUTTON

        JButton loginButton = createButton(
                "Login", BLUE
        );

        // EXIT BUTTON

        JButton exitButton = createButton(
                "Exit", new Color(115, 125, 140)
        );

        buttonPanel.add(loginButton);
        buttonPanel.add(exitButton);

        formPanel.add(buttonPanel);

        // FOOTER

        JLabel footerLabel = new JLabel(
                "Secure Pharmacy Management System"
        );

        footerLabel.setFont(new Font(
                "Segoe UI", Font.PLAIN, 10
        ));

        footerLabel.setForeground(MUTED);
        footerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        formPanel.add(Box.createVerticalStrut(18));
        formPanel.add(footerLabel);

        // ADD PANELS TO CARD

        card.add(logoPanel, BorderLayout.NORTH);
        card.add(formPanel, BorderLayout.CENTER);

        mainPanel.add(card);

        add(mainPanel, BorderLayout.CENTER);

        // LOGIN ACTION

        loginButton.addActionListener(e -> login());

        // ENTER KEY ON PASSWORD FIELD

        passwordField.addActionListener(e -> login());

        // ENTER KEY ON USERNAME FIELD

        usernameField.addActionListener(e ->
                passwordField.requestFocusInWindow()
        );

        // ENTER KEY DEFAULT BUTTON

        getRootPane().setDefaultButton(loginButton);

        // EXIT ACTION

        exitButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit?",
                    "Exit Pharmacy System",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        usernameField.requestFocusInWindow();
    }

    // LABEL DESIGN

    private void styleLabel(JLabel label) {

        label.setFont(new Font(
                "Segoe UI", Font.BOLD, 12
        ));

        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // INPUT DESIGN

    private void styleInput(JTextField field) {

        field.setFont(new Font(
                "Segoe UI", Font.PLAIN, 13
        ));

        field.setForeground(TEXT);
        field.setBackground(WHITE);

        field.setPreferredSize(
                new Dimension(340, 42)
        );

        field.setMinimumSize(
                new Dimension(250, 42)
        );

        field.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 42)
        );

        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(
                        new Color(215, 225, 235), 1, true
                ),
                new EmptyBorder(8, 12, 8, 12)
        ));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // BUTTON DESIGN

    private JButton createButton(
            String text, Color background
    ) {

        JButton button = new JButton();

        button.setText(text);

        button.setFont(new Font(
                "Segoe UI", Font.BOLD, 13
        ));

        button.setForeground(Color.WHITE);
        button.setBackground(background);

        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        button.setVerticalAlignment(
                SwingConstants.CENTER
        );

        button.setPreferredSize(
                new Dimension(150, 48)
        );

        button.setMinimumSize(
                new Dimension(120, 45)
        );

        button.setCursor(Cursor.getPredefinedCursor(
                Cursor.HAND_CURSOR
        ));

        return button;
    }

    // LOGIN FUNCTION

    private void login() {

        String user = usernameField.getText().trim();

        String pass = new String(
                passwordField.getPassword()
        );

        if (user.isEmpty() || pass.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password!",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String role = LoginService.authenticate(user, pass);

        if (role != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login Successful!\nRole: " + role,
                    "Welcome",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

            new DashboardFrame(user, role);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            passwordField.setText("");
            passwordField.requestFocusInWindow();
        }
    }

    // PHARMACY LOGO

    private class PharmacyLogo extends JPanel {

        public PharmacyLogo() {

            setPreferredSize(new Dimension(75, 65));
            setMinimumSize(new Dimension(75, 65));
            setMaximumSize(new Dimension(75, 65));

            setBackground(WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            // MEDICAL CROSS

            g2.setColor(GREEN);

            g2.fillRoundRect(
                    46, 3, 20, 8, 5, 5
            );

            g2.fillRoundRect(
                    52, -3, 8, 20, 5, 5
            );

            // CAPSULE

            Graphics2D capsule =
                    (Graphics2D) g2.create();

            capsule.rotate(
                    Math.toRadians(-35), 33, 38
            );

            capsule.setColor(BLUE);

            capsule.fillRoundRect(
                    13, 25, 42, 19, 20, 20
            );

            capsule.setColor(WHITE);

            capsule.drawLine(
                    34, 25, 34, 44
            );

            capsule.setColor(
                    new Color(100, 170, 220)
            );

            capsule.fillRoundRect(
                    13, 25, 21, 19, 20, 20
            );

            capsule.dispose();

            g2.dispose();
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            LoginFrame frame = new LoginFrame();

            frame.setVisible(true);
        });
    }
}
