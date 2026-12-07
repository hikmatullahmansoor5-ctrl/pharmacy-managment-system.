
package pharmacy;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class InventoryFrame extends JFrame {

    private JComboBox<MedicineItem> medicineBox;
    private JComboBox<SupplierItem> supplierBox;

    private JTextField idField, batchField, expiryField;
    private JTextField quantityField, priceField, receivedField, searchField;

    private JTable table;
    private DefaultTableModel model;
    private JLabel statusLabel;

    private final Color NAVY = new Color(24, 39, 75);
    private final Color BLUE = new Color(39, 110, 190);
    private final Color GREEN = new Color(35, 145, 105);
    private final Color RED = new Color(190, 65, 65);
    private final Color BG = new Color(244, 247, 251);
    private final Color TEXT = new Color(45, 55, 72);

    public InventoryFrame() {

        setTitle("Pharmacy Management System - Inventory");
        setSize(1200, 740);
        setMinimumSize(new Dimension(950, 620));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(BG);
        main.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        setContentPane(main);

        // HEADER
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 3));
        header.setBackground(BG);

        JLabel heading = new JLabel("INVENTORY MANAGEMENT");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
                "Manage medicine stock, suppliers, batches and expiry dates");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(Color.GRAY);

        header.add(heading);
        header.add(subtitle);

        main.add(header, BorderLayout.NORTH);

        // FORM
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 226, 235), 1, true),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        idField = new JTextField();
        idField.setEditable(false);

        medicineBox = new JComboBox<>();
        supplierBox = new JComboBox<>();

        batchField = new JTextField();
        expiryField = new JTextField();
        quantityField = new JTextField();
        priceField = new JTextField();
        receivedField = new JTextField(LocalDate.now().toString());

        styleField(idField);
        styleField(batchField);
        styleField(expiryField);
        styleField(quantityField);
        styleField(priceField);
        styleField(receivedField);

        styleCombo(medicineBox);
        styleCombo(supplierBox);

        JLabel formTitle = new JLabel("Inventory Information");
        formTitle.setFont(new Font("Arial", Font.BOLD, 15));
        formTitle.setForeground(NAVY);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 7, 5, 7);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 4;
        g.weightx = 1;
        formPanel.add(formTitle, g);

        addFormField(formPanel, g, 0, 1, "Inventory ID:", idField);
        addFormField(formPanel, g, 2, 1, "Medicine:", medicineBox);

        addFormField(formPanel, g, 0, 2, "Supplier:", supplierBox);
        addFormField(formPanel, g, 2, 2, "Batch Number:", batchField);

        addFormField(formPanel, g, 0, 3, "Expiry Date:", expiryField);
        addFormField(formPanel, g, 2, 3, "Quantity:", quantityField);

        addFormField(formPanel, g, 0, 4, "Purchase Price (AFN):", priceField);
        addFormField(formPanel, g, 2, 4, "Received Date:", receivedField);

        // TABLE MODEL
        model = new DefaultTableModel(
                new String[]{
                    "Inventory ID",
                    "Medicine ID",
                    "Medicine",
                    "Supplier ID",
                    "Supplier",
                    "Batch Number",
                    "Expiry Date",
                    "Quantity",
                    "Purchase Price (AFN)",
                    "Received Date"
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

        // PRICE FORMAT
        DefaultTableCellRenderer priceRenderer =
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

        table.getColumnModel().getColumn(8)
                .setCellRenderer(priceRenderer);

        table.getColumnModel().getColumn(0).setPreferredWidth(85);
        table.getColumnModel().getColumn(1).setPreferredWidth(75);
        table.getColumnModel().getColumn(2).setPreferredWidth(145);
        table.getColumnModel().getColumn(3).setPreferredWidth(75);
        table.getColumnModel().getColumn(4).setPreferredWidth(130);
        table.getColumnModel().getColumn(5).setPreferredWidth(110);
        table.getColumnModel().getColumn(6).setPreferredWidth(100);
        table.getColumnModel().getColumn(7).setPreferredWidth(75);
        table.getColumnModel().getColumn(8).setPreferredWidth(140);
        table.getColumnModel().getColumn(9).setPreferredWidth(105);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(new LineBorder(
                new Color(220, 226, 235), 1, true));

        // SEARCH PANEL
        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 5));
        searchPanel.setBackground(Color.WHITE);

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 12));

        searchField = new JTextField(24);
        styleField(searchField);

        JButton searchButton = createButton("Search", BLUE);
        JButton refreshButton = createButton("Refresh", NAVY);

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        // ACTION BUTTONS
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 7));
        buttonPanel.setBackground(BG);

        JButton addButton = createButton("Add Inventory", GREEN);
        JButton updateButton = createButton("Update", BLUE);
        JButton deleteButton = createButton("Delete", RED);
        JButton clearButton = createButton("Clear", NAVY);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        // BOTTOM PANEL
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BG);

        bottomPanel.add(searchPanel, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);

        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        statusLabel.setForeground(Color.GRAY);
        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(3, 5, 0, 5));

        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        // CENTER PANEL
        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.setBackground(BG);

        center.add(formPanel, BorderLayout.NORTH);
        center.add(tableScroll, BorderLayout.CENTER);
        center.add(bottomPanel, BorderLayout.SOUTH);

        main.add(center, BorderLayout.CENTER);

        // LOAD DATA
        loadMedicine();
        loadSuppliers();
        loadInventory();

        // BUTTON ACTIONS
        addButton.addActionListener(e -> addInventory());
        updateButton.addActionListener(e -> updateInventory());
        deleteButton.addActionListener(e -> deleteInventory());

        searchButton.addActionListener(e -> searchInventory());
        searchField.addActionListener(e -> searchInventory());

        refreshButton.addActionListener(e -> {
            searchField.setText("");
            loadInventory();
        });

        clearButton.addActionListener(e -> clearFields());

        // TABLE SELECTION
        table.getSelectionModel().addListSelectionListener(e -> {

            if (e.getValueIsAdjusting()) return;

            int viewRow = table.getSelectedRow();

            if (viewRow >= 0) {
                int row = table.convertRowIndexToModel(viewRow);
                selectInventory(row);
            }
        });

        setVisible(true);
    }

    // MEDICINE ITEM
    private static class MedicineItem {

        int id;
        String name;

        MedicineItem(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    // SUPPLIER ITEM
    private static class SupplierItem {

        int id;
        String name;

        SupplierItem(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    // FIELD DESIGN
    private void styleField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setPreferredSize(new Dimension(180, 30));

        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(210, 218, 230), 1, true),
                BorderFactory.createEmptyBorder(4, 7, 4, 7)));
    }

    // COMBO DESIGN
    private void styleCombo(JComboBox<?> combo) {

        combo.setFont(new Font("Arial", Font.PLAIN, 12));
        combo.setPreferredSize(new Dimension(180, 30));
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

    // LOAD MEDICINES
    private void loadMedicine() {

        medicineBox.removeAllItems();

        String sql =
                "SELECT M_ID, M_NAME FROM MEDICINE ORDER BY M_NAME";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    medicineBox.addItem(new MedicineItem(
                            rs.getInt("M_ID"),
                            rs.getString("M_NAME")));
                }
            }

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // LOAD SUPPLIERS
    private void loadSuppliers() {

        supplierBox.removeAllItems();

        String sql =
                "SELECT S_ID, S_NAME FROM SUPPLIER ORDER BY S_NAME";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    supplierBox.addItem(new SupplierItem(
                            rs.getInt("S_ID"),
                            rs.getString("S_NAME")));
                }
            }

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // INVENTORY SELECT QUERY
    private String getInventoryQuery() {

        return "SELECT i.INVENTORY_ID, i.MEDICINE_ID, m.M_NAME, "
                + "i.SUPPLIER_ID, s.S_NAME, i.BATCH_NUMBER, "
                + "i.EXPIRY_DATE, i.QUANTITY, i.PURCHASE_PRICE, "
                + "i.RECEIVED_DATE "
                + "FROM INVENTORY i "
                + "JOIN MEDICINE m ON i.MEDICINE_ID = m.M_ID "
                + "JOIN SUPPLIER s ON i.SUPPLIER_ID = s.S_ID ";
    }

    // ADD ROW TO TABLE
    private void addTableRow(ResultSet rs) throws SQLException {

        model.addRow(new Object[]{
            rs.getInt("INVENTORY_ID"),
            rs.getInt("MEDICINE_ID"),
            rs.getString("M_NAME"),
            rs.getInt("SUPPLIER_ID"),
            rs.getString("S_NAME"),
            rs.getString("BATCH_NUMBER"),
            rs.getDate("EXPIRY_DATE"),
            rs.getInt("QUANTITY"),
            rs.getBigDecimal("PURCHASE_PRICE"),
            rs.getDate("RECEIVED_DATE")
        });
    }

    // LOAD INVENTORY
    private void loadInventory() {

        model.setRowCount(0);

        String sql = getInventoryQuery()
                + "ORDER BY i.INVENTORY_ID";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    addTableRow(rs);
                }
            }

            statusLabel.setText(
                    "Total Inventory Records: " + model.getRowCount());

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // VALIDATION
    private boolean validateFields() {

        if (medicineBox.getSelectedItem() == null
                || supplierBox.getSelectedItem() == null
                || batchField.getText().trim().isEmpty()
                || expiryField.getText().trim().isEmpty()
                || quantityField.getText().trim().isEmpty()
                || priceField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all required fields.");

            return false;
        }

        if (batchField.getText().trim().length() > 50) {
            JOptionPane.showMessageDialog(this,
                    "Batch Number is too long.");
            return false;
        }

        try {

            LocalDate expiry =
                    LocalDate.parse(expiryField.getText().trim());

            String receivedText = receivedField.getText().trim();

            if (!receivedText.isEmpty()) {
                LocalDate.parse(receivedText);
            }

            int quantity =
                    Integer.parseInt(quantityField.getText().trim());

            BigDecimal price =
                    new BigDecimal(priceField.getText().trim());

            if (quantity < 0) {
                JOptionPane.showMessageDialog(this,
                        "Quantity cannot be negative.");
                return false;
            }

            if (price.compareTo(BigDecimal.ZERO) < 0) {
                JOptionPane.showMessageDialog(this,
                        "Purchase Price cannot be negative.");
                return false;
            }

            return true;

        } catch (DateTimeParseException ex) {

            JOptionPane.showMessageDialog(this,
                    "Dates must use YYYY-MM-DD format.");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Quantity must be an integer and price must be numeric.");

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this,
                    ex.getMessage());
        }

        return false;
    }

    // ADD INVENTORY
    private void addInventory() {

        if (!validateFields()) return;

        MedicineItem medicine =
                (MedicineItem) medicineBox.getSelectedItem();

        SupplierItem supplier =
                (SupplierItem) supplierBox.getSelectedItem();

        String sql = "INSERT INTO INVENTORY "
                + "(MEDICINE_ID, SUPPLIER_ID, BATCH_NUMBER, EXPIRY_DATE, "
                + "QUANTITY, PURCHASE_PRICE, RECEIVED_DATE) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, medicine.id);
                ps.setInt(2, supplier.id);
                ps.setString(3, batchField.getText().trim());

                ps.setDate(4,
                        Date.valueOf(expiryField.getText().trim()));

                ps.setInt(5,
                        Integer.parseInt(quantityField.getText().trim()));

                ps.setBigDecimal(6,
                        new BigDecimal(priceField.getText().trim()));

                if (receivedField.getText().trim().isEmpty()) {
                    ps.setNull(7, Types.DATE);
                } else {
                    ps.setDate(7,
                            Date.valueOf(receivedField.getText().trim()));
                }

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "Inventory added successfully!");

                loadInventory();
                clearFields();
            }

        } catch (SQLException | IllegalArgumentException ex) {
            showError(ex);
        }
    }

    // UPDATE INVENTORY
    private void updateInventory() {

        if (idField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select an inventory record first.");
            return;
        }

        if (!validateFields()) return;

        MedicineItem medicine =
                (MedicineItem) medicineBox.getSelectedItem();

        SupplierItem supplier =
                (SupplierItem) supplierBox.getSelectedItem();

        String sql = "UPDATE INVENTORY SET MEDICINE_ID=?, "
                + "SUPPLIER_ID=?, BATCH_NUMBER=?, EXPIRY_DATE=?, "
                + "QUANTITY=?, PURCHASE_PRICE=?, RECEIVED_DATE=? "
                + "WHERE INVENTORY_ID=?";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, medicine.id);
                ps.setInt(2, supplier.id);
                ps.setString(3, batchField.getText().trim());

                ps.setDate(4,
                        Date.valueOf(expiryField.getText().trim()));

                ps.setInt(5,
                        Integer.parseInt(quantityField.getText().trim()));

                ps.setBigDecimal(6,
                        new BigDecimal(priceField.getText().trim()));

                if (receivedField.getText().trim().isEmpty()) {
                    ps.setNull(7, Types.DATE);
                } else {
                    ps.setDate(7,
                            Date.valueOf(receivedField.getText().trim()));
                }

                ps.setInt(8,
                        Integer.parseInt(idField.getText().trim()));

                int rows = ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        rows > 0
                                ? "Inventory updated successfully!"
                                : "Inventory record not found.");

                loadInventory();
                clearFields();
            }

        } catch (SQLException | IllegalArgumentException ex) {
            showError(ex);
        }
    }

    // DELETE INVENTORY
    private void deleteInventory() {

        if (idField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select an inventory record first.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this inventory record?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        String sql =
                "DELETE FROM INVENTORY WHERE INVENTORY_ID=?";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1,
                        Integer.parseInt(idField.getText().trim()));

                int rows = ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        rows > 0
                                ? "Inventory deleted successfully!"
                                : "Inventory record not found.");

                loadInventory();
                clearFields();
            }

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // SEARCH INVENTORY
    private void searchInventory() {

        model.setRowCount(0);

        String keyword = searchField.getText().trim();

        String sql = getInventoryQuery()
                + "WHERE TO_CHAR(i.INVENTORY_ID) LIKE ? "
                + "OR UPPER(i.BATCH_NUMBER) LIKE UPPER(?) "
                + "OR UPPER(m.M_NAME) LIKE UPPER(?) "
                + "ORDER BY i.INVENTORY_ID";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                String search = "%" + keyword + "%";

                ps.setString(1, search);
                ps.setString(2, search);
                ps.setString(3, search);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        addTableRow(rs);
                    }
                }
            }

            statusLabel.setText(
                    "Search Results: " + model.getRowCount());

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // SELECT INVENTORY
    private void selectInventory(int row) {

        idField.setText(valueAt(row, 0));

        int medicineId = Integer.parseInt(valueAt(row, 1));
        int supplierId = Integer.parseInt(valueAt(row, 3));

        for (int i = 0; i < medicineBox.getItemCount(); i++) {

            if (medicineBox.getItemAt(i).id == medicineId) {
                medicineBox.setSelectedIndex(i);
                break;
            }
        }

        for (int i = 0; i < supplierBox.getItemCount(); i++) {

            if (supplierBox.getItemAt(i).id == supplierId) {
                supplierBox.setSelectedIndex(i);
                break;
            }
        }

        batchField.setText(valueAt(row, 5));
        expiryField.setText(valueAt(row, 6));
        quantityField.setText(valueAt(row, 7));
        priceField.setText(valueAt(row, 8));
        receivedField.setText(valueAt(row, 9));
    }

    // GET TABLE VALUE
    private String valueAt(int row, int column) {

        Object value = model.getValueAt(row, column);

        return value == null ? "" : value.toString();
    }

    // CLEAR FIELDS
    private void clearFields() {

        idField.setText("");
        batchField.setText("");
        expiryField.setText("");
        quantityField.setText("");
        priceField.setText("");
        receivedField.setText(LocalDate.now().toString());
        searchField.setText("");

        if (medicineBox.getItemCount() > 0) {
            medicineBox.setSelectedIndex(0);
        }

        if (supplierBox.getItemCount() > 0) {
            supplierBox.setSelectedIndex(0);
        }

        table.clearSelection();
        loadInventory();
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
