
package pharmacy;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    public static List<String> getNotifications() {

        List<String> notifications = new ArrayList<>();

        String lowStockSQL = """
            SELECT M_NAME, TOTAL_STOCK, LOW_STOCK_LIMIT
            FROM LOW_STOCK_VIEW
        """;

        String expirySQL = """
            SELECT M_NAME, BATCH_NUMBER, QUANTITY,
                   EXPIRY_DATE, EXPIRY_STATUS
            FROM EXPIRY_REPORT_VIEW
            WHERE EXPIRY_STATUS IN ('EXPIRED', 'EXPIRING SOON')
            ORDER BY EXPIRY_DATE
        """;

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                return notifications;
            }

            // Low Stock Notifications
            try (PreparedStatement ps =
                         con.prepareStatement(lowStockSQL);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String medicine = rs.getString("M_NAME");
                    int stock = rs.getInt("TOTAL_STOCK");
                    int limit = rs.getInt("LOW_STOCK_LIMIT");

                    notifications.add(
                        "LOW STOCK: " + medicine
                        + " | Available: " + stock
                        + " | Minimum: " + limit
                    );
                }
            }

            // Expiry Notifications
            try (PreparedStatement ps =
                         con.prepareStatement(expirySQL);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String medicine = rs.getString("M_NAME");
                    String batch = rs.getString("BATCH_NUMBER");
                    int quantity = rs.getInt("QUANTITY");
                    String expiry = rs.getDate("EXPIRY_DATE").toString();
                    String status = rs.getString("EXPIRY_STATUS");

                    notifications.add(
                        status + ": " + medicine
                        + " | Batch: " + batch
                        + " | Quantity: " + quantity
                        + " | Expiry: " + expiry
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return notifications;
    }

    public static int getNotificationCount() {
        return getNotifications().size();
    }
}
