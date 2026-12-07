
package pharmacy;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.sql.*;

public class SettingsFrame extends JFrame {

    private JTextField settingIdField;
    private JTextField lowStockField;
    private JTextField updatedAtField;

    private final Color NAVY = new Color(25, 45, 75);
    private final Color BLUE = new Color(45, 105, 170);
    private final Color GREEN = new Color(35, 145, 105);
    private final Color BG = new Color(244, 247, 251);
    private final Color TEXT = new Color(45, 55, 70);

    public SettingsFrame() {

        setTitle("Pharmacy Management System - Settings");
        setSize(700, 500);
        setMinimumSize(new Dimension(620, 450));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initializeUI();
        loadSettings();

        setVisible(true);
    }

    private void initializeUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BG);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(18, 22, 18, 22)
        );

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(
                BorderFactory.createEmptyBorder(17, 20, 17, 20)
        );

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(
                new BoxLayout(titlePanel, BoxLayout.Y_AXIS)
        );

        JLabel title = new JLabel("SYSTEM SETTINGS");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Configure pharmacy system settings and stock alerts"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(new Color(215, 225, 240));

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        JLabel icon = new JLabel("  ⚙  ");
        icon.setFont(new Font("Arial", Font.BOLD, 32));
        icon.setForeground(new Color(170, 210, 240));
        header.add(icon, BorderLayout.EAST);

        mainPanel.add(header, BorderLayout.NORTH);

        // Settings form
        JPanel contentPanel = new JPanel(new BorderLayout(10, 12));
        contentPanel.setOpaque(false);

        JLabel sectionTitle = new JLabel("  GENERAL CONFIGURATION");
        sectionTitle.setFont(new Font("Arial", Font.BOLD, 14));
        sectionTitle.setForeground(NAVY);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(220, 226, 235), 1, true
                        ),
                        BorderFactory.createEmptyBorder(20, 22, 20, 22)
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 8, 9, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        settingIdField = new JTextField();
        lowStockField = new JTextField();
        updatedAtField = new JTextField();

        settingIdField.setEditable(false);
        updatedAtField.setEditable(false);

        styleField(settingIdField);
        styleField(lowStockField);
        styleField(updatedAtField);

        addFormRow(formPanel, gbc, 0, "Setting ID", settingIdField);
        addFormRow(formPanel, gbc, 1, "Low Stock Limit", lowStockField);
        addFormRow(formPanel, gbc, 2, "Last Updated", updatedAtField);

        // Information note
        JPanel infoPanel = new JPanel(new BorderLayout(10, 0));
        infoPanel.setBackground(new Color(232, 241, 251));
        infoPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(195, 215, 238), 1, true),
                        BorderFactory.createEmptyBorder(12, 14, 12, 14)
                )
        );

        JLabel infoIcon = new JLabel("ℹ");
        infoIcon.setFont(new Font("Arial", Font.BOLD, 20));
        infoIcon.setForeground(BLUE);

        JLabel infoText = new JLabel(
                "<html>Low Stock Limit determines when a medicine "
                + "is considered low in stock.<br>"
                + "For example, a limit of 10 means stock below "
                + "10 units is treated as low stock.</html>"
        );

        infoText.setFont(new Font("Arial", Font.PLAIN, 12));
        infoText.setForeground(TEXT);

        infoPanel.add(infoIcon, BorderLayout.WEST);
        infoPanel.add(infoText, BorderLayout.CENTER);

        JPanel formContainer = new JPanel(new BorderLayout(0, 10));
        formContainer.setOpaque(false);
        formContainer.add(sectionTitle, BorderLayout.NORTH);
        formContainer.add(formPanel, BorderLayout.CENTER);
        formContainer.add(infoPanel, BorderLayout.SOUTH);

        contentPanel.add(formContainer, BorderLayout.CENTER);

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Footer buttons
        JPanel footer = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 9, 5)
        );
        footer.setOpaque(false);

        JButton saveButton = createButton("Save Changes", GREEN);
        JButton refreshButton = createButton("Refresh", BLUE);
        JButton closeButton = createButton(
                "Close", new Color(80, 90, 105)
        );

        footer.add(saveButton);
        footer.add(refreshButton);
        footer.add(closeButton);

        mainPanel.add(footer, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        // Events
        saveButton.addActionListener(e -> saveSettings());
        refreshButton.addActionListener(e -> loadSettings());
        closeButton.addActionListener(e -> dispose());
    }

    private void addFormRow(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label,
            JTextField field) {

        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.weightx = 0.35;

        JLabel lbl = new JLabel(label + ":");
        lbl.setFont(new Font("Arial", Font.BOLD, 13));
        lbl.setForeground(TEXT);

        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.65;

        panel.add(field, gbc);
    }

    private void styleField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(300, 36));

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(205, 215, 228), 1, true
                        ),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)
                )
        );

        field.setBackground(
                field.isEditable()
                        ? Color.WHITE
                        : new Color(242, 245, 249)
        );

        field.setForeground(TEXT);
    }

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(
                BorderFactory.createEmptyBorder(10, 16, 10, 16)
        );

        return button;
    }

    // Load settings from database
    private void loadSettings() {

        String sql = """
            SELECT SETTING_ID, LOW_STOCK_LIMIT, UPDATED_AT
            FROM SYSTEM_SETTING
            ORDER BY SETTING_ID
            FETCH FIRST 1 ROWS ONLY
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                showError("Database connection is not available.");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    settingIdField.setText(
                            String.valueOf(rs.getInt("SETTING_ID"))
                    );

                    lowStockField.setText(
                            String.valueOf(rs.getInt("LOW_STOCK_LIMIT"))
                    );

                    Timestamp timestamp = rs.getTimestamp("UPDATED_AT");

                    updatedAtField.setText(
                            timestamp == null
                                    ? ""
                                    : timestamp.toString()
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "No settings record found!",
                            "Settings",
                            JOptionPane.WARNING_MESSAGE
                    );

                    settingIdField.setText("");
                    lowStockField.setText("");
                    updatedAtField.setText("");
                }
            }

        } catch (SQLException e) {
            showError("Error loading settings:\n" + e.getMessage());
            e.printStackTrace();
        }
    }

    // Save settings
    private void saveSettings() {

        if (settingIdField.getText().trim().isEmpty()) {
            showError("Setting ID is missing!");
            return;
        }

        int limit;

        try {
            limit = Integer.parseInt(
                    lowStockField.getText().trim()
            );

            if (limit < 0) {
                showError("Low Stock Limit cannot be negative!");
                return;
            }

        } catch (NumberFormatException e) {
            showError("Please enter a valid whole number!");
            return;
        }

        int settingId;

        try {
            settingId = Integer.parseInt(
                    settingIdField.getText().trim()
            );
        } catch (NumberFormatException e) {
            showError("Invalid Setting ID!");
            return;
        }

        String sql = """
            UPDATE SYSTEM_SETTING
            SET LOW_STOCK_LIMIT = ?,
                UPDATED_AT = SYSDATE
            WHERE SETTING_ID = ?
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                showError("Database connection is not available.");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, limit);
                ps.setInt(2, settingId);

                int result = ps.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Settings updated successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    loadSettings();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Settings record not found!",
                            "Settings",
                            JOptionPane.WARNING_MESSAGE
                    );
                }
            }

        } catch (SQLException e) {
            showError("Error saving settings:\n" + e.getMessage());
            e.printStackTrace();
        }
    }

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "System Settings",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
