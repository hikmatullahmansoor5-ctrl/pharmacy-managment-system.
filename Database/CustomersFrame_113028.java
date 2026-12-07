
package pharmacy;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.*;

public class CustomersFrame extends JFrame {

    private JTextField idField, nameField, phoneField;
    private JTextField emailField, searchField;
    private JTextArea addressArea;

    private JTable table;
    private DefaultTableModel model;
    private JLabel statusLabel;

    private final Color NAVY = new Color(24, 39, 75);
    private final Color BLUE = new Color(39, 110, 190);
    private final Color GREEN = new Color(35, 145, 105);
    private final Color RED = new Color(190, 65, 65);
    private final Color BG = new Color(244, 247, 251);
    private final Color TEXT = new Color(45, 55, 72);

    public CustomersFrame() {

        setTitle("Pharma Care - Customer Management");
        setSize(1150, 740);
        setMinimumSize(new Dimension(950, 620));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(new EmptyBorder(17, 25, 17, 25));

        JLabel heading = new JLabel(
                "PHARMA CARE  |  CUSTOMER MANAGEMENT"
        );

        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(NAVY);

        JLabel brand = new JLabel("CUSTOMER RECORDS");
        brand.setFont(new Font("Segoe UI", Font.BOLD, 11));
        brand.setForeground(GREEN);

        header.add(heading, BorderLayout.WEST);
        header.add(brand, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ================= MAIN PANEL =================

        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBackground(BG);
        mainPanel.setBorder(new EmptyBorder(16, 20, 12, 20));

        // ================= FORM CARD =================

        JPanel formCard = new JPanel(new BorderLayout(10, 12));
        formCard.setBackground(Color.WHITE);

        formCard.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(225, 230, 238)),
                        new EmptyBorder(15, 18, 15, 18)
                )
        );

        JLabel formTitle = new JLabel("CUSTOMER INFORMATION");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        formTitle.setForeground(NAVY);

        formCard.add(formTitle, BorderLayout.NORTH);

        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        idField = new JTextField();
        nameField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();

        idField.setEditable(false);
        idField.setBackground(new Color(240, 243, 247));

        addressArea = new JTextArea(2, 20);
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);

        styleField(idField);
        styleField(nameField);
        styleField(phoneField);
        styleField(emailField);

        addressArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        addressArea.setBorder(new EmptyBorder(7, 8, 7, 8));

        JScrollPane addressScroll = new JScrollPane(addressArea);
        addressScroll.setPreferredSize(new Dimension(200, 55));

        addFormField(fieldsPanel, gbc, 0, 0,
                "Customer ID:", idField);

        addFormField(fieldsPanel, gbc, 1, 0,
                "Customer Name:", nameField);

        addFormField(fieldsPanel, gbc, 0, 1,
                "Phone Number:", phoneField);

        addFormField(fieldsPanel, gbc, 1, 1,
                "Email Address:", emailField);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.gridwidth = 1;

        fieldsPanel.add(createLabel("Address:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.BOTH;

        fieldsPanel.add(addressScroll, gbc);

        formCard.add(fieldsPanel, BorderLayout.CENTER);

        // ================= SEARCH PANEL =================

        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 8)
        );

        searchPanel.setBackground(BG);
        searchPanel.setBorder(new EmptyBorder(3, 0, 3, 0));

        JLabel searchLabel = createLabel("Search Customer:");

        searchField = new JTextField(23);
        styleField(searchField);

        JButton searchButton = createButton("Search", BLUE);
        JButton showAllButton = createButton("Show All", NAVY);

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        // ================= TABLE =================

        model = new DefaultTableModel(
                new String[]{
                    "Customer ID",
                    "Customer Name",
                    "Phone",
                    "Email",
                    "Address",
                    "Created Date"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        table.setRowHeight(31);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setForeground(TEXT);
        table.setSelectionBackground(new Color(215, 230, 250));
        table.setSelectionForeground(NAVY);
        table.setGridColor(new Color(230, 234, 240));
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );
        table.setAutoCreateRowSorter(true);

        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(
                new Dimension(0, 37)
        );
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer renderer =
                new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable t, Object value,
                    boolean selected, boolean focused,
                    int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        t, value, selected, focused, row, column
                );

                if (!selected) {
                    c.setBackground(
                            row % 2 == 0
                                    ? Color.WHITE
                                    : new Color(246, 249, 253)
                    );
                }

                setBorder(new EmptyBorder(0, 8, 0, 8));

                return c;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(renderer);
        }

        table.getColumnModel().getColumn(0).setPreferredWidth(90);
        table.getColumnModel().getColumn(1).setPreferredWidth(170);
        table.getColumnModel().getColumn(2).setPreferredWidth(120);
        table.getColumnModel().getColumn(3).setPreferredWidth(180);
        table.getColumnModel().getColumn(4).setPreferredWidth(220);
        table.getColumnModel().getColumn(5).setPreferredWidth(120);

        JScrollPane tableScroll = new JScrollPane(table);

        tableScroll.setBorder(
                new LineBorder(new Color(225, 230, 238))
        );

        tableScroll.getViewport().setBackground(Color.WHITE);

        JPanel tableCard = new JPanel(new BorderLayout(0, 9));
        tableCard.setBackground(BG);

        JLabel tableTitle = new JLabel("REGISTERED CUSTOMERS");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        tableTitle.setForeground(NAVY);

        tableCard.add(tableTitle, BorderLayout.NORTH);
        tableCard.add(tableScroll, BorderLayout.CENTER);

        // ================= TOP CONTENT =================

        JPanel topContent = new JPanel(new BorderLayout(0, 8));
        topContent.setBackground(BG);

        topContent.add(formCard, BorderLayout.CENTER);
        topContent.add(searchPanel, BorderLayout.SOUTH);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 12));
        centerPanel.setBackground(BG);

        centerPanel.add(topContent, BorderLayout.NORTH);
        centerPanel.add(tableCard, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // ================= BUTTONS =================

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 9, 9)
        );

        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(
                new EmptyBorder(3, 10, 3, 10)
        );

        JButton addButton = createButton("Add Customer", GREEN);
        JButton updateButton = createButton("Update Customer", BLUE);
        JButton deleteButton = createButton("Delete Customer", RED);
        JButton clearButton = createButton(
                "Clear", new Color(105, 115, 130)
        );
        JButton refreshButton = createButton("Refresh", NAVY);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        // ================= FOOTER =================

        statusLabel = new JLabel("Ready | Select a customer or add a new one.");

        statusLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        statusLabel.setForeground(new Color(90, 105, 120));

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Color.WHITE);
        footer.setBorder(new EmptyBorder(8, 18, 8, 18));

        footer.add(buttonPanel, BorderLayout.CENTER);
        footer.add(statusLabel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        // ================= ACTION LISTENERS =================

        addButton.addActionListener(e -> addCustomer());

        updateButton.addActionListener(e -> updateCustomer());

        deleteButton.addActionListener(e -> deleteCustomer());

        clearButton.addActionListener(e -> clearFields());

        refreshButton.addActionListener(e -> {
            loadCustomers();
            clearFields();
        });

        searchButton.addActionListener(e -> searchCustomer());

        searchField.addActionListener(e -> searchCustomer());

        showAllButton.addActionListener(e -> {
            searchField.setText("");
            loadCustomers();
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectCustomer();
            }
        });

        // ================= LOAD DATA =================

        loadCustomers();

        setVisible(true);
    }

    // ================= UI HELPERS =================

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXT);

        return label;
    }

    private void styleField(JTextField field) {

        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(180, 33));

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(210, 218, 230)),
                        new EmptyBorder(5, 8, 5, 8)
                )
        );
    }

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(
                new EmptyBorder(9, 14, 9, 14)
        );

        return button;
    }

    private void addFormField(
            JPanel panel,
            GridBagConstraints gbc,
            int column,
            int row,
            String label,
            Component field) {

        gbc.gridx = column;
        gbc.gridy = row;
        gbc.weightx = 0;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        panel.add(createLabel(label), gbc);

        gbc.gridx = column + 1;
        gbc.weightx = 1;

        panel.add(field, gbc);
    }

    // ================= LOAD CUSTOMERS =================

    private void loadCustomers() {

        model.setRowCount(0);

        String sql = """
            SELECT CUSTOMER_ID, CUSTOMER_NAME, PHONE,
                   EMAIL, ADDRESS, CREATED_DATE
            FROM CUSTOMER
            ORDER BY CUSTOMER_ID
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                int count = 0;

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getInt("CUSTOMER_ID"),
                        rs.getString("CUSTOMER_NAME"),
                        rs.getString("PHONE"),
                        rs.getString("EMAIL"),
                        rs.getString("ADDRESS"),
                        rs.getDate("CREATED_DATE")
                    });

                    count++;
                }

                statusLabel.setText(
                        "Customers loaded successfully | Total Records: "
                        + count
                );
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= VALIDATION =================

    private boolean validateFields() {

        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();

        if (name.isEmpty() || phone.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Customer Name and Phone are required!",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        if (name.length() > 100) {
            JOptionPane.showMessageDialog(
                    this, "Customer Name is too long."
            );
            return false;
        }

        if (phone.length() > 20) {
            JOptionPane.showMessageDialog(
                    this, "Phone number is too long."
            );
            return false;
        }

        String email = emailField.getText().trim();

        if (!email.isEmpty()
                && !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address."
            );

            return false;
        }

        return true;
    }

    // ================= ADD CUSTOMER =================

    private void addCustomer() {

        if (!validateFields()) return;

        String sql = """
            INSERT INTO CUSTOMER
            (CUSTOMER_NAME, PHONE, EMAIL, ADDRESS, CREATED_DATE)
            VALUES (?, ?, ?, ?, SYSDATE)
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, nameField.getText().trim());
                ps.setString(2, phoneField.getText().trim());
                ps.setString(3, emailField.getText().trim());
                ps.setString(4, addressArea.getText().trim());

                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Customer Added Successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadCustomers();
            clearFields();

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= UPDATE CUSTOMER =================

    private void updateCustomer() {

        if (idField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please select a customer first!"
            );

            return;
        }

        if (!validateFields()) return;

        String sql = """
            UPDATE CUSTOMER
            SET CUSTOMER_NAME = ?,
                PHONE = ?,
                EMAIL = ?,
                ADDRESS = ?
            WHERE CUSTOMER_ID = ?
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, nameField.getText().trim());
                ps.setString(2, phoneField.getText().trim());
                ps.setString(3, emailField.getText().trim());
                ps.setString(4, addressArea.getText().trim());
                ps.setInt(5, Integer.parseInt(idField.getText()));

                int result = ps.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(
                            this, "Customer Updated Successfully!"
                    );

                    loadCustomers();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(
                            this, "Customer Not Found!"
                    );
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= DELETE CUSTOMER =================

    private void deleteCustomer() {

        if (idField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please select a customer first!"
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this customer?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        String sql =
                "DELETE FROM CUSTOMER WHERE CUSTOMER_ID = ?";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, Integer.parseInt(idField.getText()));

                int result = ps.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(
                            this, "Customer Deleted Successfully!"
                    );

                    loadCustomers();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(
                            this, "Customer Not Found!"
                    );
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= SEARCH CUSTOMER =================

    private void searchCustomer() {

        String keyword = searchField.getText().trim();

        if (keyword.isEmpty()) {
            loadCustomers();
            return;
        }

        model.setRowCount(0);

        String sql = """
            SELECT CUSTOMER_ID, CUSTOMER_NAME, PHONE,
                   EMAIL, ADDRESS, CREATED_DATE
            FROM CUSTOMER
            WHERE TO_CHAR(CUSTOMER_ID) LIKE ?
               OR UPPER(CUSTOMER_NAME) LIKE ?
               OR PHONE LIKE ?
               OR UPPER(EMAIL) LIKE ?
            ORDER BY CUSTOMER_ID
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                String value = "%" + keyword.toUpperCase() + "%";

                ps.setString(1, value);
                ps.setString(2, value);
                ps.setString(3, value);
                ps.setString(4, value);

                try (ResultSet rs = ps.executeQuery()) {

                    int count = 0;

                    while (rs.next()) {

                        model.addRow(new Object[]{
                            rs.getInt("CUSTOMER_ID"),
                            rs.getString("CUSTOMER_NAME"),
                            rs.getString("PHONE"),
                            rs.getString("EMAIL"),
                            rs.getString("ADDRESS"),
                            rs.getDate("CREATED_DATE")
                        });

                        count++;
                    }

                    statusLabel.setText(
                            "Search completed | Matching Records: " + count
                    );

                    if (count == 0) {
                        statusLabel.setText("No matching customer found.");
                    }
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= SELECT CUSTOMER =================

    private void selectCustomer() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) return;

        int row = table.convertRowIndexToModel(selectedRow);

        idField.setText(valueAt(row, 0));
        nameField.setText(valueAt(row, 1));
        phoneField.setText(valueAt(row, 2));
        emailField.setText(valueAt(row, 3));
        addressArea.setText(valueAt(row, 4));

        statusLabel.setText(
                "Selected Customer ID: " + idField.getText()
        );
    }

    private String valueAt(int row, int column) {

        Object value = model.getValueAt(row, column);

        return value == null ? "" : value.toString();
    }

    // ================= CLEAR FIELDS =================

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressArea.setText("");
        searchField.setText("");

        table.clearSelection();

        statusLabel.setText("Form cleared | Ready for new customer.");

        nameField.requestFocusInWindow();
    }

    // ================= ERROR HANDLING =================

    private void showError(Exception e) {

        JOptionPane.showMessageDialog(
                this,
                "Operation failed: " + e.getMessage(),
                "Pharma Care - Error",
                JOptionPane.ERROR_MESSAGE
        );

        statusLabel.setText("Operation failed. Please check the error.");

        e.printStackTrace();
    }
}

