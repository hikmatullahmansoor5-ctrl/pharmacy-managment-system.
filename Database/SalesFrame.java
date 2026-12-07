
package pharmacy;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.*;
import java.awt.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.sql.*;
import java.util.ArrayList;

public class SalesFrame extends JFrame {

    // ================= COLORS =================

    private final Color NAVY = new Color(20, 43, 75);
    private final Color BLUE = new Color(35, 115, 190);
    private final Color BG = new Color(243, 247, 252);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(45, 57, 75);
    private final Color GREEN = new Color(25, 140, 100);

    // ================= CURRENCY FORMAT =================

    private final DecimalFormat moneyFormat =
            new DecimalFormat("#,##0.00");

    private String formatMoney(BigDecimal amount) {
        if (amount == null) {
            amount = BigDecimal.ZERO;
        }
        return moneyFormat.format(amount) + " AFN";
    }

    // ================= ROLE-BASED SECURITY =================

    private String currentRole;

    // ================= COMPONENTS =================

    private JComboBox<CustomerItem> customerCombo;
    private JComboBox<EmployeeItem> employeeCombo;
    private JComboBox<InventoryItem> inventoryCombo;

    private JTextField quantityField;

    private JLabel priceLabel;
    private JLabel stockLabel;
    private JLabel totalLabel;

    private DefaultTableModel tableModel;
    private JTable cartTable;

    private final ArrayList<CartItem> cart = new ArrayList<>();

    // ================= CONSTRUCTOR =================

    // Kept for compatibility, but does not grant access.
    public SalesFrame() {
        this(null);
    }

    public SalesFrame(String role) {

        this.currentRole = role;

        // Only ADMIN and CASHIER can access Sales.
        if (!"ADMIN".equalsIgnoreCase(role)
                && !"CASHIER".equalsIgnoreCase(role)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Access Denied! Only ADMIN and CASHIER can access Sales.",
                    "Permission Denied",
                    JOptionPane.WARNING_MESSAGE
            );

            dispose();
            return;
        }

        setTitle("Pharma Care - Sales Management");
        setSize(1150, 730);
        setMinimumSize(new Dimension(950, 620));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(BG);

        initializeUI();

        loadCustomers();
        loadEmployees();
        loadInventory();

        setVisible(true);
    }

    // ================= INITIALIZE UI =================

    private void initializeUI() {

        setLayout(new BorderLayout(10, 10));

        // Header

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(WHITE);
        header.setBorder(new MatteBorder(
                0, 0, 1, 0, new Color(225, 232, 240)
        ));

        JLabel heading = new JLabel(
                "  PHARMACY SALES MANAGEMENT"
        );

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 23)
        );
        heading.setForeground(NAVY);
        heading.setBorder(
                new EmptyBorder(18, 15, 18, 10)
        );

        JLabel currencyLabel = new JLabel("CURRENCY: AFN  ");
        currencyLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );
        currencyLabel.setForeground(GREEN);

        header.add(heading, BorderLayout.WEST);
        header.add(currencyLabel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // Main Panel

        JPanel mainPanel = new JPanel(
                new BorderLayout(12, 12)
        );

        mainPanel.setBackground(BG);
        mainPanel.setBorder(
                new EmptyBorder(15, 18, 15, 18)
        );

        // Customer and Employee

        JPanel topPanel = new JPanel(
                new GridLayout(1, 2, 15, 10)
        );

        topPanel.setBackground(BG);

        customerCombo = new JComboBox<>();
        employeeCombo = new JComboBox<>();

        topPanel.add(
                createFieldPanel(
                        "Customer (Optional)",
                        customerCombo
                )
        );

        topPanel.add(
                createFieldPanel(
                        "Employee *",
                        employeeCombo
                )
        );

        // Medicine Selection

        inventoryCombo = new JComboBox<>();
        quantityField = new JTextField("1");

        priceLabel = new JLabel("Unit Price: 0.00 AFN");
        stockLabel = new JLabel("Available Stock: 0");

        priceLabel.setForeground(BLUE);
        stockLabel.setForeground(GREEN);

        priceLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        stockLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        JPanel medicinePanel = new JPanel(
                new GridLayout(2, 2, 10, 10)
        );

        medicinePanel.setBackground(WHITE);

        medicinePanel.add(
                new JLabel("Select Medicine / Batch")
        );
        medicinePanel.add(inventoryCombo);
        medicinePanel.add(priceLabel);
        medicinePanel.add(stockLabel);

        JPanel quantityPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        quantityPanel.setBackground(WHITE);

        JLabel quantityLabel = new JLabel("Quantity:");

        quantityField.setPreferredSize(
                new Dimension(100, 32)
        );

        JButton addButton = createButton(
                "Add to Cart",
                BLUE
        );

        addButton.addActionListener(
                e -> addToCart()
        );

        quantityPanel.add(quantityLabel);
        quantityPanel.add(quantityField);
        quantityPanel.add(addButton);

        inventoryCombo.addActionListener(
                e -> updateMedicineInfo()
        );

        JPanel selectionPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        selectionPanel.setBackground(WHITE);

        selectionPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(225, 232, 240)
                        ),
                        new EmptyBorder(15, 15, 15, 15)
                )
        );

        JLabel selectionTitle = new JLabel(
                "MEDICINE SELECTION"
        );

        selectionTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );
        selectionTitle.setForeground(NAVY);

        JPanel selectionContent = new JPanel(
                new BorderLayout(10, 12)
        );

        selectionContent.setBackground(WHITE);
        selectionContent.add(
                medicinePanel,
                BorderLayout.CENTER
        );

        selectionContent.add(
                quantityPanel,
                BorderLayout.SOUTH
        );

        selectionPanel.add(
                selectionTitle,
                BorderLayout.NORTH
        );

        selectionPanel.add(
                selectionContent,
                BorderLayout.CENTER
        );

        JPanel upperPanel = new JPanel(
                new BorderLayout(10, 12)
        );

        upperPanel.setBackground(BG);
        upperPanel.add(topPanel, BorderLayout.NORTH);
        upperPanel.add(selectionPanel, BorderLayout.CENTER);

        mainPanel.add(upperPanel, BorderLayout.NORTH);

        // ================= CART TABLE =================

        tableModel = new DefaultTableModel(
                new String[]{
                    "Inventory ID",
                    "Medicine",
                    "Batch Number",
                    "Quantity",
                    "Unit Price (AFN)",
                    "Subtotal (AFN)"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(
                    int row, int column
            ) {
                return false;
            }
        };

        cartTable = new JTable(tableModel);

        cartTable.setRowHeight(30);
        cartTable.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        cartTable.setSelectionBackground(
                new Color(220, 237, 255)
        );

        cartTable.setSelectionForeground(NAVY);

        cartTable.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        cartTable.getTableHeader().setBackground(NAVY);
        cartTable.getTableHeader().setForeground(WHITE);
        cartTable.getTableHeader().setPreferredSize(
                new Dimension(0, 35)
        );

        cartTable.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(cartTable);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder(
                        new LineBorder(
                                new Color(225, 232, 240)
                        ),
                        "SHOPPING CART"
                )
        );

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // ================= BOTTOM PANEL =================

        JPanel bottomPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        bottomPanel.setBackground(WHITE);
        bottomPanel.setBorder(
                new EmptyBorder(12, 12, 12, 12)
        );

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 5)
        );

        buttonPanel.setBackground(WHITE);

        JButton removeButton = createButton(
                "Remove Item",
                new Color(190, 75, 75)
        );

        JButton clearButton = createButton(
                "Clear Cart",
                new Color(120, 120, 130)
        );

        JButton refreshButton = createButton(
                "Refresh Inventory",
                BLUE
        );

        JButton saveButton = createButton(
                "Save Sale",
                GREEN
        );

        removeButton.addActionListener(
                e -> removeCartItem()
        );

        clearButton.addActionListener(
                e -> clearCart()
        );

        refreshButton.addActionListener(
                e -> loadInventory()
        );

        saveButton.addActionListener(
                e -> saveSale()
        );

        buttonPanel.add(removeButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(saveButton);

        totalLabel = new JLabel("TOTAL: 0.00 AFN");

        totalLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 22)
        );

        totalLabel.setForeground(GREEN);
        totalLabel.setBorder(
                new EmptyBorder(5, 10, 5, 10)
        );

        bottomPanel.add(
                buttonPanel,
                BorderLayout.CENTER
        );

        bottomPanel.add(
                totalLabel,
                BorderLayout.EAST
        );

        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );

        add(mainPanel, BorderLayout.CENTER);
    }

    // ================= FIELD PANEL =================

    private JPanel createFieldPanel(
            String title,
            JComponent component
    ) {

        JPanel panel = new JPanel(
                new BorderLayout(5, 7)
        );

        panel.setBackground(BG);

        JLabel label = new JLabel(title);
        label.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );
        label.setForeground(NAVY);

        panel.add(label, BorderLayout.NORTH);
        panel.add(component, BorderLayout.CENTER);

        return panel;
    }

    // ================= BUTTON DESIGN =================

    private JButton createButton(
            String text,
            Color background
    ) {

        JButton button = new JButton(text);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        button.setForeground(WHITE);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorder(
                new EmptyBorder(9, 14, 9, 14)
        );

        button.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );

        return button;
    }

    // ================= CUSTOMERS =================

    private void loadCustomers() {

        customerCombo.removeAllItems();

        customerCombo.addItem(
                new CustomerItem(0, "Walk-in Customer")
        );

        String sql =
                "SELECT CUSTOMER_ID, CUSTOMER_NAME "
                + "FROM CUSTOMER ORDER BY CUSTOMER_NAME";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                customerCombo.addItem(
                        new CustomerItem(
                                rs.getInt("CUSTOMER_ID"),
                                rs.getString("CUSTOMER_NAME")
                        )
                );
            }

        } catch (SQLException e) {
            showError("Unable to load customers", e);
        }
    }

    // ================= EMPLOYEES =================

    private void loadEmployees() {

        employeeCombo.removeAllItems();

        String sql =
                "SELECT EMPLOYEE_ID, EMPLOYEE_NAME "
                + "FROM EMPLOYEE ORDER BY EMPLOYEE_NAME";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                employeeCombo.addItem(
                        new EmployeeItem(
                                rs.getInt("EMPLOYEE_ID"),
                                rs.getString("EMPLOYEE_NAME")
                        )
                );
            }

        } catch (SQLException e) {
            showError("Unable to load employees", e);
        }
    }

    // ================= INVENTORY =================

    private void loadInventory() {

        inventoryCombo.removeAllItems();

        String sql =
                "SELECT I.INVENTORY_ID, M.M_NAME, "
                + "I.BATCH_NUMBER, I.QUANTITY, M.PRICE "
                + "FROM INVENTORY I "
                + "JOIN MEDICINE M ON I.MEDICINE_ID = M.M_ID "
                + "WHERE I.QUANTITY > 0 "
                + "AND I.EXPIRY_DATE >= TRUNC(SYSDATE) "
                + "ORDER BY M.M_NAME, I.EXPIRY_DATE";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                inventoryCombo.addItem(
                        new InventoryItem(
                                rs.getInt("INVENTORY_ID"),
                                rs.getString("M_NAME"),
                                rs.getString("BATCH_NUMBER"),
                                rs.getInt("QUANTITY"),
                                rs.getBigDecimal("PRICE")
                        )
                );
            }

            updateMedicineInfo();

        } catch (SQLException e) {
            showError("Unable to load inventory", e);
        }
    }

    // ================= MEDICINE INFO =================

    private void updateMedicineInfo() {

        InventoryItem item =
                (InventoryItem) inventoryCombo.getSelectedItem();

        if (item != null) {

            priceLabel.setText(
                    "Unit Price: " + formatMoney(item.price)
            );

            stockLabel.setText(
                    "Available Stock: " + item.quantity
            );

        } else {

            priceLabel.setText("Unit Price: 0.00 AFN");
            stockLabel.setText("Available Stock: 0");
        }
    }

    // ================= ADD TO CART =================

    private void addToCart() {

        InventoryItem item =
                (InventoryItem) inventoryCombo.getSelectedItem();

        if (item == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a medicine."
            );

            return;
        }

        int quantity;

        try {

            quantity = Integer.parseInt(
                    quantityField.getText().trim()
            );

            if (quantity <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid positive quantity."
            );

            return;
        }

        CartItem existing = null;

        for (CartItem cartItem : cart) {

            if (cartItem.inventoryId == item.id) {
                existing = cartItem;
                break;
            }
        }

        int totalQuantity = quantity;

        if (existing != null) {
            totalQuantity += existing.quantity;
        }

        if (totalQuantity > item.quantity) {

            JOptionPane.showMessageDialog(
                    this,
                    "Insufficient stock! Available: "
                    + item.quantity
            );

            return;
        }

        if (existing != null) {

            existing.quantity += quantity;

        } else {

            cart.add(
                    new CartItem(
                            item.id,
                            item.name,
                            item.batch,
                            quantity,
                            item.price
                    )
            );
        }

        refreshCartTable();
        quantityField.setText("1");
    }

    // ================= CART TABLE =================

    private void refreshCartTable() {

        tableModel.setRowCount(0);

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : cart) {

            BigDecimal subtotal =
                    item.price.multiply(
                            BigDecimal.valueOf(item.quantity)
                    );

            total = total.add(subtotal);

            tableModel.addRow(new Object[]{
                item.inventoryId,
                item.name,
                item.batch,
                item.quantity,
                formatMoney(item.price),
                formatMoney(subtotal)
            });
        }

        totalLabel.setText(
                "TOTAL: " + formatMoney(total)
        );
    }

    // ================= REMOVE ITEM =================

    private void removeCartItem() {

        int row = cartTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an item to remove."
            );

            return;
        }

        cart.remove(row);
        refreshCartTable();
    }

    // ================= CLEAR CART =================

    private void clearCart() {

        if (cart.isEmpty()) {
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to clear the cart?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            cart.clear();
            refreshCartTable();
        }
    }

    // ================= SAVE SALE =================

    private void saveSale() {

        if (cart.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please add medicines to the cart."
            );

            return;
        }

        CustomerItem customer =
                (CustomerItem) customerCombo.getSelectedItem();

        EmployeeItem employee =
                (EmployeeItem) employeeCombo.getSelectedItem();

        if (employee == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee."
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to save this sale?",
                "Confirm Sale",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String saleSql =
                "INSERT INTO SALE "
                + "(CUSTOMER_ID, EMPLOYEE_ID, SALE_DATE, TOTAL_AMOUNT) "
                + "VALUES (?, ?, SYSDATE, 0)";

        String detailSql =
                "INSERT INTO SALE_DETAIL "
                + "(SALE_ID, INVENTORY_ID, QUANTITY, UNIT_PRICE, SUBTOTAL) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException(
                        "Database connection failed."
                );
            }

            con.setAutoCommit(false);

            try {

                int saleId;

                // Create Sale Header

                try (PreparedStatement ps = con.prepareStatement(
                        saleSql,
                        new String[]{"SALE_ID"}
                )) {

                    if (customer == null || customer.id == 0) {

                        ps.setNull(1, Types.NUMERIC);

                    } else {

                        ps.setInt(1, customer.id);
                    }

                    ps.setInt(2, employee.id);

                    ps.executeUpdate();

                    try (ResultSet keys = ps.getGeneratedKeys()) {

                        if (!keys.next()) {

                            throw new SQLException(
                                    "Could not retrieve generated Sale ID."
                            );
                        }

                        saleId = keys.getInt(1);
                    }
                }

                // Insert Sale Details

                try (PreparedStatement ps =
                        con.prepareStatement(detailSql)) {

                    for (CartItem item : cart) {

                        BigDecimal subtotal =
                                item.price.multiply(
                                        BigDecimal.valueOf(item.quantity)
                                );

                        ps.setInt(1, saleId);
                        ps.setInt(2, item.inventoryId);
                        ps.setInt(3, item.quantity);
                        ps.setBigDecimal(4, item.price);
                        ps.setBigDecimal(5, subtotal);

                        ps.executeUpdate();
                    }
                }

                // Database Triggers Update Sale Total and Stock

                BigDecimal databaseTotal;

                try (PreparedStatement ps = con.prepareStatement(
                        "SELECT TOTAL_AMOUNT FROM SALE WHERE SALE_ID = ?"
                )) {

                    ps.setInt(1, saleId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {

                            throw new SQLException(
                                    "Sale total could not be retrieved."
                            );
                        }

                        databaseTotal =
                                rs.getBigDecimal("TOTAL_AMOUNT");
                    }
                }

                con.commit();

                JOptionPane.showMessageDialog(
                        this,
                        "Sale Saved Successfully!\n"
                        + "Sale ID: " + saleId + "\n"
                        + "Total Amount: "
                        + formatMoney(databaseTotal),
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                cart.clear();
                refreshCartTable();
                loadInventory();

            } catch (SQLException e) {

                con.rollback();
                throw e;

            } finally {

                con.setAutoCommit(true);
            }

        } catch (SQLException e) {

            showError(
                    "Sale could not be saved. Transaction rolled back.",
                    e
            );
        }
    }

    // ================= ERROR MESSAGE =================

    private void showError(
            String message,
            Exception e
    ) {

        JOptionPane.showMessageDialog(
                this,
                message + "\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );

        e.printStackTrace();
    }

    // ================= SUPPORT CLASSES =================

    private static class CustomerItem {

        int id;
        String name;

        CustomerItem(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    private static class EmployeeItem {

        int id;
        String name;

        EmployeeItem(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    private static class InventoryItem {

        int id;
        String name;
        String batch;
        int quantity;
        BigDecimal price;

        InventoryItem(
                int id,
                String name,
                String batch,
                int quantity,
                BigDecimal price
        ) {

            this.id = id;
            this.name = name;
            this.batch = batch;
            this.quantity = quantity;
            this.price = price;
        }

        @Override
        public String toString() {

            return name
                    + " | Batch: " + batch
                    + " | Stock: " + quantity;
        }
    }

    private static class CartItem {

        int inventoryId;
        String name;
        String batch;
        int quantity;
        BigDecimal price;

        CartItem(
                int inventoryId,
                String name,
                String batch,
                int quantity,
                BigDecimal price
        ) {

            this.inventoryId = inventoryId;
            this.name = name;
            this.batch = batch;
            this.quantity = quantity;
            this.price = price;
        }
    }
}
