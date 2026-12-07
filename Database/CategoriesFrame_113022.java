
package pharmacy;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.*;

public class CategoriesFrame extends JFrame {

    private JTextField idField;
    private JTextField nameField;
    private JTextField searchField;
    private JTextArea descriptionArea;

    private JTable table;
    private DefaultTableModel model;
    private JLabel statusLabel;

    private final Color NAVY = new Color(24, 39, 75);
    private final Color BLUE = new Color(39, 110, 190);
    private final Color GREEN = new Color(35, 145, 105);
    private final Color RED = new Color(190, 65, 65);
    private final Color BG = new Color(244, 247, 251);
    private final Color TEXT = new Color(45, 55, 72);

    public CategoriesFrame() {

        setTitle("Pharma Care - Category Management");
        setSize(1150, 760);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));

        getContentPane().setBackground(BG);

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(
                BorderFactory.createEmptyBorder(12, 22, 12, 22)
        );

        JLabel heading = new JLabel(
                "PHARMA CARE  |  CATEGORY MANAGEMENT"
        );
        heading.setFont(new Font("Segoe UI", Font.BOLD, 21));
        heading.setForeground(NAVY);

        JLabel brand = new JLabel(
                "PHARMACY MANAGEMENT SYSTEM"
        );
        brand.setFont(new Font("Segoe UI", Font.BOLD, 10));
        brand.setForeground(GREEN);

        header.add(heading, BorderLayout.WEST);
        header.add(brand, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // ================= MAIN PANEL =================

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(BG);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(12, 18, 10, 18)
        );

        // ================= FORM CARD =================

        JPanel formCard = new JPanel(new BorderLayout(8, 8));
        formCard.setBackground(Color.WHITE);

        formCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 230, 238)
                        ),
                        BorderFactory.createEmptyBorder(
                                9, 15, 8, 15
                        )
                )
        );

        JLabel formTitle = new JLabel("CATEGORY INFORMATION");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formTitle.setForeground(NAVY);

        formCard.add(formTitle, BorderLayout.NORTH);

        // ================= FORM FIELDS =================

        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 7, 3, 7);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        idField = new JTextField();
        idField.setEditable(false);

        nameField = new JTextField();

        descriptionArea = new JTextArea(2, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        styleField(idField);
        styleField(nameField);

        descriptionArea.setBorder(
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        );

        JScrollPane descriptionScroll =
                new JScrollPane(descriptionArea);

        descriptionScroll.setPreferredSize(
                new Dimension(400, 48)
        );

        // Category ID
        addFormField(
                fieldsPanel, gbc, 0,
                "Category ID:", idField
        );

        // Category Name
        addFormField(
                fieldsPanel, gbc, 1,
                "Category Name:", nameField
        );

        // Description
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        fieldsPanel.add(
                createLabel("Description:"), gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        fieldsPanel.add(descriptionScroll, gbc);

        formCard.add(fieldsPanel, BorderLayout.CENTER);

        // ================= BUTTONS =================

        JButton addButton = createButton(
                "Add Category", GREEN
        );

        JButton updateButton = createButton(
                "Update Category", BLUE
        );

        JButton deleteButton = createButton(
                "Delete Category", RED
        );

        JButton clearButton = createButton(
                "Clear", new Color(105, 115, 130)
        );

        JButton refreshButton = createButton(
                "Refresh", NAVY
        );

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 2)
        );

        buttonPanel.setBackground(Color.WHITE);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        formCard.add(buttonPanel, BorderLayout.SOUTH);

        // ================= SEARCH PANEL =================

        JPanel searchCard = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        searchCard.setBackground(Color.WHITE);
        searchCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 230, 238)
                        ),
                        BorderFactory.createEmptyBorder(2, 10, 2, 10)
                )
        );

        JLabel searchLabel = createLabel("Search Category:");

        searchField = new JTextField(22);
        styleField(searchField);

        JButton searchButton = createButton("Search", BLUE);

        searchCard.add(searchLabel);
        searchCard.add(searchField);
        searchCard.add(searchButton);

        // ================= TOP CONTENT =================

        JPanel topContent = new JPanel(
                new BorderLayout(0, 7)
        );

        topContent.setBackground(BG);

        topContent.add(formCard, BorderLayout.CENTER);
        topContent.add(searchCard, BorderLayout.SOUTH);

        // ================= TABLE =================

        model = new DefaultTableModel(
                new String[]{
                    "Category ID",
                    "Category Name",
                    "Description"
                },
                0
        ) {
            @Override
            public boolean isCellEditable(
                    int row, int column
            ) {
                return false;
            }
        };

        table = new JTable(model);

        table.setRowHeight(29);
        table.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        table.setForeground(TEXT);
        table.setSelectionBackground(
                new Color(215, 230, 250)
        );
        table.setSelectionForeground(NAVY);
        table.setGridColor(
                new Color(230, 234, 240)
        );

        table.setShowVerticalLines(false);
        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        table.setAutoCreateRowSorter(true);
        table.setFillsViewportHeight(true);

        // Table Header
        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);

        table.getTableHeader().setPreferredSize(
                new Dimension(0, 36)
        );

        table.getTableHeader().setReorderingAllowed(false);

        // Alternating Row Colors
        DefaultTableCellRenderer renderer =
                new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                Component c =
                        super.getTableCellRendererComponent(
                                table,
                                value,
                                isSelected,
                                hasFocus,
                                row,
                                column
                        );

                if (!isSelected) {
                    c.setBackground(
                            row % 2 == 0
                                    ? Color.WHITE
                                    : new Color(246, 249, 253)
                    );
                }

                setBorder(
                        BorderFactory.createEmptyBorder(
                                0, 10, 0, 10
                        )
                );

                return c;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(renderer);
        }

        table.getColumnModel()
                .getColumn(0)
                .setPreferredWidth(130);

        table.getColumnModel()
                .getColumn(1)
                .setPreferredWidth(230);

        table.getColumnModel()
                .getColumn(2)
                .setPreferredWidth(550);

        JScrollPane tableScroll = new JScrollPane(table);

        tableScroll.setBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 230, 238)
                )
        );

        tableScroll.getViewport().setBackground(Color.WHITE);

        // ================= TABLE CARD =================

        JPanel tableCard = new JPanel(new BorderLayout());

        tableCard.setBackground(Color.WHITE);

        tableCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 230, 238)
                        ),
                        BorderFactory.createEmptyBorder(
                                8, 9, 8, 9
                        )
                )
        );

        JLabel tableTitle = new JLabel("CATEGORY RECORDS");

        tableTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        tableTitle.setForeground(NAVY);

        tableTitle.setBorder(
                BorderFactory.createEmptyBorder(
                        3, 5, 8, 5
                )
        );

        tableCard.add(tableTitle, BorderLayout.NORTH);
        tableCard.add(tableScroll, BorderLayout.CENTER);

        // ================= CENTER PANEL =================

        JPanel centerPanel = new JPanel(
                new BorderLayout(0, 8)
        );

        centerPanel.setBackground(BG);

        centerPanel.add(topContent, BorderLayout.NORTH);
        centerPanel.add(tableCard, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // ================= FOOTER =================

        statusLabel = new JLabel(
                "Ready | Select a category or add a new category."
        );

        statusLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );

        statusLabel.setForeground(
                new Color(90, 105, 120)
        );

        JPanel footer = new JPanel(new BorderLayout());

        footer.setBackground(Color.WHITE);

        footer.setBorder(
                BorderFactory.createEmptyBorder(
                        9, 18, 9, 18
                )
        );

        footer.add(statusLabel, BorderLayout.WEST);

        JLabel footerBrand = new JLabel(
                "PHARMA CARE  |  v1.0"
        );

        footerBrand.setFont(
                new Font("Segoe UI", Font.BOLD, 10)
        );

        footerBrand.setForeground(GREEN);

        footer.add(footerBrand, BorderLayout.EAST);

        add(footer, BorderLayout.SOUTH);

        // ================= ACTION LISTENERS =================

        addButton.addActionListener(e -> addCategory());

        updateButton.addActionListener(e -> updateCategory());

        deleteButton.addActionListener(e -> deleteCategory());

        clearButton.addActionListener(e -> clearFields());

        refreshButton.addActionListener(e -> {
            loadCategories();
            clearFields();
        });

        searchButton.addActionListener(e -> searchCategory());

        searchField.addActionListener(e -> searchCategory());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectCategory();
            }
        });

        // ================= LOAD DATA =================

        loadCategories();

        setVisible(true);
    }

    // ================= UI HELPERS =================

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        label.setForeground(TEXT);

        return label;
    }

    private void styleField(JTextField field) {

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        field.setPreferredSize(
                new Dimension(250, 32)
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 218, 230)
                        ),
                        BorderFactory.createEmptyBorder(
                                4, 8, 4, 8
                        )
                )
        );
    }

    private JButton createButton(
            String text, Color color
    ) {

        JButton button = new JButton(text);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 11)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(color);

        button.setFocusPainted(false);
        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(
                BorderFactory.createEmptyBorder(
                        7, 12, 7, 12
                )
        );

        button.setOpaque(true);

        return button;
    }

    private void addFormField(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label,
            Component field) {

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        panel.add(createLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(field, gbc);
    }

    // ================= LOAD CATEGORIES =================

    private void loadCategories() {

        model.setRowCount(0);

        String sql = """
            SELECT C_ID, C_NAME, DESCRIPTION
            FROM CATEGORY
            ORDER BY C_ID
        """;

        try (Connection con =
                DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException(
                        "Database connection failed!"
                );
            }

            try (PreparedStatement ps =
                    con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                int count = 0;

                while (rs.next()) {

                    model.addRow(new Object[]{
                        rs.getInt("C_ID"),
                        rs.getString("C_NAME"),
                        rs.getString("DESCRIPTION")
                    });

                    count++;
                }

                statusLabel.setText(
                        "Categories loaded successfully | Total Records: "
                        + count
                );
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= ADD CATEGORY =================

    private void addCategory() {

        String name = nameField.getText().trim();

        String description =
                descriptionArea.getText().trim();

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Category Name is required!"
            );

            nameField.requestFocusInWindow();
            return;
        }

        String sql = """
            INSERT INTO CATEGORY (C_NAME, DESCRIPTION)
            VALUES (?, ?)
        """;

        try (Connection con =
                DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException(
                        "Database connection failed!"
                );
            }

            try (PreparedStatement ps =
                    con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, description);

                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Category Added Successfully!"
            );

            loadCategories();
            clearFields();

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= UPDATE CATEGORY =================

    private void updateCategory() {

        if (idField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a category first!"
            );

            return;
        }

        String name = nameField.getText().trim();

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Category Name is required!"
            );

            nameField.requestFocusInWindow();
            return;
        }

        String sql = """
            UPDATE CATEGORY
            SET C_NAME = ?, DESCRIPTION = ?
            WHERE C_ID = ?
        """;

        try (Connection con =
                DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException(
                        "Database connection failed!"
                );
            }

            try (PreparedStatement ps =
                    con.prepareStatement(sql)) {

                ps.setString(1, name);

                ps.setString(
                        2,
                        descriptionArea.getText().trim()
                );

                ps.setInt(
                        3,
                        Integer.parseInt(
                                idField.getText().trim()
                        )
                );

                int result = ps.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Category Updated Successfully!"
                    );

                    loadCategories();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Category Not Found!"
                    );
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= DELETE CATEGORY =================

    private void deleteCategory() {

        if (idField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a category first!"
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this category?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql =
                "DELETE FROM CATEGORY WHERE C_ID = ?";

        try (Connection con =
                DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException(
                        "Database connection failed!"
                );
            }

            try (PreparedStatement ps =
                    con.prepareStatement(sql)) {

                ps.setInt(
                        1,
                        Integer.parseInt(
                                idField.getText().trim()
                        )
                );

                int result = ps.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Category Deleted Successfully!"
                    );

                    loadCategories();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Category Not Found!"
                    );
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= SEARCH CATEGORY =================

    private void searchCategory() {

        String keyword = searchField.getText().trim();

        if (keyword.isEmpty()) {
            loadCategories();
            return;
        }

        model.setRowCount(0);

        String sql = """
            SELECT C_ID, C_NAME, DESCRIPTION
            FROM CATEGORY
            WHERE UPPER(C_NAME) LIKE ?
               OR TO_CHAR(C_ID) LIKE ?
            ORDER BY C_ID
        """;

        try (Connection con =
                DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException(
                        "Database connection failed!"
                );
            }

            try (PreparedStatement ps =
                    con.prepareStatement(sql)) {

                String value =
                        "%" + keyword.toUpperCase() + "%";

                ps.setString(1, value);
                ps.setString(2, value);

                try (ResultSet rs = ps.executeQuery()) {

                    int count = 0;

                    while (rs.next()) {

                        model.addRow(new Object[]{
                            rs.getInt("C_ID"),
                            rs.getString("C_NAME"),
                            rs.getString("DESCRIPTION")
                        });

                        count++;
                    }

                    statusLabel.setText(
                            "Search completed | Matching Records: "
                            + count
                    );
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // ================= SELECT CATEGORY =================

    private void selectCategory() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            return;
        }

        int row =
                table.convertRowIndexToModel(selectedRow);

        idField.setText(
                String.valueOf(model.getValueAt(row, 0))
        );

        nameField.setText(valueAt(row, 1));

        descriptionArea.setText(valueAt(row, 2));
    }

    private String valueAt(int row, int column) {

        Object value = model.getValueAt(row, column);

        return value == null ? "" : value.toString();
    }

    // ================= CLEAR FIELDS =================

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        descriptionArea.setText("");
        searchField.setText("");

        table.clearSelection();

        nameField.requestFocusInWindow();

        statusLabel.setText("Ready | Form cleared.");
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

