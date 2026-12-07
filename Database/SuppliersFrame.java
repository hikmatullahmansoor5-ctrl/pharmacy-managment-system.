
package pharmacy;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.*;

public class SuppliersFrame extends JFrame {

    private JTextField idField, nameField, contactField;
    private JTextField phoneField, emailField, searchField;
    private JTextArea addressArea;

    private JTable table;
    private DefaultTableModel model;
    private JLabel statusLabel;

    private final Color NAVY = new Color(25, 42, 75);
    private final Color BLUE = new Color(35, 105, 180);
    private final Color GREEN = new Color(35, 145, 105);
    private final Color RED = new Color(190, 65, 65);
    private final Color BG = new Color(242, 246, 250);
    private final Color TEXT = new Color(45, 55, 70);

    public SuppliersFrame() {

        setTitle("Pharma Care - Supplier Management");
        setSize(1150, 740);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(new EmptyBorder(16, 24, 16, 24));

        JLabel heading = new JLabel(
                "PHARMA CARE  |  SUPPLIER MANAGEMENT"
        );
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(NAVY);

        JLabel brand = new JLabel("PHARMACY MANAGEMENT SYSTEM");
        brand.setFont(new Font("Segoe UI", Font.BOLD, 11));
        brand.setForeground(GREEN);

        header.add(heading, BorderLayout.WEST);
        header.add(brand, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // MAIN PANEL
        JPanel main = new JPanel(new BorderLayout(12, 12));
        main.setBackground(BG);
        main.setBorder(new EmptyBorder(15, 20, 12, 20));

        // FORM CARD
        JPanel formCard = new JPanel(new BorderLayout(8, 8));
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 228, 238), 1, true),
                new EmptyBorder(12, 16, 12, 16)
        ));

        JLabel formTitle = new JLabel("SUPPLIER INFORMATION");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        formTitle.setForeground(NAVY);

        formCard.add(formTitle, BorderLayout.NORTH);

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setBackground(Color.WHITE);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 7, 5, 7);
        g.fill = GridBagConstraints.HORIZONTAL;

        idField = new JTextField();
        nameField = new JTextField();
        contactField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();

        idField.setEditable(false);
        idField.setBackground(new Color(240, 243, 247));

        addressArea = new JTextArea(2, 20);
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        addressArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        styleField(idField);
        styleField(nameField);
        styleField(contactField);
        styleField(phoneField);
        styleField(emailField);

        JScrollPane addressScroll = new JScrollPane(addressArea);
        addressScroll.setPreferredSize(new Dimension(200, 48));

        addFormField(fields, g, 0, 0, "Supplier ID:", idField);
        addFormField(fields, g, 1, 0, "Supplier Name:", nameField);
        addFormField(fields, g, 0, 1, "Contact Person:", contactField);
        addFormField(fields, g, 1, 1, "Phone:", phoneField);
        addFormField(fields, g, 0, 2, "Email:", emailField);
        addFormField(fields, g, 1, 2, "Address:", addressScroll);

        formCard.add(fields, BorderLayout.CENTER);

        // SEARCH PANEL
        JPanel searchCard = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 8)
        );
        searchCard.setBackground(Color.WHITE);
        searchCard.setBorder(new LineBorder(
                new Color(220, 228, 238), 1, true
        ));

        JLabel searchLabel = createLabel("Search Supplier:");

        searchField = new JTextField(24);
        styleField(searchField);

        JButton searchButton = createButton("Search", BLUE);
        JButton showAllButton = createButton("Show All", NAVY);

        searchCard.add(searchLabel);
        searchCard.add(searchField);
        searchCard.add(searchButton);
        searchCard.add(showAllButton);

        // TABLE
        model = new DefaultTableModel(
                new String[]{
                    "Supplier ID",
                    "Supplier Name",
                    "Contact Person",
                    "Phone",
                    "Email",
                    "Address"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(27);
        table.setForeground(TEXT);
        table.setSelectionBackground(new Color(215, 231, 250));
        table.setSelectionForeground(NAVY);
        table.setGridColor(new Color(230, 235, 242));
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);

        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );
        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(
                new Dimension(0, 35)
        );
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer renderer =
                new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value,
                    boolean selected, boolean focused,
                    int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, selected, focused, row, column
                );

                if (!selected) {
                    c.setBackground(row % 2 == 0
                            ? Color.WHITE
                            : new Color(246, 249, 253));
                }

                setBorder(new EmptyBorder(0, 8, 0, 8));
                return c;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel()
                    .getColumn(i).setCellRenderer(renderer);
        }

        table.getColumnModel().getColumn(0).setPreferredWidth(85);
        table.getColumnModel().getColumn(1).setPreferredWidth(160);
        table.getColumnModel().getColumn(2).setPreferredWidth(140);
        table.getColumnModel().getColumn(3).setPreferredWidth(120);
        table.getColumnModel().getColumn(4).setPreferredWidth(170);
        table.getColumnModel().getColumn(5).setPreferredWidth(220);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(new LineBorder(
                new Color(220, 228, 238), 1, true
        ));
        tableScroll.getViewport().setBackground(Color.WHITE);

        JPanel tableCard = new JPanel(new BorderLayout(0, 8));
        tableCard.setBackground(BG);

        JLabel tableTitle = new JLabel("REGISTERED SUPPLIERS");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        tableTitle.setForeground(NAVY);

        tableCard.add(tableTitle, BorderLayout.NORTH);
        tableCard.add(tableScroll, BorderLayout.CENTER);

        // TOP CONTENT
        JPanel topContent = new JPanel(new BorderLayout(0, 10));
        topContent.setBackground(BG);
        topContent.add(formCard, BorderLayout.CENTER);
        topContent.add(searchCard, BorderLayout.SOUTH);

        // BUTTONS
        JButton addButton = createButton("Add Supplier", GREEN);
        JButton updateButton = createButton("Update Supplier", BLUE);
        JButton deleteButton = createButton("Delete Supplier", RED);
        JButton clearButton = createButton(
                "Clear", new Color(105, 115, 130)
        );
        JButton refreshButton = createButton("Refresh", NAVY);

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 9, 8)
        );
        buttonPanel.setBackground(Color.WHITE);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        statusLabel = new JLabel("Ready | Select or add a supplier.");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(90, 105, 120));

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(new EmptyBorder(5, 15, 5, 15));
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        // CENTER
        JPanel center = new JPanel(new BorderLayout(0, 12));
        center.setBackground(BG);
        center.add(topContent, BorderLayout.NORTH);
        center.add(tableCard, BorderLayout.CENTER);

        main.add(center, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // ACTION LISTENERS
        addButton.addActionListener(e -> addSupplier());
        updateButton.addActionListener(e -> updateSupplier());
        deleteButton.addActionListener(e -> deleteSupplier());
        clearButton.addActionListener(e -> clearFields());

        refreshButton.addActionListener(e -> {
            loadSuppliers();
            clearFields();
        });

        searchButton.addActionListener(e -> searchSupplier());
        searchField.addActionListener(e -> searchSupplier());

        showAllButton.addActionListener(e -> {
            searchField.setText("");
            loadSuppliers();
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectSupplier();
            }
        });

        loadSuppliers();
        setVisible(true);
    }

    // UI HELPERS

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXT);
        return label;
    }

    private void styleField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(190, 31));
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(205, 215, 228), 1, true),
                new EmptyBorder(4, 8, 4, 8)
        ));
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(9, 14, 9, 14));
        button.setOpaque(true);
        return button;
    }

    private void addFormField(
            JPanel panel,
            GridBagConstraints g,
            int row,
            int column,
            String label,
            Component field) {

        g.gridy = row;
        g.gridx = column * 2;
        g.weightx = 0;
        g.weighty = 0;
        g.gridwidth = 1;
        g.fill = GridBagConstraints.HORIZONTAL;

        panel.add(createLabel(label), g);

        g.gridx = column * 2 + 1;
        g.weightx = 1;

        panel.add(field, g);
    }

    // LOAD SUPPLIERS

    private void loadSuppliers() {

        model.setRowCount(0);

        String sql = """
            SELECT S_ID, S_NAME, CONTACT_PERSON,
                   PHONE, EMAIL, ADDRESS
            FROM SUPPLIER
            ORDER BY S_ID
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
                        rs.getInt("S_ID"),
                        rs.getString("S_NAME"),
                        rs.getString("CONTACT_PERSON"),
                        rs.getString("PHONE"),
                        rs.getString("EMAIL"),
                        rs.getString("ADDRESS")
                    });
                    count++;
                }

                statusLabel.setText(
                        "Suppliers loaded successfully | Total Records: " + count
                );
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ADD SUPPLIER

    private void addSupplier() {

        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Supplier Name is required!"
            );
            nameField.requestFocusInWindow();
            return;
        }

        String sql = """
            INSERT INTO SUPPLIER
            (S_NAME, CONTACT_PERSON, PHONE, EMAIL, ADDRESS)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setString(2, contactField.getText().trim());
                ps.setString(3, phoneField.getText().trim());
                ps.setString(4, emailField.getText().trim());
                ps.setString(5, addressArea.getText().trim());
                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(
                    this, "Supplier Added Successfully!"
            );

            loadSuppliers();
            clearFields();

        } catch (Exception e) {
            showError(e);
        }
    }

    // UPDATE SUPPLIER

    private void updateSupplier() {

        if (idField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Please select a supplier first!"
            );
            return;
        }

        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Supplier Name is required!"
            );
            return;
        }

        String sql = """
            UPDATE SUPPLIER
            SET S_NAME = ?, CONTACT_PERSON = ?,
                PHONE = ?, EMAIL = ?, ADDRESS = ?
            WHERE S_ID = ?
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setString(2, contactField.getText().trim());
                ps.setString(3, phoneField.getText().trim());
                ps.setString(4, emailField.getText().trim());
                ps.setString(5, addressArea.getText().trim());
                ps.setInt(6, Integer.parseInt(idField.getText().trim()));

                int result = ps.executeUpdate();

                if (result > 0) {
                    JOptionPane.showMessageDialog(
                            this, "Supplier Updated Successfully!"
                    );
                    loadSuppliers();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(
                            this, "Supplier Not Found!"
                    );
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // DELETE SUPPLIER

    private void deleteSupplier() {

        if (idField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Please select a supplier first!"
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this supplier?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        String sql = "DELETE FROM SUPPLIER WHERE S_ID = ?";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, Integer.parseInt(idField.getText().trim()));

                int result = ps.executeUpdate();

                if (result > 0) {
                    JOptionPane.showMessageDialog(
                            this, "Supplier Deleted Successfully!"
                    );
                    loadSuppliers();
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(
                            this, "Supplier Not Found!"
                    );
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // SEARCH SUPPLIER

    private void searchSupplier() {

        String keyword = searchField.getText().trim();

        if (keyword.isEmpty()) {
            loadSuppliers();
            return;
        }

        model.setRowCount(0);

        String sql = """
            SELECT S_ID, S_NAME, CONTACT_PERSON,
                   PHONE, EMAIL, ADDRESS
            FROM SUPPLIER
            WHERE UPPER(S_NAME) LIKE ?
               OR UPPER(CONTACT_PERSON) LIKE ?
               OR PHONE LIKE ?
               OR UPPER(EMAIL) LIKE ?
               OR TO_CHAR(S_ID) LIKE ?
            ORDER BY S_ID
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                String value = "%" + keyword.toUpperCase() + "%";

                for (int i = 1; i <= 5; i++) {
                    ps.setString(i, value);
                }

                try (ResultSet rs = ps.executeQuery()) {

                    int count = 0;

                    while (rs.next()) {
                        model.addRow(new Object[]{
                            rs.getInt("S_ID"),
                            rs.getString("S_NAME"),
                            rs.getString("CONTACT_PERSON"),
                            rs.getString("PHONE"),
                            rs.getString("EMAIL"),
                            rs.getString("ADDRESS")
                        });
                        count++;
                    }

                    statusLabel.setText(
                            "Search completed | Matching Records: " + count
                    );
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // SELECT SUPPLIER

    private void selectSupplier() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) return;

        int row = table.convertRowIndexToModel(selectedRow);

        idField.setText(valueAt(row, 0));
        nameField.setText(valueAt(row, 1));
        contactField.setText(valueAt(row, 2));
        phoneField.setText(valueAt(row, 3));
        emailField.setText(valueAt(row, 4));
        addressArea.setText(valueAt(row, 5));

        statusLabel.setText(
                "Selected Supplier ID: " + idField.getText()
        );
    }

    private String valueAt(int row, int column) {
        Object value = model.getValueAt(row, column);
        return value == null ? "" : value.toString();
    }

    // CLEAR FIELDS

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        contactField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressArea.setText("");
        searchField.setText("");

        table.clearSelection();
        nameField.requestFocusInWindow();

        statusLabel.setText("Form cleared | Ready for new supplier.");
    }

    // ERROR HANDLING

    private void showError(Exception e) {

        JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Pharma Care - Error",
                JOptionPane.ERROR_MESSAGE
        );

        statusLabel.setText("Operation failed. Please check the error.");
        e.printStackTrace();
    }
}
