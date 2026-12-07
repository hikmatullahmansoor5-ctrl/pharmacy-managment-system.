
package pharmacy;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

public class UserManagementFrame extends JFrame {

    private JComboBox<EmployeeItem> employeeBox;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;
    private JComboBox<String> statusBox;

    private JTable userTable;
    private DefaultTableModel tableModel;
    private JLabel countLabel;

    private final Color NAVY = new Color(25, 45, 75);
    private final Color BLUE = new Color(45, 105, 170);
    private final Color GREEN = new Color(35, 145, 105);
    private final Color RED = new Color(190, 65, 65);
    private final Color BG = new Color(244, 247, 251);
    private final Color TEXT = new Color(45, 55, 70);

    private String currentRole;

    // Default constructor
    public UserManagementFrame() {
        this(null);
    }

    // Role-based constructor
    public UserManagementFrame(String role) {

        this.currentRole = role;

        // Only ADMIN can access this module
        if (!"ADMIN".equalsIgnoreCase(role)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Access Denied! Only ADMIN can access User Management.",
                    "Permission Denied",
                    JOptionPane.WARNING_MESSAGE
            );

            dispose();
            return;
        }

        setTitle("Pharmacy Management System - User Management");
        setSize(1050, 680);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initializeUI();

        loadEmployees();
        loadUsers();

        setVisible(true);
    }

    private void initializeUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBackground(BG);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 18, 15, 18)
        );

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        JLabel title = new JLabel("USER MANAGEMENT");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Manage pharmacy system accounts and access permissions"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(new Color(215, 225, 240));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        JLabel icon = new JLabel("  ♙  ");
        icon.setFont(new Font("Arial", Font.BOLD, 35));
        icon.setForeground(new Color(170, 210, 240));
        header.add(icon, BorderLayout.EAST);

        mainPanel.add(header, BorderLayout.NORTH);

        // Center area
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setOpaque(false);

        // User form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(220, 226, 235), 1, true),
                        BorderFactory.createEmptyBorder(10, 14, 10, 14)
                )
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 7, 5, 7);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        employeeBox = new JComboBox<>();
        usernameField = new JTextField();
        passwordField = new JPasswordField();

        roleBox = new JComboBox<>(
                new String[]{"ADMIN", "PHARMACIST", "CASHIER"}
        );

        statusBox = new JComboBox<>(
                new String[]{"Active", "Inactive"}
        );

        styleField(employeeBox);
        styleField(usernameField);
        styleField(passwordField);
        styleField(roleBox);
        styleField(statusBox);

        addFormField(formPanel, gbc, 0, 0, "Employee", employeeBox);
        addFormField(formPanel, gbc, 0, 2, "Username", usernameField);
        addFormField(formPanel, gbc, 1, 0, "Password", passwordField);
        addFormField(formPanel, gbc, 1, 2, "User Role", roleBox);
        addFormField(formPanel, gbc, 2, 0, "Account Status", statusBox);

        JLabel formTitle = new JLabel("  ACCOUNT INFORMATION");
        formTitle.setFont(new Font("Arial", Font.BOLD, 14));
        formTitle.setForeground(NAVY);

        JPanel formContainer = new JPanel(new BorderLayout(0, 5));
        formContainer.setOpaque(false);
        formContainer.add(formTitle, BorderLayout.NORTH);
        formContainer.add(formPanel, BorderLayout.CENTER);

        centerPanel.add(formContainer, BorderLayout.NORTH);

        // Table
        String[] columns = {
            "Account ID",
            "Employee ID",
            "Employee Name",
            "Username",
            "Role",
            "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        userTable = new JTable(tableModel);
        styleTable();

        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 226, 235)
                )
        );
        scrollPane.getViewport().setBackground(Color.WHITE);

        JPanel tablePanel = new JPanel(new BorderLayout(0, 7));
        tablePanel.setOpaque(false);

        JLabel tableTitle = new JLabel("  REGISTERED USER ACCOUNTS");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 14));
        tableTitle.setForeground(NAVY);

        tablePanel.add(tableTitle, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        centerPanel.add(tablePanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Footer buttons
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);

        countLabel = new JLabel("Total Accounts: 0");
        countLabel.setFont(new Font("Arial", Font.BOLD, 12));
        countLabel.setForeground(TEXT);

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 7, 5)
        );
        buttonPanel.setOpaque(false);

        JButton addButton = createButton("Add User", GREEN);
        JButton updateButton = createButton("Update", BLUE);
        JButton deleteButton = createButton("Delete", RED);
        JButton refreshButton = createButton("Refresh", NAVY);
        JButton clearButton = createButton("Clear", new Color(105, 115, 130));
        JButton closeButton = createButton("Close", new Color(80, 90, 105));

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(closeButton);

        footer.add(countLabel, BorderLayout.WEST);
        footer.add(buttonPanel, BorderLayout.EAST);

        mainPanel.add(footer, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        // Events
        addButton.addActionListener(e -> addUser());
        updateButton.addActionListener(e -> updateUser());
        deleteButton.addActionListener(e -> deleteUser());
        refreshButton.addActionListener(e -> refreshData());
        clearButton.addActionListener(e -> clearFields());
        closeButton.addActionListener(e -> dispose());

        userTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()
                    && userTable.getSelectedRow() != -1) {
                selectUser();
            }
        });
    }

    private void addFormField(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            int column,
            String label,
            JComponent field) {

        gbc.gridx = column;
        gbc.gridy = row;
        gbc.weightx = 0.3;

        JLabel lbl = new JLabel(label + ":");
        lbl.setFont(new Font("Arial", Font.BOLD, 12));
        lbl.setForeground(TEXT);
        panel.add(lbl, gbc);

        gbc.gridx = column + 1;
        gbc.weightx = 1;
        panel.add(field, gbc);
    }

    private void styleField(JComponent field) {

        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(190, 32));

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(205, 215, 228), 1, true),
                        BorderFactory.createEmptyBorder(4, 8, 4, 8)
                )
        );

        field.setBackground(Color.WHITE);
    }

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(
                BorderFactory.createEmptyBorder(9, 13, 9, 13)
        );

        return button;
    }

    private void styleTable() {

        userTable.setFont(new Font("Arial", Font.PLAIN, 13));
        userTable.setRowHeight(30);
        userTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );
        userTable.setShowGrid(true);
        userTable.setGridColor(new Color(232, 236, 242));
        userTable.setSelectionBackground(new Color(215, 232, 250));
        userTable.setSelectionForeground(TEXT);
        userTable.setFillsViewportHeight(true);

        userTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );
        userTable.getTableHeader().setBackground(NAVY);
        userTable.getTableHeader().setForeground(Color.WHITE);
        userTable.getTableHeader().setPreferredSize(
                new Dimension(0, 36)
        );

        userTable.setAutoCreateRowSorter(true);

        userTable.getColumnModel().getColumn(0).setPreferredWidth(80);
        userTable.getColumnModel().getColumn(1).setPreferredWidth(90);
        userTable.getColumnModel().getColumn(2).setPreferredWidth(190);
        userTable.getColumnModel().getColumn(3).setPreferredWidth(150);
        userTable.getColumnModel().getColumn(4).setPreferredWidth(120);
        userTable.getColumnModel().getColumn(5).setPreferredWidth(100);
    }

    // Employee model
    private static class EmployeeItem {

        int id;
        String name;
        String jobTitle;

        EmployeeItem(int id, String name, String jobTitle) {
            this.id = id;
            this.name = name;
            this.jobTitle = jobTitle;
        }

        @Override
        public String toString() {
            return id + " - " + name + " (" + jobTitle + ")";
        }
    }

    // Load employees
    private void loadEmployees() {

        employeeBox.removeAllItems();

        String sql = """
            SELECT EMPLOYEE_ID, EMPLOYEE_NAME, JOB_TITLE
            FROM EMPLOYEE
            ORDER BY EMPLOYEE_ID
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    employeeBox.addItem(
                            new EmployeeItem(
                                    rs.getInt("EMPLOYEE_ID"),
                                    rs.getString("EMPLOYEE_NAME"),
                                    rs.getString("JOB_TITLE")
                            )
                    );
                }
            }

        } catch (Exception e) {
            showError("Could not load employees:\n" + e.getMessage());
        }
    }

    // Load user accounts
    private void loadUsers() {

        tableModel.setRowCount(0);

        String sql = """
            SELECT
                U.ACCOUNT_ID,
                E.EMPLOYEE_ID,
                E.EMPLOYEE_NAME,
                U.USERNAME,
                U.USER_ROLE,
                U.IS_ACTIVE
            FROM USER_ACCOUNT U
            JOIN EMPLOYEE E
                ON U.EMPLOYEE_ID = E.EMPLOYEE_ID
            ORDER BY U.ACCOUNT_ID
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String status = rs.getString("IS_ACTIVE");

                    tableModel.addRow(new Object[]{
                        rs.getInt("ACCOUNT_ID"),
                        rs.getInt("EMPLOYEE_ID"),
                        rs.getString("EMPLOYEE_NAME"),
                        rs.getString("USERNAME"),
                        rs.getString("USER_ROLE"),
                        "Y".equals(status) ? "Active" : "Inactive"
                    });
                }
            }

            countLabel.setText(
                    "Total Accounts: " + tableModel.getRowCount()
            );

        } catch (Exception e) {
            showError("Could not load users:\n" + e.getMessage());
        }
    }

    // Add user
    private void addUser() {

        EmployeeItem employee =
                (EmployeeItem) employeeBox.getSelectedItem();

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        String role = (String) roleBox.getSelectedItem();

        if (employee == null) {
            showError("Select an employee first.");
            return;
        }

        if (username.isEmpty() || password.isEmpty()) {
            showError("Username and password are required.");
            return;
        }

        if (password.length() < 8) {
            showError("Password must contain at least 8 characters.");
            return;
        }

        String sql = """
            INSERT INTO USER_ACCOUNT
            (EMPLOYEE_ID, USERNAME, PASSWORD_HASH, USER_ROLE, IS_ACTIVE)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, employee.id);
                ps.setString(2, username);
                ps.setString(3, PasswordUtil.hashPassword(password));
                ps.setString(4, role);
                ps.setString(5,
                        "Active".equals(statusBox.getSelectedItem())
                                ? "Y" : "N");

                ps.executeUpdate();

                JOptionPane.showMessageDialog(
                        this,
                        "User account created successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                clearFields();
                loadUsers();
            }

        } catch (SQLException e) {
            showError("Could not create account:\n" + e.getMessage());
        }
    }

    // Select user
    private void selectUser() {

        int viewRow = userTable.getSelectedRow();

        if (viewRow == -1) return;

        int row = userTable.convertRowIndexToModel(viewRow);

        int employeeId = Integer.parseInt(
                tableModel.getValueAt(row, 1).toString()
        );

        for (int i = 0; i < employeeBox.getItemCount(); i++) {

            EmployeeItem item = employeeBox.getItemAt(i);

            if (item.id == employeeId) {
                employeeBox.setSelectedIndex(i);
                break;
            }
        }

        usernameField.setText(
                tableModel.getValueAt(row, 3).toString()
        );

        roleBox.setSelectedItem(
                tableModel.getValueAt(row, 4).toString()
        );

        statusBox.setSelectedItem(
                tableModel.getValueAt(row, 5).toString()
        );

        passwordField.setText("");
    }

    // Update user
    private void updateUser() {

        int viewRow = userTable.getSelectedRow();

        if (viewRow == -1) {
            showError("Select a user from the table first.");
            return;
        }

        int row = userTable.convertRowIndexToModel(viewRow);

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty()) {
            showError("Username cannot be empty.");
            return;
        }

        if (!password.isEmpty() && password.length() < 8) {
            showError("New password must contain at least 8 characters.");
            return;
        }

        int accountId = Integer.parseInt(
                tableModel.getValueAt(row, 0).toString()
        );

        String status =
                "Active".equals(statusBox.getSelectedItem()) ? "Y" : "N";

        String sql;

        if (password.isEmpty()) {

            sql = """
                UPDATE USER_ACCOUNT
                SET USERNAME = ?,
                    USER_ROLE = ?,
                    IS_ACTIVE = ?
                WHERE ACCOUNT_ID = ?
            """;

        } else {

            sql = """
                UPDATE USER_ACCOUNT
                SET USERNAME = ?,
                    PASSWORD_HASH = ?,
                    USER_ROLE = ?,
                    IS_ACTIVE = ?
                WHERE ACCOUNT_ID = ?
            """;
        }

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                if (password.isEmpty()) {

                    ps.setString(1, username);
                    ps.setString(2, (String) roleBox.getSelectedItem());
                    ps.setString(3, status);
                    ps.setInt(4, accountId);

                } else {

                    ps.setString(1, username);
                    ps.setString(2,
                            PasswordUtil.hashPassword(password));
                    ps.setString(3, (String) roleBox.getSelectedItem());
                    ps.setString(4, status);
                    ps.setInt(5, accountId);
                }

                int result = ps.executeUpdate();

                if (result > 0) {
                    JOptionPane.showMessageDialog(
                            this,
                            "User account updated successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }

                clearFields();
                loadUsers();
            }

        } catch (SQLException e) {
            showError("Could not update user:\n" + e.getMessage());
        }
    }

    // Delete user
    private void deleteUser() {

        int viewRow = userTable.getSelectedRow();

        if (viewRow == -1) {
            showError("Select a user first.");
            return;
        }

        int row = userTable.convertRowIndexToModel(viewRow);

        int accountId = Integer.parseInt(
                tableModel.getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this user account?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        String sql =
                "DELETE FROM USER_ACCOUNT WHERE ACCOUNT_ID = ?";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, accountId);

                int result = ps.executeUpdate();

                if (result > 0) {
                    JOptionPane.showMessageDialog(
                            this,
                            "User account deleted successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }

                clearFields();
                loadUsers();
            }

        } catch (SQLException e) {
            showError("Could not delete user:\n" + e.getMessage());
        }
    }

    // Refresh
    private void refreshData() {
        loadEmployees();
        loadUsers();
        clearFields();
    }

    // Clear form
    private void clearFields() {

        userTable.clearSelection();
        usernameField.setText("");
        passwordField.setText("");

        if (employeeBox.getItemCount() > 0) {
            employeeBox.setSelectedIndex(0);
        }

        roleBox.setSelectedItem("CASHIER");
        statusBox.setSelectedItem("Active");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "User Management",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
