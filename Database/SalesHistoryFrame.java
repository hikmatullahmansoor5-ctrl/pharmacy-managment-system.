
package pharmacy;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;

public class SalesHistoryFrame extends JFrame {

    private final Color NAVY = new Color(24, 39, 75);
    private final Color BLUE = new Color(39, 110, 190);
    private final Color GREEN = new Color(35, 145, 105);
    private final Color RED = new Color(190, 65, 65);
    private final Color BG = new Color(244, 247, 251);
    private final Color TEXT = new Color(45, 55, 72);
    private final Color MUTED = new Color(120, 130, 145);

    private JTable salesTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JLabel statusLabel;

    private final DecimalFormat moneyFormat =
            new DecimalFormat("#,##0.00");

    public SalesHistoryFrame() {

        setTitle("Pharmacy Management System - Sales History");
        setSize(1150, 740);
        setMinimumSize(new Dimension(950, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(BG);

        initializeUI();
        loadSales("");

        setVisible(true);
    }

    // CURRENCY FORMAT
    private String formatMoney(BigDecimal amount) {

        if (amount == null) {
            amount = BigDecimal.ZERO;
        }

        return moneyFormat.format(amount) + " AFN";
    }

    // MAIN UI
    private void initializeUI() {

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(BG);
        main.setBorder(BorderFactory.createEmptyBorder(
                12, 15, 12, 15));

        setContentPane(main);

        // HEADER
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 3));
        header.setBackground(BG);

        JLabel heading = new JLabel("SALES HISTORY");

        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
                "View previous pharmacy sales and transaction details");

        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(MUTED);

        header.add(heading);
        header.add(subtitle);

        main.add(header, BorderLayout.NORTH);

        // SEARCH PANEL
        JPanel searchPanel = new JPanel(new BorderLayout(8, 8));
        searchPanel.setBackground(Color.WHITE);

        searchPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 226, 235), 1, true),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        JLabel searchTitle = new JLabel("Search Sales Records");

        searchTitle.setFont(new Font("Arial", Font.BOLD, 14));
        searchTitle.setForeground(NAVY);

        JPanel searchControls = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 4));

        searchControls.setBackground(Color.WHITE);

        JLabel searchLabel = new JLabel(
                "Sale ID / Customer / Employee / Date:");

        searchLabel.setFont(new Font("Arial", Font.BOLD, 12));
        searchLabel.setForeground(TEXT);

        searchField = new JTextField(22);
        styleField(searchField);

        JButton searchButton = createButton("Search", BLUE);
        JButton refreshButton = createButton("Refresh", NAVY);
        JButton detailsButton = createButton("View Details", GREEN);

        searchControls.add(searchLabel);
        searchControls.add(searchField);
        searchControls.add(searchButton);
        searchControls.add(refreshButton);
        searchControls.add(detailsButton);

        searchPanel.add(searchTitle, BorderLayout.NORTH);
        searchPanel.add(searchControls, BorderLayout.CENTER);

        // TABLE MODEL
        tableModel = new DefaultTableModel(
                new String[]{
                    "Sale ID",
                    "Sale Date",
                    "Customer",
                    "Employee",
                    "Total Amount (AFN)"
                }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        salesTable = new JTable(tableModel);

        styleTable(salesTable);

        salesTable.setAutoCreateRowSorter(true);

        salesTable.getColumnModel().getColumn(0)
                .setPreferredWidth(90);

        salesTable.getColumnModel().getColumn(1)
                .setPreferredWidth(160);

        salesTable.getColumnModel().getColumn(2)
                .setPreferredWidth(220);

        salesTable.getColumnModel().getColumn(3)
                .setPreferredWidth(220);

        salesTable.getColumnModel().getColumn(4)
                .setPreferredWidth(170);

        JScrollPane scrollPane = new JScrollPane(salesTable);

        scrollPane.setBorder(new LineBorder(
                new Color(220, 226, 235), 1, true));

        scrollPane.getViewport().setBackground(Color.WHITE);

        // TABLE CONTAINER
        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        tablePanel.setBackground(BG);

        JLabel tableTitle = new JLabel("Sales Records");

        tableTitle.setFont(new Font("Arial", Font.BOLD, 14));
        tableTitle.setForeground(NAVY);

        tablePanel.add(tableTitle, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // VIEW DETAILS SHORTCUT
        salesTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    viewSaleDetails();
                }
            }
        });

        // BOTTOM PANEL
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(BG);

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 7));

        buttonPanel.setBackground(BG);

        JButton viewButton = createButton("View Details", GREEN);
        JButton closeButton = createButton("Close", RED);

        buttonPanel.add(viewButton);
        buttonPanel.add(closeButton);

        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        statusLabel.setForeground(MUTED);

        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(3, 5, 0, 5));

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        // CENTER PANEL
        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.setBackground(BG);

        center.add(searchPanel, BorderLayout.NORTH);
        center.add(tablePanel, BorderLayout.CENTER);
        center.add(bottomPanel, BorderLayout.SOUTH);

        main.add(center, BorderLayout.CENTER);

        // ACTION LISTENERS
        searchButton.addActionListener(e ->
                loadSales(searchField.getText().trim()));

        searchField.addActionListener(e ->
                loadSales(searchField.getText().trim()));

        refreshButton.addActionListener(e -> {
            searchField.setText("");
            loadSales("");
        });

        detailsButton.addActionListener(e -> viewSaleDetails());
        viewButton.addActionListener(e -> viewSaleDetails());
        closeButton.addActionListener(e -> dispose());
    }

    // FIELD DESIGN
    private void styleField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setPreferredSize(new Dimension(190, 30));

        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(210, 218, 230), 1, true),
                BorderFactory.createEmptyBorder(4, 7, 4, 7)));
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
                8, 15, 8, 15));

        return button;
    }

    // TABLE DESIGN
    private void styleTable(JTable table) {

        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setForeground(TEXT);
        table.setBackground(Color.WHITE);

        table.setRowHeight(28);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.setSelectionBackground(new Color(215, 232, 250));
        table.setSelectionForeground(TEXT);

        table.setGridColor(new Color(230, 234, 240));
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12));

        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);

        table.getTableHeader().setPreferredSize(
                new Dimension(0, 34));

        DefaultTableCellRenderer moneyRenderer =
                new DefaultTableCellRenderer() {

            @Override
            public void setValue(Object value) {
                setText(value == null ? "" : value.toString());
                setHorizontalAlignment(SwingConstants.RIGHT);
            }
        };

        table.getColumnModel().getColumn(4)
                .setCellRenderer(moneyRenderer);
    }

    // LOAD SALES
    private void loadSales(String search) {

        tableModel.setRowCount(0);

        String sql =
                "SELECT S.SALE_ID, "
                + "TO_CHAR(S.SALE_DATE, 'YYYY-MM-DD HH24:MI') AS SALE_DATE, "
                + "NVL(C.CUSTOMER_NAME, 'Walk-in Customer') AS CUSTOMER_NAME, "
                + "E.EMPLOYEE_NAME, "
                + "S.TOTAL_AMOUNT "
                + "FROM SALE S "
                + "LEFT JOIN CUSTOMER C "
                + "ON S.CUSTOMER_ID = C.CUSTOMER_ID "
                + "JOIN EMPLOYEE E "
                + "ON S.EMPLOYEE_ID = E.EMPLOYEE_ID ";

        boolean hasSearch = search != null && !search.isEmpty();

        if (hasSearch) {
            sql +=
                    "WHERE TO_CHAR(S.SALE_ID) LIKE ? "
                    + "OR UPPER(NVL(C.CUSTOMER_NAME, 'Walk-in Customer')) LIKE UPPER(?) "
                    + "OR UPPER(E.EMPLOYEE_NAME) LIKE UPPER(?) "
                    + "OR TO_CHAR(S.SALE_DATE, 'YYYY-MM-DD') LIKE ? ";
        }

        sql += "ORDER BY S.SALE_ID DESC";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                if (hasSearch) {

                    String keyword = "%" + search + "%";

                    ps.setString(1, keyword);
                    ps.setString(2, keyword);
                    ps.setString(3, keyword);
                    ps.setString(4, keyword);
                }

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        tableModel.addRow(new Object[]{
                            rs.getInt("SALE_ID"),
                            rs.getString("SALE_DATE"),
                            rs.getString("CUSTOMER_NAME"),
                            rs.getString("EMPLOYEE_NAME"),
                            formatMoney(rs.getBigDecimal("TOTAL_AMOUNT"))
                        });
                    }
                }
            }

            statusLabel.setText(
                    "Total Sales Records: " + tableModel.getRowCount());

        } catch (SQLException e) {
            showError("Unable to load sales history.", e);
        }
    }

    // VIEW SALE DETAILS
    private void viewSaleDetails() {

        int viewRow = salesTable.getSelectedRow();

        if (viewRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a sale first.",
                    "No Sale Selected",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        int row = salesTable.convertRowIndexToModel(viewRow);

        int saleId = (int) tableModel.getValueAt(row, 0);

        showSaleDetails(saleId);
    }

    // SHOW SALE DETAILS
    private void showSaleDetails(int saleId) {

        String sql =
                "SELECT SD.SALE_DETAIL_ID, "
                + "M.M_NAME, "
                + "I.BATCH_NUMBER, "
                + "SD.QUANTITY, "
                + "SD.UNIT_PRICE, "
                + "SD.SUBTOTAL "
                + "FROM SALE_DETAIL SD "
                + "JOIN INVENTORY I "
                + "ON SD.INVENTORY_ID = I.INVENTORY_ID "
                + "JOIN MEDICINE M "
                + "ON I.MEDICINE_ID = M.M_ID "
                + "WHERE SD.SALE_ID = ? "
                + "ORDER BY SD.SALE_DETAIL_ID";

        DefaultTableModel detailModel = new DefaultTableModel(
                new String[]{
                    "Detail ID",
                    "Medicine",
                    "Batch Number",
                    "Quantity",
                    "Unit Price (AFN)",
                    "Subtotal (AFN)"
                }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                throw new SQLException("Database connection failed.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, saleId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        detailModel.addRow(new Object[]{
                            rs.getInt("SALE_DETAIL_ID"),
                            rs.getString("M_NAME"),
                            rs.getString("BATCH_NUMBER"),
                            rs.getInt("QUANTITY"),
                            formatMoney(rs.getBigDecimal("UNIT_PRICE")),
                            formatMoney(rs.getBigDecimal("SUBTOTAL"))
                        });
                    }
                }
            }

            if (detailModel.getRowCount() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "No sale details found.",
                        "Information",
                        JOptionPane.INFORMATION_MESSAGE);

                return;
            }

            // DETAILS TABLE
            JTable detailTable = new JTable(detailModel);

            styleTable(detailTable);

            JScrollPane scrollPane = new JScrollPane(detailTable);

            scrollPane.setBorder(new LineBorder(
                    new Color(220, 226, 235), 1, true));

            // DIALOG
            JDialog dialog = new JDialog(
                    this,
                    "Pharmacy Management System - Sale Details",
                    true);

            dialog.setSize(900, 440);
            dialog.setMinimumSize(new Dimension(750, 350));
            dialog.setLocationRelativeTo(this);
            dialog.setLayout(new BorderLayout(10, 10));

            dialog.getContentPane().setBackground(BG);

            // DIALOG HEADER
            JPanel header = new JPanel(new GridLayout(2, 1, 0, 3));
            header.setBackground(BG);
            header.setBorder(BorderFactory.createEmptyBorder(
                    12, 15, 5, 15));

            JLabel title = new JLabel("SALE DETAILS - SALE ID: " + saleId);
            title.setFont(new Font("Arial", Font.BOLD, 19));
            title.setForeground(NAVY);

            JLabel subtitle = new JLabel(
                    "Medicine items and transaction amounts in AFN");

            subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
            subtitle.setForeground(MUTED);

            header.add(title);
            header.add(subtitle);

            dialog.add(header, BorderLayout.NORTH);

            JPanel center = new JPanel(new BorderLayout());
            center.setBackground(BG);
            center.setBorder(BorderFactory.createEmptyBorder(
                    5, 15, 5, 15));

            center.add(scrollPane, BorderLayout.CENTER);

            dialog.add(center, BorderLayout.CENTER);

            // DIALOG FOOTER
            JButton closeButton = createButton("Close", NAVY);

            closeButton.addActionListener(e -> dialog.dispose());

            JPanel bottom = new JPanel(
                    new FlowLayout(FlowLayout.RIGHT, 10, 8));

            bottom.setBackground(BG);
            bottom.add(closeButton);

            dialog.add(bottom, BorderLayout.SOUTH);

            dialog.setVisible(true);

        } catch (SQLException e) {
            showError("Unable to load sale details.", e);
        }
    }

    // ERROR MESSAGE
    private void showError(String message, Exception e) {

        JOptionPane.showMessageDialog(
                this,
                message + "\n" + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);

        e.printStackTrace();
    }
}
