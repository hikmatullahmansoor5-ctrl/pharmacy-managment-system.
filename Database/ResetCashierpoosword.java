
package pharmacy;

import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

public class ResetCashierPassword {

    public static void main(String[] args) {

        String username = "mohammad.ali";
        String newPassword = "Cashier@123";

        String sql = """
            UPDATE USER_ACCOUNT
            SET PASSWORD_HASH = ?
            WHERE USERNAME = ?
            AND USER_ROLE = 'CASHIER'
            AND IS_ACTIVE = 'Y'
            """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String hashedPassword =
                    PasswordUtil.hashPassword(newPassword);

            ps.setString(1, hashedPassword);
            ps.setString(2, username);

            int result = ps.executeUpdate();

            if (result == 1) {
                JOptionPane.showMessageDialog(
                    null,
                    "Cashier password reset successfully!"
                );
            } else {
                JOptionPane.showMessageDialog(
                    null,
                    "User not found or account is inactive."
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                null,
                "Error: " + e.getMessage()
            );
        }
    }
}
