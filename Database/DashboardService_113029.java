
package pharmacy;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardService {

    private static String getValue(String sql) {

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) {
                return "Error";
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString(1);
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Dashboard Data Error: " + e.getMessage()
            );
        }

        return "Error";
    }

    public static String getTotalMedicines() {

        return getValue(
                "SELECT COUNT(*) FROM MEDICINE"
        );
    }

    public static String getTotalCustomers() {

        return getValue(
                "SELECT COUNT(*) FROM CUSTOMER"
        );
    }

    public static String getTotalSales() {

        return getValue(
                "SELECT NVL(SUM(TOTAL_AMOUNT), 0) FROM SALE"
        );
    }

    public static String getLowStockMedicines() {

        return getValue(
                "SELECT COUNT(*) FROM LOW_STOCK_VIEW"
        );
    }
}

