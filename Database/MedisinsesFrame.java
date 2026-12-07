
package pharmacy;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.sql.*;

public class MedicinesFrame extends JFrame {

    private JTextField idField, nameField, genericField;
    private JTextField strengthField, dosageField;
    private JTextField priceField, categoryField, searchField;
    private JTextArea descriptionArea;

    private JTable table;
    private DefaultTableModel model;
    private JLabel statusLabel;

    private final Color NAVY = new Color(25, 42, 75);
    private final Color BLUE = new Color(35, 105, 180);
    private final Color GREEN = new Color(35, 145, 105);
    private final Color RED = new Color(190, 65, 65);
    private final Color BG = new Color(242, 246, 250);
    private final Color TEXT = new Color(45, 55, 70);
    private final Color BORDER = new Color(220, 228, 238);

    public MedicinesFrame() {

        setTitle("Pharma Care - Medicine Management");
        setSize(1200, 760);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(new EmptyBorder(15, 22, 15, 22));

        JLabel heading = new JLabel(
                "PHARMA CARE  |  MEDICINE MANAGEMENT"
        );
        heading.setFont(new Font("Segoe UI", Font.BOLD, 21));
        heading.setForeground(NAVY);

        JLabel currency = new JLabel("CURRENCY: AFN");
        currency.setFont(new Font("Segoe UI", Font.BOLD, 11));
        currency.setForeground(GREEN);

        header.add(heading, BorderLayout.WEST);
        header.add(currency, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ================= MAIN PANEL =================

        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBackground(BG);
        mainPanel.setBorder(new EmptyBorder(14, 18, 10, 18));

        // ================= FORM CARD =================

        JPanel formCard = new JPanel(new BorderLayout(8, 8));
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER, 1, true),
                new EmptyBorder(12, 15, 10, 15)
        ));

        JLabel formTitle = new JLabel("MEDICINE INFORMATION");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formTitle.setForeground(NAVY);

        // Form fields
        idField = new JTextField();
        nameField = new JTextField();
        genericField = new JTextField();
        strengthField = new JTextField();
        dosageField = new JTextField();
        priceField = new JTextField();
        categoryField = new JTextField();

        idField.setEditable(false);
        idField.setBackground(new Color(240, 243, 247));

        styleField(idField);
        styleField(nameField);
        styleField(genericField);
        styleField(strengthField);
        styleField(dosageField);
        styleField(priceField);
        styleField(categoryField);

        descriptionArea = new JTextArea(2, 20);
        descriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setBorder(new EmptyBorder(5, 7, 5, 7));

        JScrollPane descriptionScroll = new JScrollPane(descriptionArea);
        descriptionScroll.setPreferredSize(new Dimension(200, 48));

        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 7, 5, 7);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Row 0
        addFormField(fieldsPanel, gbc, 0, 0, "Medicine ID:", idField);
        addFormField(fieldsPanel, gbc, 2, 0, "Medicine Name:", nameField);

        // Row 1
        addFormField(fieldsPanel, gbc, 0, 1, "Generic Name:", genericField);
        addFormField(fieldsPanel, gbc, 2, 1, "Strength:", strengthField);

        // Row 2
        addFormField(fieldsPanel, gbc, 0, 2, "Dosage Form:", dosageField);
        addFormField(fieldsPanel, gbc, 2, 2, "Price (AFN):", priceField);

        // Row 3
        addFormField(fieldsPanel, gbc, 0, 3, "Category ID:", categoryField);

        gbc.gridx = 2;
        gbc.gridy = 3;
        gbc.weightx = 0;
        gbc.gridwidth = 1;
        fieldsPanel.add(createLabel("Description:"), gbc);

        gbc.gridx = 3;
        gbc.weightx = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.BOTH;
        fieldsPanel.add(descriptionScroll, gbc);

        JPanel formContent = new JPanel(new BorderLayout(0, 7));
        formContent.setBackground(Color.WHITE);
        formContent.add(formTitle, BorderLayout.NORTH);
        formContent.add(fieldsPanel, BorderLayout.CENTER);

        // ================= BUTTONS =================

        JButton addButton = createButton("Add Medicine", GREEN);
        JButton updateButton = createButton("Update Medicine", BLUE);
        JButton deleteButton = createButton("Delete Medicine", RED);
        JButton clearButton = createButton(
                "Clear", new Color(100, 110, 125)
        );
        JButton refreshButton = createButton("Refresh", NAVY);

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 3)
        );
        buttonPanel.setBackground(Color.WHITE);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        formCard.add(formContent, BorderLayout.CENTER);
        formCard.add(buttonPanel, BorderLayout.SOUTH);

        // ================= SEARCH PANEL =================

        JPanel searchCard = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 8)
        );
        searchCard.setBackground(Color.WHITE);
        searchCard.setBorder(new LineBorder(BORDER, 1, true));

        JLabel searchLabel = createLabel("Search Medicine:");

        searchField = new JTextField(25);
        styleField(searchField);

        JButton searchButton = createButton("Search", BLUE);
        JButton showAllButton = createButton("Show All", NAVY);

        searchCard.add(searchLabel);
        searchCard.add(searchField);
        searchCard.add(searchButton);
        searchCard.add(showAllButton);

        // ================= TOP CONTENT =================

        JPanel topContent = new JPanel(new BorderLayout(0, 9));
        topContent.setBackground(BG);
        topContent.add(formCard, BorderLayout.CENTER);
        topContent.add(searchCard, BorderLayout.SOUTH);

        // ================= TABLE =================

        model = new DefaultTableModel(
                new String[]{
                    "ID",
                    "Medicine Name",
                    "Generic Name",
                    "Strength",
                    "Dosage Form",
                    "Price (AFN)",
                    "Category ID",
                    "Description"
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
                new Dimension(0, 34)
        );
        table.getTableHeader().setReorderingAllowed(false);

        // Column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(45);
        table.getColumnModel().getColumn(1).setPreferredWidth(145);
        table.getColumnModel().getColumn(2).setPreferredWidth(135);
        table.getColumnModel().getColumn(3).setPreferredWidth(85);
        table.getColumnModel().getColumn(4).setPreferredWidth(100);
        table.getColumnModel().getColumn(5).setPreferredWidth(105);
        table.getColumnModel().getColumn(6).setPreferredWidth(75);
        table.getColumnModel().getColumn(7).setPreferredWidth(170);

        // Alternating row colors
        DefaultTableCellRenderer generalRenderer =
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

                setBorder(new EmptyBorder(0, 7, 0, 7));
                return c;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i)
                    .setCellRenderer(generalRenderer);
        }

        // AFN price renderer
        DefaultTableCellRenderer priceRenderer =
                new DefaultTableCellRenderer() {

            private final DecimalFormat formatter =
                    new DecimalFormat("#,##0.00");

            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value,
                    boolean selected, boolean focused,
                    int row, int column) {

                super.getTableCellRendererComponent(
                        table, value, selected, focused, row, column
                );

                setHorizontalAlignment(SwingConstants.RIGHT);

                if (value instanceof BigDecimal) {
                    setText(formatter.format(value) + " AFN");
                } else {
                    setText(value == null ? "" : value.toString());
                }

                if (!selected) {
                    setBackground(row % 2 == 0
                            ? Color.WHITE
                            : new Color(246, 249, 253));
                }

                setBorder(new EmptyBorder(0, 5, 0, 8));
                return this;
            }
        };

        table.getColumnModel().getColumn(5)
                .setCellRenderer(priceRenderer);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(new LineBorder(BORDER, 1, true));
        tableScroll.getViewport().setBackground(Color.WHITE);

        JPanel tableCard = new JPanel(new BorderLayout(0, 7));
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(new CompoundBorder(
                new LineBorder(BORDER, 1, true),
                new EmptyBorder(9, 10, 9, 10)
        ));

        JLabel tableTitle = new JLabel("REGISTERED MEDICINES");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tableTitle.setForeground(NAVY);

        tableCard.add(tableTitle, BorderLayout.NORTH);
        tableCard.add(tableScroll, BorderLayout.CENTER);

        // ================= CENTER =================

        JPanel centerPanel = new JPanel(new BorderLayout(0, 10));
        centerPanel.setBackground(BG);
        centerPanel.add(topContent, BorderLayout.NORTH);
        centerPanel.add(tableCard, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // ================= FOOTER =================

        statusLabel = new JLabel(
                "Ready | Select a medicine or add a new one."
        );
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        statusLabel.setForeground(new Color(90, 105, 120));

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Color.WHITE);
        footer.setBorder(new EmptyBorder(9, 20, 9, 20));

        footer.add(statusLabel, BorderLayout.WEST);

        JLabel footerBrand = new JLabel("PHARMA CARE  |  v1.0");
        footerBrand.setFont(new Font("Segoe UI", Font.BOLD, 10));
        footerBrand.setForeground(GREEN);

        footer.add(footerBrand, BorderLayout.EAST);

        add(mainPanel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        // ================= ACTION LISTENERS =================

        addButton.addActionListener(e -> addMedicine());
        updateButton.addActionListener(e -> updateMedicine());
        deleteButton.addActionListener(e -> deleteMedicine());
        clearButton.addActionListener(e -> clearFields());

        refreshButton.addActionListener(e -> {
            loadMedicines();
            clearFields();
        });

        searchButton.addActionListener(e -> searchMedicine());
        searchField.addActionListener(e -> searchMedicine());

        showAllButton.addActionListener(e -> {
            searchField.setText("");
            loadMedicines();
            statusLabel.setText("Showing all medicines.");
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectMedicine();
            }
        });

        // ================= LOAD DATA =================

        loadMedicines();

        setVisible(true);
    }

    // ================= UI HELPERS =================

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 11));
        label.setForeground(TEXT);
        return label;
    }

    private void addFormField(
            JPanel panel,
            GridBagConstraints gbc,
            int column,
            int row,
            String label,
            Component field) {

        gbc.gridy = row;
        gbc.gridx = column;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        panel.add(createLabel(label), gbc);

        gbc.gridx = column + 1;
        gbc.weightx = 1;

        panel.add(field, gbc);
    }

    private void styleField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        field.setPreferredSize(new Dimension(150, 30));
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(205, 215, 228), 1, true),
                new EmptyBorder(4, 7, 4, 7)
        ));
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 11));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(8, 13, 8, 13));
        button.setOpaque(true);
        return button;
    }

    // ================= LOAD MEDICINES =================

    private void loadMedicines() {

        model.setRowCount(0);

        String sql = """
            SELECT M_ID, M_NAME, GENERIC_NAME, STRENGTH,
                   DOSAGE_FORM, PRICE, CATEGORY_ID, DESCRIPTION
            FROM MEDICINE
            ORDER BY M_ID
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
                        rs.getInt("M_ID"),
                        rs.getString("M_NAME"),
                        rs.getString("GENERIC_NAME"),
                        rs.getString("STRENGTH"),
                        rs.getString("DOSAGE_FORM"),
                        rs.getBigDecimal("PRICE"),
                        rs.getInt("CATEGORY_ID"),
                        rs.getString("DESCRIPTION")
                    });

                    count++;
                }

                statusLabel.setText(
                        "Medicines loaded successfully | Total Records: "
                        + count
                );
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= VALIDATION =================

    private boolean validateFields() {

        if (nameField.getText().trim().isEmpty()
                || genericField.getText().trim().isEmpty()
                || strengthField.getText().trim().isEmpty()
                || dosageField.getText().trim().isEmpty()
                || priceField.getText().trim().isEmpty()
                || categoryField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all required medicine fields.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );

            return false;
        }

        try {
            BigDecimal price = new BigDecimal(
                    priceField.getText().trim()
            );

            if (price.compareTo(BigDecimal.ZERO) < 0) {
                JOptionPane.showMessageDialog(
                        this, "Price cannot be negative."
                );
                return false;
            }

            int categoryId = Integer.parseInt(
                    categoryField.getText().trim()
            );

            if (categoryId <= 0) {
                JOptionPane.showMessageDialog(
                        this, "Category ID must be greater than zero."
                );
                return false;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid numeric Price and Category ID.",
                    "Invalid Input",
                    JOptionPane.WARNING_MESSAGE
            );
            return false;
        }

        return true;
    }

    // ================= ADD MEDICINE =================

    private void addMedicine() {

        if (!validateFields()) return;

        String sql = """
            INSERT INTO MEDICINE
            (M_NAME, GENERIC_NAME, STRENGTH,
             DOSAGE_FORM, PRICE, CATEGORY_ID, DESCRIPTION)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, nameField.getText().trim());
                ps.setString(2, genericField.getText().trim());
                ps.setString(3, strengthField.getText().trim());
                ps.setString(4, dosageField.getText().trim());
                ps.setBigDecimal(
                        5, new BigDecimal(priceField.getText().trim())
                );
                ps.setInt(
                        6, Integer.parseInt(categoryField.getText().trim())
                );
                ps.setString(7, descriptionArea.getText().trim());

                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Medicine Added Successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadMedicines();
            clearFields();

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= UPDATE MEDICINE =================

    private void updateMedicine() {

        if (idField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a medicine from the table first."
            );
            return;
        }

        if (!validateFields()) return;

        String sql = """
            UPDATE MEDICINE
            SET M_NAME = ?, GENERIC_NAME = ?, STRENGTH = ?,
                DOSAGE_FORM = ?, PRICE = ?, CATEGORY_ID = ?,
                DESCRIPTION = ?
            WHERE M_ID = ?
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, nameField.getText().trim());
                ps.setString(2, genericField.getText().trim());
                ps.setString(3, strengthField.getText().trim());
                ps.setString(4, dosageField.getText().trim());
                ps.setBigDecimal(
                        5, new BigDecimal(priceField.getText().trim())
                );
                ps.setInt(
                        6, Integer.parseInt(categoryField.getText().trim())
                );
                ps.setString(7, descriptionArea.getText().trim());
                ps.setInt(8, Integer.parseInt(idField.getText().trim()));

                int result = ps.executeUpdate();

                if (result > 0) {
                    JOptionPane.showMessageDialog(
                            this, "Medicine Updated Successfully!"
                    );

                    loadMedicines();
                    clearFields();

                } else {
                    JOptionPane.showMessageDialog(
                            this, "Medicine Not Found!"
                    );
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= DELETE MEDICINE =================

    private void deleteMedicine() {

        if (idField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a medicine from the table first."
            );
            return;
        }

        try {
            int id = Integer.parseInt(idField.getText().trim());

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this medicine?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm != JOptionPane.YES_OPTION) return;

            String sql = "DELETE FROM MEDICINE WHERE M_ID = ?";

            try (Connection con = DatabaseConnection.getConnection()) {

                if (con == null) {
                    throw new SQLException("Database connection failed!");
                }

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, id);

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(
                                this, "Medicine Deleted Successfully!"
                        );

                        loadMedicines();
                        clearFields();

                    } else {
                        JOptionPane.showMessageDialog(
                                this, "Medicine Not Found!"
                        );
                    }
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= SEARCH MEDICINE =================

    private void searchMedicine() {

        String keyword = searchField.getText().trim();

        if (keyword.isEmpty()) {
            loadMedicines();
            return;
        }

        model.setRowCount(0);

        String sql = """
            SELECT M_ID, M_NAME, GENERIC_NAME, STRENGTH,
                   DOSAGE_FORM, PRICE, CATEGORY_ID, DESCRIPTION
            FROM MEDICINE
            WHERE UPPER(M_NAME) LIKE ?
               OR UPPER(GENERIC_NAME) LIKE ?
               OR TO_CHAR(M_ID) LIKE ?
            ORDER BY M_ID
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

                try (ResultSet rs = ps.executeQuery()) {

                    int count = 0;

                    while (rs.next()) {
                        model.addRow(new Object[]{
                            rs.getInt("M_ID"),
                            rs.getString("M_NAME"),
                            rs.getString("GENERIC_NAME"),
                            rs.getString("STRENGTH"),
                            rs.getString("DOSAGE_FORM"),
                            rs.getBigDecimal("PRICE"),
                            rs.getInt("CATEGORY_ID"),
                            rs.getString("DESCRIPTION")
                        });

                        count++;
                    }

                    statusLabel.setText(
                            count == 0
                            ? "No matching medicine found."
                            : "Search completed | Matching Records: " + count
                    );
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= SELECT MEDICINE =================

    private void selectMedicine() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) return;

        int row = table.convertRowIndexToModel(selectedRow);

        idField.setText(valueAt(row, 0));
        nameField.setText(valueAt(row, 1));
        genericField.setText(valueAt(row, 2));
        strengthField.setText(valueAt(row, 3));
        dosageField.setText(valueAt(row, 4));
        priceField.setText(valueAt(row, 5));
        categoryField.setText(valueAt(row, 6));
        descriptionArea.setText(valueAt(row, 7));

        statusLabel.setText(
                "Selected Medicine ID: " + idField.getText()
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
        genericField.setText("");
        strengthField.setText("");
        dosageField.setText("");
        priceField.setText("");
        categoryField.setText("");
        descriptionArea.setText("");
        searchField.setText("");

        table.clearSelection();

        statusLabel.setText(
                "Form cleared | Ready for new medicine."
        );

        nameField.requestFocusInWindow();
    }

    // ================= ERROR HANDLING =================

    private void showError(Exception e) {

        JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Pharma Care - Error",
                JOptionPane.ERROR_MESSAGE
        );

        statusLabel.setText(
                "Operation failed. Please check the error."
        );

        e.printStackTrace();
    }
}
