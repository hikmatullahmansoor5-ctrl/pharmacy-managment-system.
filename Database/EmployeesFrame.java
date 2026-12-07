
package pharmacy;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.sql.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;

public class EmployeesFrame extends JFrame {

    private JTextField idField, nameField, phoneField;
    private JTextField emailField, addressField, jobField;
    private JTextField salaryField, searchField;

    private JComboBox<String> genderBox;
    private JTable table;
    private DefaultTableModel model;
    private JLabel statusLabel;

    private final Color NAVY = new Color(24, 39, 75);
    private final Color BLUE = new Color(39, 110, 190);
    private final Color GREEN = new Color(35, 145, 105);
    private final Color RED = new Color(190, 65, 65);
    private final Color BG = new Color(244, 247, 251);
    private final Color TEXT = new Color(45, 55, 72);

    public EmployeesFrame() {

        setTitle("Pharmacy Management System - Employees");
        setSize(1150, 740);
        setMinimumSize(new Dimension(950, 620));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(BG);
        main.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        setContentPane(main);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG);

        JLabel heading = new JLabel("EMPLOYEE MANAGEMENT");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
                "Manage pharmacy employees and staff information");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(Color.GRAY);

        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 3));
        titlePanel.setBackground(BG);
        titlePanel.add(heading);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.CENTER);
        main.add(header, BorderLayout.NORTH);

        // FORM
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 226, 235), 1, true),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        idField = new JTextField();
        idField.setEditable(false);

        nameField = new JTextField();
        genderBox = new JComboBox<>(
                new String[]{"Select Gender", "Male", "Female"});

        phoneField = new JTextField();
        emailField = new JTextField();
        addressField = new JTextField();
        jobField = new JTextField();
        salaryField = new JTextField();

        styleField(idField);
        styleField(nameField);
        styleField(phoneField);
        styleField(emailField);
        styleField(addressField);
        styleField(jobField);
        styleField(salaryField);

        genderBox.setFont(new Font("Arial", Font.PLAIN, 12));
        genderBox.setPreferredSize(new Dimension(180, 30));

        JLabel formTitle = new JLabel("Employee Information");
        formTitle.setFont(new Font("Arial", Font.BOLD, 15));
        formTitle.setForeground(NAVY);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 7, 5, 7);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 4;
        g.weightx = 1;
        form.add(formTitle, g);

        addFormField(form, g, 0, 1, "Employee ID:", idField);
        addFormField(form, g, 2, 1, "Employee Name:", nameField);

        addFormField(form, g, 0, 2, "Gender:", genderBox);
        addFormField(form, g, 2, 2, "Phone:", phoneField);

        addFormField(form, g, 0, 3, "Email:", emailField);
        addFormField(form, g, 2, 3, "Address:", addressField);

        addFormField(form, g, 0, 4, "Job Title:", jobField);
        addFormField(form, g, 2, 4, "Salary (AFN):", salaryField);

        // TABLE MODEL
        model = new DefaultTableModel(
                new String[]{
                    "EMPLOYEE ID",
                    "EMPLOYEE NAME",
                    "GENDER",
                    "PHONE",
                    "EMAIL",
                    "ADDRESS",
                    "JOB TITLE",
                    "SALARY (AFN)",
                    "HIRE DATE"
                }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setGridColor(new Color(230, 234, 240));
        table.setShowVerticalLines(false);
        table.setSelectionBackground(new Color(215, 232, 250));
        table.setSelectionForeground(TEXT);
        table.setAutoCreateRowSorter(true);

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 11));
        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 32));

        // Salary formatting
        DefaultTableCellRenderer salaryRenderer =
                new DefaultTableCellRenderer() {

            private final DecimalFormat df =
                    new DecimalFormat("#,##0.00");

            @Override
            public void setValue(Object value) {
                if (value instanceof Number) {
                    setText(df.format(value) + " AFN");
                } else {
                    setText(value == null ? "" : value.toString());
                }
                setHorizontalAlignment(SwingConstants.RIGHT);
            }
        };

        table.getColumnModel().getColumn(7)
                .setCellRenderer(salaryRenderer);

        TableColumnModel columns = table.getColumnModel();
        columns.getColumn(0).setPreferredWidth(85);
        columns.getColumn(1).setPreferredWidth(150);
        columns.getColumn(2).setPreferredWidth(75);
        columns.getColumn(3).setPreferredWidth(110);
        columns.getColumn(4).setPreferredWidth(160);
        columns.getColumn(5).setPreferredWidth(140);
        columns.getColumn(6).setPreferredWidth(110);
        columns.getColumn(7).setPreferredWidth(120);
        columns.getColumn(8).setPreferredWidth(100);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(new LineBorder(
                new Color(220, 226, 235), 1, true));

        // SEARCH PANEL
        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 5));
        searchPanel.setBackground(Color.WHITE);

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 12));

        searchField = new JTextField(22);
        styleField(searchField);

        JButton searchBtn = createButton("Search", BLUE);
        JButton refreshBtn = createButton("Refresh", NAVY);

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(refreshBtn);

        // ACTION BUTTONS
        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 7));
        buttons.setBackground(BG);

        JButton addBtn = createButton("Add Employee", GREEN);
        JButton updateBtn = createButton("Update", BLUE);
        JButton deleteBtn = createButton("Delete", RED);
        JButton clearBtn = createButton("Clear", NAVY);

        buttons.add(addBtn);
        buttons.add(updateBtn);
        buttons.add(deleteBtn);
        buttons.add(clearBtn);

        // BOTTOM PANEL
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BG);
        bottomPanel.add(searchPanel, BorderLayout.NORTH);
        bottomPanel.add(buttons, BorderLayout.CENTER);

        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        statusLabel.setForeground(Color.GRAY);
        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(3, 5, 0, 5));

        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        // CENTER PANEL
        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.setBackground(BG);
        center.add(form, BorderLayout.NORTH);
        center.add(tableScroll, BorderLayout.CENTER);
        center.add(bottomPanel, BorderLayout.SOUTH);

        main.add(center, BorderLayout.CENTER);

        // BUTTON ACTIONS
        addBtn.addActionListener(e -> addEmployee());
        updateBtn.addActionListener(e -> updateEmployee());
        deleteBtn.addActionListener(e -> deleteEmployee());
        clearBtn.addActionListener(e -> clearFields());

        searchBtn.addActionListener(e -> searchEmployee());

        refreshBtn.addActionListener(e -> {
            searchField.setText("");
            loadEmployees();
        });

        searchField.addActionListener(e -> searchEmployee());

        // TABLE SELECTION
        table.getSelectionModel().addListSelectionListener(e -> {

            if (e.getValueIsAdjusting()) return;

            int viewRow = table.getSelectedRow();

            if (viewRow >= 0) {

                int row = table.convertRowIndexToModel(viewRow);

                idField.setText(valueAt(row, 0));
                nameField.setText(valueAt(row, 1));

                String gender = valueAt(row, 2);

                if (gender.isEmpty()) {
                    genderBox.setSelectedIndex(0);
                } else {
                    genderBox.setSelectedItem(gender);
                }

                phoneField.setText(valueAt(row, 3));
                emailField.setText(valueAt(row, 4));
                addressField.setText(valueAt(row, 5));
                jobField.setText(valueAt(row, 6));
                salaryField.setText(valueAt(row, 7));
            }
        });

        loadEmployees();
        setVisible(true);
    }

    // FIELD DESIGN
    private void styleField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setPreferredSize(new Dimension(180, 30));
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(210, 218, 230), 1, true),
                BorderFactory.createEmptyBorder(4, 7, 4, 7)));
    }

    // FORM FIELD
    private void addFormField(
            JPanel panel,
            GridBagConstraints g,
            int column,
            int row,
            String label,
            Component field) {

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.BOLD, 12));
        lbl.setForeground(TEXT);

        g.gridwidth = 1;
        g.gridy = row;
        g.gridx = column;
        g.weightx = 0;
        panel.add(lbl, g);

        g.gridx = column + 1;
        g.weightx = 1;
        panel.add(field, g);
    }

    // BUTTON DESIGN
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(
                8, 16, 8, 16));

        return button;
    }

    private String valueAt(int row, int column) {
        Object value = model.getValueAt(row, column);
        return value == null ? "" : value.toString();
    }

    // LOAD EMPLOYEES
    private void loadEmployees() {

        model.setRowCount(0);

        String sql = "SELECT EMPLOYEE_ID, EMPLOYEE_NAME, GENDER, "
                + "PHONE, EMAIL, ADDRESS, JOB_TITLE, SALARY, HIRE_DATE "
                + "FROM EMPLOYEE ORDER BY EMPLOYEE_ID";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("EMPLOYEE_ID"),
                        rs.getString("EMPLOYEE_NAME"),
                        rs.getString("GENDER"),
                        rs.getString("PHONE"),
                        rs.getString("EMAIL"),
                        rs.getString("ADDRESS"),
                        rs.getString("JOB_TITLE"),
                        rs.getBigDecimal("SALARY"),
                        rs.getDate("HIRE_DATE")
                    });
                }
            }

            statusLabel.setText(
                    "Total Employees: " + model.getRowCount());

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // VALIDATION
    private boolean validateFields() {

        if (nameField.getText().trim().isEmpty()
                || phoneField.getText().trim().isEmpty()
                || jobField.getText().trim().isEmpty()
                || salaryField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Name, Phone, Job Title and Salary are required!");
            return false;
        }

        if (nameField.getText().trim().length() > 100
                || phoneField.getText().trim().length() > 20
                || jobField.getText().trim().length() > 100) {

            JOptionPane.showMessageDialog(this,
                    "One or more fields exceed the allowed length!");
            return false;
        }

        String email = emailField.getText().trim();

        if (!email.isEmpty()
                && !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid email address!");
            return false;
        }

        try {
            BigDecimal salary =
                    new BigDecimal(salaryField.getText().trim());

            if (salary.compareTo(BigDecimal.ZERO) < 0
                    || salary.compareTo(
                            new BigDecimal("99999999.99")) > 0) {

                JOptionPane.showMessageDialog(this,
                        "Please enter a valid salary!");
                return false;
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Salary must be a valid number!");
            return false;
        }

        return true;
    }

    // ADD EMPLOYEE
    private void addEmployee() {

        if (!validateFields()) return;

        String sql = "INSERT INTO EMPLOYEE "
                + "(EMPLOYEE_NAME, GENDER, PHONE, EMAIL, ADDRESS, "
                + "JOB_TITLE, SALARY, HIRE_DATE) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, SYSDATE)";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, nameField.getText().trim());

                String gender = (String) genderBox.getSelectedItem();

                if (gender.equals("Select Gender")) {
                    ps.setNull(2, Types.VARCHAR);
                } else {
                    ps.setString(2, gender);
                }

                ps.setString(3, phoneField.getText().trim());
                ps.setString(4, emailField.getText().trim());
                ps.setString(5, addressField.getText().trim());
                ps.setString(6, jobField.getText().trim());

                ps.setBigDecimal(7,
                        new BigDecimal(salaryField.getText().trim()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "Employee Added Successfully!");

                loadEmployees();
                clearFields();
            }

        } catch (SQLException | NumberFormatException ex) {
            showError(ex);
        }
    }

    // UPDATE EMPLOYEE
    private void updateEmployee() {

        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select an employee first!");
            return;
        }

        if (!validateFields()) return;

        String sql = "UPDATE EMPLOYEE SET EMPLOYEE_NAME=?, GENDER=?, "
                + "PHONE=?, EMAIL=?, ADDRESS=?, JOB_TITLE=?, SALARY=? "
                + "WHERE EMPLOYEE_ID=?";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, nameField.getText().trim());

                String gender = (String) genderBox.getSelectedItem();

                if (gender.equals("Select Gender")) {
                    ps.setNull(2, Types.VARCHAR);
                } else {
                    ps.setString(2, gender);
                }

                ps.setString(3, phoneField.getText().trim());
                ps.setString(4, emailField.getText().trim());
                ps.setString(5, addressField.getText().trim());
                ps.setString(6, jobField.getText().trim());

                ps.setBigDecimal(7,
                        new BigDecimal(salaryField.getText().trim()));

                ps.setInt(8, Integer.parseInt(idField.getText()));

                int result = ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        result > 0
                                ? "Employee Updated Successfully!"
                                : "Employee Not Found!");

                loadEmployees();
                clearFields();
            }

        } catch (SQLException | NumberFormatException ex) {
            showError(ex);
        }
    }

    // DELETE EMPLOYEE
    private void deleteEmployee() {

        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select an employee first!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this employee?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        String sql = "DELETE FROM EMPLOYEE WHERE EMPLOYEE_ID=?";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, Integer.parseInt(idField.getText()));

                int result = ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        result > 0
                                ? "Employee Deleted Successfully!"
                                : "Employee Not Found!");

                loadEmployees();
                clearFields();
            }

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // SEARCH EMPLOYEE
    private void searchEmployee() {

        model.setRowCount(0);

        String sql = "SELECT EMPLOYEE_ID, EMPLOYEE_NAME, GENDER, "
                + "PHONE, EMAIL, ADDRESS, JOB_TITLE, SALARY, HIRE_DATE "
                + "FROM EMPLOYEE WHERE TO_CHAR(EMPLOYEE_ID) LIKE ? "
                + "OR LOWER(EMPLOYEE_NAME) LIKE LOWER(?) "
                + "OR PHONE LIKE ? "
                + "OR LOWER(JOB_TITLE) LIKE LOWER(?) "
                + "OR LOWER(EMAIL) LIKE LOWER(?) "
                + "ORDER BY EMPLOYEE_ID";

        String search = "%" + searchField.getText().trim() + "%";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, search);
                ps.setString(2, search);
                ps.setString(3, search);
                ps.setString(4, search);
                ps.setString(5, search);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        model.addRow(new Object[]{
                            rs.getInt("EMPLOYEE_ID"),
                            rs.getString("EMPLOYEE_NAME"),
                            rs.getString("GENDER"),
                            rs.getString("PHONE"),
                            rs.getString("EMAIL"),
                            rs.getString("ADDRESS"),
                            rs.getString("JOB_TITLE"),
                            rs.getBigDecimal("SALARY"),
                            rs.getDate("HIRE_DATE")
                        });
                    }
                }
            }

            statusLabel.setText(
                    "Search Results: " + model.getRowCount());

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // CLEAR FIELDS
    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        genderBox.setSelectedIndex(0);
        phoneField.setText("");
        emailField.setText("");
        addressField.setText("");
        jobField.setText("");
        salaryField.setText("");
        searchField.setText("");

        table.clearSelection();
        table.getRowSorter().setSortKeys(null);

        loadEmployees();
        nameField.requestFocus();
    }

    // ERROR MESSAGE
    private void showError(Exception ex) {

        JOptionPane.showMessageDialog(
                this,
                "Error: " + ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
    }
}
