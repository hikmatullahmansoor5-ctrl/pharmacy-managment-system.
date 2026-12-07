

package pharmacy;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public class DashboardFrame extends JFrame {

    // ================= COLORS =================

    private final Color NAVY = new Color(20, 43, 75);
    private final Color BLUE = new Color(35, 115, 190);
    private final Color BG = new Color(243, 247, 252);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(45, 57, 75);
    private final Color MUTED = new Color(120, 135, 155);

    // ================= USER ROLE =================

    private String currentRole;

    // ================= NOTIFICATIONS =================

    private DefaultListModel<String> notificationModel;
    private JLabel notificationCountLabel;

    private final Set<String> activeNotifications = new HashSet<>();
    private Timer notificationTimer;

    // ================= CONSTRUCTOR =================

    public DashboardFrame(String username, String role) {

        this.currentRole = role;

        setTitle("Pharma Care - Pharmacy Management System");
        setSize(1250, 800);
        setMinimumSize(new Dimension(1050, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(BG);

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(WHITE);
        header.setPreferredSize(new Dimension(1250, 78));
        header.setBorder(new MatteBorder(
                0, 0, 1, 0, new Color(225, 232, 240)
        ));

        JPanel brand = new JPanel(new FlowLayout(
                FlowLayout.LEFT, 15, 12
        ));
        brand.setBackground(WHITE);

        brand.add(new PharmacyLogo());

        JPanel brandText = new JPanel();
        brandText.setLayout(new BoxLayout(
                brandText, BoxLayout.Y_AXIS
        ));
        brandText.setBackground(WHITE);

        JLabel brandName = new JLabel("PHARMA CARE");
        brandName.setFont(new Font("Segoe UI", Font.BOLD, 21));
        brandName.setForeground(NAVY);

        JLabel brandSubtitle = new JLabel(
                "PHARMACY MANAGEMENT SYSTEM"
        );
        brandSubtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 10)
        );
        brandSubtitle.setForeground(MUTED);

        brandText.add(brandName);
        brandText.add(brandSubtitle);

        brand.add(brandText);
        header.add(brand, BorderLayout.WEST);

        JPanel userPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 12, 18)
        );
        userPanel.setBackground(WHITE);

        JLabel userLabel = new JLabel("USER: " + username);
        userLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );
        userLabel.setForeground(TEXT);

        JLabel roleLabel = new JLabel(
                "  " + role + "  "
        );
        roleLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );
        roleLabel.setForeground(BLUE);
        roleLabel.setOpaque(true);
        roleLabel.setBackground(new Color(231, 242, 255));
        roleLabel.setBorder(
                new EmptyBorder(7, 10, 7, 10)
        );

        userPanel.add(userLabel);
        userPanel.add(roleLabel);

        header.add(userPanel, BorderLayout.EAST);

        // ================= SIDEBAR =================

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(
                sidebar, BoxLayout.Y_AXIS
        ));
        sidebar.setBackground(NAVY);
        sidebar.setBorder(new EmptyBorder(18, 12, 15, 12));

        JLabel menuTitle = new JLabel("  MAIN MENU");
        menuTitle.setForeground(new Color(165, 185, 210));
        menuTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 11)
        );
        menuTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(menuTitle);
        sidebar.add(Box.createVerticalStrut(15));

        String[] menuItems = {
            "Dashboard",
            "Medicines",
            "Categories",
            "Suppliers",
            "Customers",
            "Employees",
            "Inventory",
            "Sales",
            "Sales History",
            "Reports",
            "User Management",
            "Settings",
            "Logout"
        };

        String[] menuIcons = {
            "D", "M", "C", "S", "U", "E",
            "I", "A", "H", "R", "A", "ST", "LO"
        };

        for (int i = 0; i < menuItems.length; i++) {

            final String item = menuItems[i];

            // Check role permission
            if (!hasMenuAccess(currentRole, item)) {
                continue;
            }

            JButton button = new JButton(
                    menuIcons[i] + "    " + item
            );

            boolean isActive = item.equals("Dashboard");

            button.setFont(
                    new Font("Segoe UI", Font.BOLD, 13)
            );
            button.setForeground(Color.WHITE);
            button.setBackground(isActive ? BLUE : NAVY);
            button.setHorizontalAlignment(
                    SwingConstants.LEFT
            );
            button.setFocusPainted(false);
            button.setBorder(
                    new EmptyBorder(9, 14, 9, 8)
            );
            button.setMaximumSize(
                    new Dimension(210, 38)
            );
            button.setPreferredSize(
                    new Dimension(210, 38)
            );
            button.setAlignmentX(Component.LEFT_ALIGNMENT);
            button.setCursor(
                    Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
            );

            button.addMouseListener(new java.awt.event.MouseAdapter() {

                @Override
                public void mouseEntered(
                        java.awt.event.MouseEvent e) {

                    if (!isActive) {
                        button.setBackground(
                                new Color(42, 75, 115)
                        );
                    }
                }

                @Override
                public void mouseExited(
                        java.awt.event.MouseEvent e) {

                    button.setBackground(
                            isActive ? BLUE : NAVY
                    );
                }
            });

            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(2));

            // ================= NAVIGATION ACTIONS =================

            switch (item) {

                case "Medicines":
                    button.addActionListener(
                            e -> openModule(
                                    "Medicines",
                                    MedicinesFrame::new
                            )
                    );
                    break;

                case "Categories":
                    button.addActionListener(
                            e -> openModule(
                                    "Categories",
                                    CategoriesFrame::new
                            )
                    );
                    break;

                case "Suppliers":
                    button.addActionListener(
                            e -> openModule(
                                    "Suppliers",
                                    SuppliersFrame::new
                            )
                    );
                    break;

                case "Customers":
                    button.addActionListener(
                            e -> openModule(
                                    "Customers",
                                    CustomersFrame::new
                            )
                    );
                    break;

                case "Employees":
                    button.addActionListener(
                            e -> openModule(
                                    "Employees",
                                    EmployeesFrame::new
                            )
                    );
                    break;

                case "Inventory":
                    button.addActionListener(
                            e -> openModule(
                                    "Inventory",
                                    InventoryFrame::new
                            )
                    );
                    break;

                case "Sales":
    button.addActionListener(
            e -> openModule(
                    "Sales",
                    () -> new SalesFrame(currentRole)
            )
    );
    break;

                case "Sales History":
                    button.addActionListener(
                            e -> openModule(
                                    "Sales History",
                                    SalesHistoryFrame::new
                            )
                    );
                    break;

                case "Reports":
                    button.addActionListener(
                            e -> openModule(
                                    "Reports",
                                    ReportsFrame::new
                            )
                    );
                    break;

                case "User Management":
                    button.addActionListener(
                            e -> openModule(
                                    "User Management",
                                    () -> new UserManagementFrame(currentRole)
                            )
                    );
                    break;

                case "Settings":
                    button.addActionListener(
                            e -> openModule(
                                    "Settings",
                                    SettingsFrame::new
                            )
                    );
                    break;

                case "Logout":
                    button.addActionListener(e -> {

                        if (notificationTimer != null) {
                            notificationTimer.stop();
                        }

                        dispose();
                        new LoginFrame().setVisible(true);
                    });
                    break;
            }
        }

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel(
                "  PHARMA CARE  |  v1.0"
        );
        footer.setFont(
                new Font("Segoe UI", Font.PLAIN, 10)
        );
        footer.setForeground(new Color(155, 175, 200));
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(footer);

        // Sidebar Scroll Support

        JScrollPane sidebarScroll = new JScrollPane(sidebar);
        sidebarScroll.setPreferredSize(new Dimension(235, 720));
        sidebarScroll.setBorder(null);
        sidebarScroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        sidebarScroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );
        sidebarScroll.getViewport().setBackground(NAVY);
        sidebarScroll.getVerticalScrollBar().setUnitIncrement(15);

        // ================= MAIN CONTENT =================

        JPanel content = new JPanel(new BorderLayout(15, 18));
        content.setBackground(BG);
        content.setBorder(
                new EmptyBorder(22, 25, 22, 25)
        );

        // Welcome Section

        JPanel welcomePanel = new JPanel();
        welcomePanel.setLayout(new BoxLayout(
                welcomePanel, BoxLayout.Y_AXIS
        ));
        welcomePanel.setBackground(BG);

        JLabel welcome = new JLabel("Welcome to Pharma Care");
        welcome.setFont(
                new Font("Segoe UI", Font.BOLD, 25)
        );
        welcome.setForeground(NAVY);

        JLabel welcomeSubtitle = new JLabel(
                "Manage your medicines, inventory and pharmacy operations."
        );
        welcomeSubtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );
        welcomeSubtitle.setForeground(MUTED);

        welcomePanel.add(welcome);
        welcomePanel.add(Box.createVerticalStrut(6));
        welcomePanel.add(welcomeSubtitle);

        // ================= STATISTICS CARDS =================

        JPanel cardsPanel = new JPanel(
                new GridLayout(2, 2, 16, 16)
        );
        cardsPanel.setBackground(BG);

        cardsPanel.add(createCard(
                "TOTAL MEDICINES",
                DashboardService.getTotalMedicines(),
                "Registered medicines",
                "M",
                new Color(40, 125, 205)
        ));

        cardsPanel.add(createCard(
                "TOTAL CUSTOMERS",
                DashboardService.getTotalCustomers(),
                "Registered customers",
                "C",
                new Color(30, 155, 130)
        ));

        cardsPanel.add(createCard(
                "TOTAL SALES (AFN)",
                DashboardService.getTotalSales(),
                "Total recorded sales in Afghan Afghani",
                "؋",
                new Color(135, 100, 195)
        ));

        cardsPanel.add(createCard(
                "LOW STOCK",
                DashboardService.getLowStockMedicines(),
                "Medicines requiring attention",
                "!",
                new Color(220, 145, 45)
        ));

        JPanel topContent = new JPanel(
                new BorderLayout(15, 20)
        );
        topContent.setBackground(BG);
        topContent.add(welcomePanel, BorderLayout.NORTH);
        topContent.add(cardsPanel, BorderLayout.CENTER);

        content.add(topContent, BorderLayout.NORTH);

        // ================= NOTIFICATIONS =================

        JPanel notificationsPanel = createNotificationsPanel();
        content.add(notificationsPanel, BorderLayout.CENTER);

        // ================= FINAL LAYOUT =================

        add(header, BorderLayout.NORTH);
        add(sidebarScroll, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);

        setVisible(true);

        refreshNotifications(true);

        notificationTimer = new Timer(
                60000,
                e -> refreshNotifications(true)
        );

        notificationTimer.start();
    }

    // ================= ROLE-BASED ACCESS CONTROL =================

    private boolean hasMenuAccess(String role, String item) {

        if (role == null) {
            return false;
        }

        String userRole = role.trim().toUpperCase();

        // Admin has full menu access
        if (userRole.equals("ADMIN")) {
            return true;
        }

        // Cashier has limited menu access
        if (userRole.equals("CASHIER")) {

            return item.equals("Dashboard")
                    || item.equals("Customers")
                    || item.equals("Sales")
                    || item.equals("Sales History")
                    || item.equals("Logout");
        }

        // Pharmacist has limited menu access
        if (userRole.equals("PHARMACIST")) {

            return item.equals("Dashboard")
                    || item.equals("Medicines")
                    || item.equals("Categories")
                    || item.equals("Inventory")
                    || item.equals("Logout");
        }

        // Unknown role
        return item.equals("Dashboard")
                || item.equals("Logout");
    }

    // ================= MODULE ACCESS CHECK =================

    private void openModule(
            String item,
            Supplier<JFrame> frameSupplier) {

        if (!hasMenuAccess(currentRole, item)) {

            JOptionPane.showMessageDialog(
                    this,
                    "You do not have permission to access this module.",
                    "Access Denied",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        JFrame frame = frameSupplier.get();
        frame.setVisible(true);
    }

    // ================= PHARMACY LOGO =================

    private class PharmacyLogo extends JPanel {

        public PharmacyLogo() {
            setPreferredSize(new Dimension(48, 48));
            setBackground(WHITE);
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(new Color(231, 242, 255));
            g2.fillRoundRect(0, 0, 46, 46, 15, 15);

            Graphics2D pill = (Graphics2D) g2.create();

            pill.rotate(
                    Math.toRadians(-40),
                    23,
                    23
            );

            pill.setColor(BLUE);
            pill.fillRoundRect(
                    9, 16, 28, 13, 13, 13
            );

            pill.setColor(WHITE);
            pill.fillRect(22, 16, 2, 13);

            pill.dispose();

            g2.setColor(new Color(25, 150, 125));
            g2.fillRoundRect(18, 4, 10, 3, 3, 3);
            g2.fillRoundRect(21, 1, 4, 10, 3, 3);

            g2.dispose();
        }
    }

    // ================= STATISTICS CARD DESIGN =================

    private JPanel createCard(
            String heading,
            String value,
            String description,
            String icon,
            Color accent
    ) {

        JPanel card = new JPanel(new BorderLayout(12, 5));
        card.setBackground(WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(225, 232, 240),
                                1,
                                true
                        ),
                        new EmptyBorder(15, 17, 15, 17)
                )
        );

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(WHITE);

        JLabel title = new JLabel(heading);
        title.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );
        title.setForeground(MUTED);

        JLabel iconLabel = new JLabel(
                " " + icon + " "
        );

        iconLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 18)
        );
        iconLabel.setForeground(accent);
        iconLabel.setOpaque(true);
        iconLabel.setBackground(new Color(
                accent.getRed(),
                accent.getGreen(),
                accent.getBlue(),
                25
        ));

        top.add(title, BorderLayout.WEST);
        top.add(iconLabel, BorderLayout.EAST);

        JLabel number = new JLabel(value);
        number.setFont(
                new Font("Segoe UI", Font.BOLD, 30)
        );
        number.setForeground(NAVY);

        JLabel detail = new JLabel(description);
        detail.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );
        detail.setForeground(MUTED);

        JPanel bottom = new JPanel();
        bottom.setLayout(new BoxLayout(
                bottom, BoxLayout.Y_AXIS
        ));
        bottom.setBackground(WHITE);

        bottom.add(number);
        bottom.add(Box.createVerticalStrut(4));
        bottom.add(detail);

        JPanel accentLine = new JPanel();
        accentLine.setBackground(accent);
        accentLine.setPreferredSize(
                new Dimension(5, 1)
        );

        card.add(accentLine, BorderLayout.WEST);
        card.add(top, BorderLayout.NORTH);
        card.add(bottom, BorderLayout.CENTER);

        return card;
    }

    // ================= NOTIFICATIONS PANEL =================

    private JPanel createNotificationsPanel() {

        JPanel panel = new JPanel(
                new BorderLayout(12, 12)
        );
        panel.setBackground(WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(225, 232, 240),
                                1,
                                true
                        ),
                        new EmptyBorder(15, 18, 15, 18)
                )
        );

        JPanel headingPanel = new JPanel(new BorderLayout());
        headingPanel.setBackground(WHITE);

        JLabel heading = new JLabel(
                "MEDICINE NOTIFICATIONS & ALERTS"
        );

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );
        heading.setForeground(NAVY);

        notificationCountLabel = new JLabel(
                "0 Notifications"
        );

        notificationCountLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );
        notificationCountLabel.setForeground(BLUE);

        headingPanel.add(heading, BorderLayout.WEST);
        headingPanel.add(
                notificationCountLabel,
                BorderLayout.EAST
        );

        panel.add(headingPanel, BorderLayout.NORTH);

        notificationModel = new DefaultListModel<>();

        JList<String> notificationList =
                new JList<>(notificationModel);

        notificationList.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        notificationList.setFixedCellHeight(32);
        notificationList.setBackground(
                new Color(250, 252, 255)
        );

        JScrollPane scrollPane = new JScrollPane(
                notificationList
        );

        scrollPane.setBorder(
                new LineBorder(
                        new Color(230, 235, 242)
                )
        );

        panel.add(scrollPane, BorderLayout.CENTER);

        JButton refreshButton = new JButton(
                "Refresh Notifications"
        );

        refreshButton.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        refreshButton.setForeground(WHITE);
        refreshButton.setBackground(BLUE);
        refreshButton.setFocusPainted(false);
        refreshButton.setBorder(
                new EmptyBorder(10, 17, 10, 17)
        );

        refreshButton.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );

        refreshButton.addActionListener(
                e -> refreshNotifications(true)
        );

        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        bottomPanel.setBackground(WHITE);
        bottomPanel.add(refreshButton);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    // ================= NOTIFICATION SERVICE =================

    private void refreshNotifications(boolean showPopup) {

        List<String> notifications =
                NotificationService.getNotifications();

        Set<String> currentNotifications =
                new HashSet<>(notifications);

        activeNotifications.retainAll(
                currentNotifications
        );

        Set<String> newNotifications =
                new HashSet<>(currentNotifications);

        newNotifications.removeAll(activeNotifications);

        activeNotifications.addAll(
                currentNotifications
        );

        notificationModel.clear();

        for (String notification : notifications) {
            notificationModel.addElement(notification);
        }

        notificationCountLabel.setText(
                notifications.size() + " Notifications"
        );

        if (notifications.isEmpty()) {

            notificationModel.addElement(
                    "All pharmacy stock and expiry records are OK."
            );
        }

        if (showPopup && !newNotifications.isEmpty()) {

            StringBuilder message = new StringBuilder();

            message.append(
                    "New Pharmacy Notifications:\n\n"
            );

            for (String notification : newNotifications) {

                message.append("• ")
                       .append(notification)
                       .append("\n\n");
            }

            JOptionPane.showMessageDialog(
                    this,
                    message.toString(),
                    "Pharma Care - Medicine Alerts",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
}
